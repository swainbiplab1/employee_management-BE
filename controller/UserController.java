package employee.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import employee.management.dto.ServiceResponse;
import employee.management.dto.UserRegRequestDto;
import employee.management.service.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<ServiceResponse> register(@Valid @RequestBody UserRegRequestDto request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(request));
	}
}
