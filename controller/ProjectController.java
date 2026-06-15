package employee.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import employee.management.dto.ProjectRequestDto;
import employee.management.dto.ServiceResponse;
import employee.management.service.ProjectService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/projects")
public class ProjectController {

	@Autowired
    ProjectService projectService;

	@PostMapping("/create")
	public ResponseEntity<ServiceResponse> createProject(@RequestBody ProjectRequestDto dto,
			HttpServletRequest request) {

		Long userId = (Long) request.getAttribute("userId");

		return ResponseEntity.ok(projectService.createProject(dto, userId));
	}

	@GetMapping("/getAll")
	public ResponseEntity<ServiceResponse> getAllProjects() {

		return ResponseEntity.ok(projectService.getAllProjects());
	}

	@PutMapping("/{id}")
	public ResponseEntity<ServiceResponse> updateProject(@PathVariable Long id, @RequestBody ProjectRequestDto dto) {

		return ResponseEntity.ok(projectService.updateProject(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ServiceResponse> deleteProject(@PathVariable Long id) {

		return ResponseEntity.ok(projectService.deleteProject(id));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ServiceResponse> getProject(@PathVariable Long id) {

		return ResponseEntity.ok(projectService.getProject(id));
	}
}