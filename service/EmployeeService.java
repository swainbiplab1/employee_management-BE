package employee.management.service;

import employee.management.dto.EmployeeRequestDto;
import employee.management.dto.ServiceResponse;

public interface EmployeeService {

	ServiceResponse createEmployee(EmployeeRequestDto dto, Long userId);

	ServiceResponse getAllEmployees();

	ServiceResponse updateEmployee(Long id, EmployeeRequestDto dto);

	ServiceResponse deleteEmployee(Long id);
	
	//EmployeeResponseDto getEmployee(Long id);

}
