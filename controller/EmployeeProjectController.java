package employee.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import employee.management.dto.AssignEmployeeProjectRequestDto;
import employee.management.dto.ServiceResponse;
import employee.management.service.EmployeeProjectService;
import employee.management.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/employee-projects")
public class EmployeeProjectController {
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
    EmployeeProjectService employeeProjectService;

    public EmployeeProjectController(EmployeeProjectService service) {
        this.employeeProjectService = service;
    }

    @PostMapping("/assign")
    public ResponseEntity<ServiceResponse> assignEmployeeToProject(
            @RequestBody AssignEmployeeProjectRequestDto request) {

        return ResponseEntity.ok(employeeProjectService.assign(request));
    }
    
//    @GetMapping("/view")
//    public ResponseEntity<ServiceResponse> viewAssignments() {
//        return ResponseEntity.ok(employeeProjectService.getAllAssignments());
//    }
    
	@GetMapping("/view")
	public ResponseEntity<ServiceResponse> viewAssignments(HttpServletRequest request) {

		//Long userId = (Long) request.getAttribute("userId");
		
		String userName = (String) request.getAttribute("username");
		
		String authHeader = request.getHeader("Authorization");
		String token = authHeader.substring(7);
		String role = jwtUtil.extractClaims(token).get("role", String.class);
		
		System.out.println(role);
		System.out.println(userName);

		return ResponseEntity.ok(employeeProjectService.getAllAssignments(userName, role));
	}
}