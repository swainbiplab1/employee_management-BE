package employee.management.service;

import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import employee.management.dto.ProjectRequestDto;
import employee.management.dto.ServiceResponse;
import employee.management.entity.Project;
import employee.management.entity.User;
import employee.management.exception.BadRequestException;
import employee.management.exception.DuplicateProjectException;
import employee.management.exception.RecordNotFoundException;
import employee.management.repository.ProjectRepository;
import employee.management.repository.UserRepository;
import employee.management.util.CommonUtility;
import employee.management.util.Constants;

@Service
public class ProjectServiceImpl implements ProjectService {
	
	private static final Logger log = LoggerFactory.getLogger(ProjectServiceImpl.class);

	@Autowired
	CommonUtility commonUtility;

	@Autowired
	ProjectRepository projectRepository;

	@Autowired
	UserRepository userRepository;

	@Override
	public ServiceResponse createProject(ProjectRequestDto dto, Long userId) {

		log.info("|____________Creating project for userId____________ {}", userId);
		
		User user = userRepository.findById(userId).orElseThrow(() -> new RecordNotFoundException("User not found"));
		
		if (dto.getEndDate().isBefore(dto.getStartDate())) {
	        throw new BadRequestException(
	                "End date cannot be before start date");
	    }
		
		if (projectRepository.existsByProjectNameIgnoreCase(dto.getProjectName())) {
	        throw new DuplicateProjectException(
	                "Project name already exists");
	    }
		
		Project project = new Project();

		project.setProjectName(dto.getProjectName());
		project.setStartDate(dto.getStartDate());
		project.setEndDate(dto.getEndDate());
		project.setCreatedBy(user);
		Project savedProject = projectRepository.save(project);

		JSONObject json = new JSONObject();

		json.put("projectId", savedProject.getProjectId());
		json.put("projectName", savedProject.getProjectName());
		json.put("startDate", savedProject.getStartDate());
		json.put("endDate", savedProject.getEndDate());
		json.put("createdBy", savedProject.getCreatedBy().getUsername());

		return commonUtility.successResponse("Project Created Successfully", json);
	}

	

	@Override
	public ServiceResponse updateProject(Long projectId, ProjectRequestDto dto) {
		
		log.info("|_________________Project updation starts__________________|"); 

		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new RecordNotFoundException("Project not found"));
		
		if (dto.getEndDate().isBefore(dto.getStartDate())) {
			throw new BadRequestException("End date cannot be before start date");
		}

		if (projectRepository.existsByProjectNameIgnoreCaseAndProjectIdNot(dto.getProjectName(), projectId)) {

			throw new DuplicateProjectException("Project name already exists can not modify");
		}

		project.setProjectName(dto.getProjectName());
		project.setStartDate(dto.getStartDate());
		project.setEndDate(dto.getEndDate());
		Project updated = projectRepository.save(project);

		JSONObject json = new JSONObject();

		json.put("projectId", updated.getProjectId());
		json.put("projectName", updated.getProjectName());
		json.put("startDate", updated.getStartDate());
		json.put("endDate", updated.getEndDate());
		json.put("createdBy", updated.getCreatedBy().getUsername());

		return commonUtility.successResponse("Project Updated Successfully", json);
	}

	@Override
	public ServiceResponse deleteProject(Long projectId) {

		log.info("|_________________Project deletion starts__________________|"); 
		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new RecordNotFoundException("Project not found"));

		try {

			projectRepository.delete(project);
			projectRepository.flush(); // force DB constraint check

		} catch (DataIntegrityViolationException e) {

			throw new BadRequestException("Project is assigned to employees and cannot be deleted");
		}

		return commonUtility.successResponse("Project Deleted Successfully");
	}

	public ServiceResponse getProject(Long projectId) {

		Project project = projectRepository.findById(projectId)
				.orElseThrow(() -> new RecordNotFoundException("Project not found"));

		JSONObject json = new JSONObject();

		json.put("projectId", project.getProjectId());
		json.put("projectName", project.getProjectName());
		json.put("startDate", project.getStartDate());
		json.put("endDate", project.getEndDate());
		json.put("createdBy", project.getCreatedBy().getUsername());

		return commonUtility.successResponse("Project Deleted Successfully", json);
	}
	
	@Override
	public ServiceResponse getAllProjects() {

		List<Project> projects = projectRepository.findAll();

		List<JSONObject> list = new ArrayList<>();

		for (Project project : projects) {

			JSONObject json = new JSONObject();

			json.put("projectId", project.getProjectId());
			json.put("projectName", project.getProjectName());
			json.put("startDate", project.getStartDate());
			json.put("endDate", project.getEndDate());
			json.put("createdBy", project.getCreatedBy().getUsername());

			list.add(json);
		}

		return new ServiceResponse(Constants.MESSAGE_STATUS.SUCCESS, "Projects fetched successfully", list);
	}
}
