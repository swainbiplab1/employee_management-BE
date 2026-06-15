package employee.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import employee.management.dto.LoginReqDto;
import employee.management.dto.ServiceResponse;
import employee.management.service.AuthService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class LoginController {

	@Autowired
	AuthService authService;

	@PostMapping("/login")
	public ResponseEntity<ServiceResponse> login(@Valid @RequestBody LoginReqDto request) {

		System.out.println("Login API Hit");
		return ResponseEntity.ok(authService.login(request));
	}
}
