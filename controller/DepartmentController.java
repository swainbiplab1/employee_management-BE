package employee.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import employee.management.dto.DepartmentResponseDto;
import employee.management.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

	@Autowired
    DepartmentService departmentService;

	@GetMapping
	public ResponseEntity<List<DepartmentResponseDto>> getAllDepartments() {

		return ResponseEntity.ok(departmentService.getAllDepartments());
	}
}
