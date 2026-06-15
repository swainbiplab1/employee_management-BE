package employee.management.service;

import employee.management.dto.ProjectRequestDto;
import employee.management.dto.ServiceResponse;

public interface ProjectService {

	ServiceResponse createProject(ProjectRequestDto dto, Long userId);

	ServiceResponse getAllProjects();

	ServiceResponse getProject(Long id);

	ServiceResponse updateProject(Long id, ProjectRequestDto dto);

	ServiceResponse deleteProject(Long id);

}
