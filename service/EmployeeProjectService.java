package employee.management.service;

import employee.management.dto.AssignEmployeeProjectRequestDto;
import employee.management.dto.ServiceResponse;

public interface EmployeeProjectService {

	ServiceResponse assign(AssignEmployeeProjectRequestDto request);

	//ServiceResponse getAllAssignments();

	ServiceResponse getAllAssignments(String userName, String role);

}
