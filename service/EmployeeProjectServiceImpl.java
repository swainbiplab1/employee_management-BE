package employee.management.service;

import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import employee.management.dto.AssignEmployeeProjectRequestDto;
import employee.management.dto.EmployeeProjectViewDto;
import employee.management.dto.ServiceResponse;
import employee.management.entity.Employee;
import employee.management.entity.EmployeeProject;
import employee.management.entity.EmployeeProjectId;
import employee.management.exception.RecordNotFoundException;
import employee.management.exception.ResourceAlreadyExistsException;
import employee.management.repository.EmployeeProjectRepository;
import employee.management.repository.EmployeeRepository;
import employee.management.repository.ProjectRepository;
import employee.management.util.CommonUtility;
import employee.management.util.Constants;

@Service
public class EmployeeProjectServiceImpl implements EmployeeProjectService {
	
	private static final Logger log = LoggerFactory.getLogger(EmployeeProjectServiceImpl.class);

	@Autowired
	CommonUtility commonUtility;
	
	@Autowired
	EmployeeProjectRepository employeeProjectRepository;
	
	@Autowired
	EmployeeRepository employeeRepository;
	
	@Autowired
	ProjectRepository projectRepository;
	

	@Override
	public ServiceResponse assign(AssignEmployeeProjectRequestDto req) {

		if (employeeProjectRepository.existsByIdEmployeeId(req.getEmployeeId())) {

			throw new ResourceAlreadyExistsException("Employee is already assigned to a project");
		}

		EmployeeProjectId id = new EmployeeProjectId(req.getEmployeeId(), req.getProjectId());

		EmployeeProject ep = new EmployeeProject();

		ep.setId(id);
		ep.setAssignedDate(req.getAssignedDate());

		employeeProjectRepository.save(ep);

		JSONObject json = new JSONObject();

		json.put("employeeId", req.getEmployeeId());
		json.put("projectId", req.getProjectId());
		json.put("assignedDate", req.getAssignedDate());

		return commonUtility.successResponse("Employee assigned successfully", json);
	}

	
	@Override
	public ServiceResponse getAllAssignments(String username, String role) {

		List<EmployeeProjectViewDto> assignments;

		System.out.println(role);
		if ("ADMIN".equalsIgnoreCase(role)) {

			assignments = employeeProjectRepository.getAllAssignments();

		} else {

			log.info("User name::::: {}", username);

			Employee employee = employeeRepository.findByEmail(username)
					.orElseThrow(() -> new RecordNotFoundException("Employee not found"));

			assignments = employeeProjectRepository.getAssignmentsByEmployeeId(employee.getEmployeeId());
		}

		List<JSONObject> list = new ArrayList<>();

		for (EmployeeProjectViewDto dto : assignments) {

			JSONObject json = new JSONObject();

			json.put("employeeId", dto.getEmployeeId());
			json.put("employeeName", dto.getEmployeeName());
			json.put("projectId", dto.getProjectId());
			json.put("projectName", dto.getProjectName());
			json.put("assignedDate", dto.getAssignedDate());

			list.add(json);
		}

		return new ServiceResponse(Constants.MESSAGE_STATUS.SUCCESS, "Assignments fetched successfully", list);
	}
	
	
	
	
	
//	@Override
//	public ServiceResponse assign(AssignEmployeeProjectRequestDto req) {
//
//		EmployeeProjectId id = new EmployeeProjectId(req.getEmployeeId(), req.getProjectId());
//
//		Optional<EmployeeProject> existing = employeeProjectRepository.findById(id);
//
//		if (existing.isPresent()) {
//			throw new ResourceAlreadyExistsException("Employee already assigned to this project");
//		}
//
//		EmployeeProject ep = new EmployeeProject();
//		ep.setId(id);
//		ep.setAssignedDate(req.getAssignedDate());
//
//		employeeProjectRepository.save(ep);
//
//		JSONObject json = new JSONObject();
//
//		json.put("employeeId", req.getEmployeeId());
//		json.put("projectId", req.getProjectId());
//		json.put("assignedDate", req.getAssignedDate());
//
//		return commonUtility.successResponse("Employee assigned successfully", json);
//	}
	
//	@Override
//	public ServiceResponse getAllAssignments() {
//
//		List<EmployeeProjectViewDto> assignments = employeeProjectRepository.getAllAssignments();
//
//		if (assignments.isEmpty()) {
//
//			throw new RecordNotFoundException("No assignments found");
//		}
//
//		List<JSONObject> list = new ArrayList<>();
//
//		for (EmployeeProjectViewDto dto : assignments) {
//
//			JSONObject json = new JSONObject();
//
//			json.put("employeeId", dto.getEmployeeId());
//			json.put("employeeName", dto.getEmployeeName());
//			json.put("projectId", dto.getProjectId());
//			json.put("projectName", dto.getProjectName());
//			json.put("assignedDate", dto.getAssignedDate());
//
//			list.add(json);
//		}
//
//		return new ServiceResponse(Constants.MESSAGE_STATUS.SUCCESS, "Assignments fetched successfully", list);
//	}
	
}
