package employee.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import employee.management.dto.EmployeeRequestDto;
import employee.management.dto.ServiceResponse;
import employee.management.service.EmployeeService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	EmployeeService employeeService;

	@PostMapping("/create")
	public ResponseEntity<ServiceResponse> createEmployee(@RequestBody EmployeeRequestDto dto,
			HttpServletRequest request) {

		Long userId = (Long) request.getAttribute("userId");

		return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmployee(dto, userId));
	}

	@GetMapping("/all")
	public ResponseEntity<ServiceResponse> getAllEmployees() {

		return ResponseEntity.ok(employeeService.getAllEmployees());
	}

	@PutMapping("/{id}")
	public ResponseEntity<ServiceResponse> updateEmployee(@PathVariable Long id, @RequestBody EmployeeRequestDto dto) {

		return ResponseEntity.ok(employeeService.updateEmployee(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ServiceResponse> deleteEmployee(@PathVariable Long id) {

		return ResponseEntity.ok(employeeService.deleteEmployee(id));
	}
	
	
//	@GetMapping("/{id}")
//	public ResponseEntity<EmployeeResponseDto> getEmployee(@PathVariable Long id) {
//
//		return ResponseEntity.ok(employeeService.getEmployee(id));
//	}
}
