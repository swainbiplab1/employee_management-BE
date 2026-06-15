package employee.management.service;

import java.util.List;

import employee.management.dto.DepartmentResponseDto;

public interface DepartmentService {

	List<DepartmentResponseDto> getAllDepartments();

}
