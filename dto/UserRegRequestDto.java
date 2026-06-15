package employee.management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserRegRequestDto {

	@NotBlank(message = "Username is required")
	@Size(min = 3, max = 100, message = "Username must be between 3 and 100 characters")
	private String username;

	@NotBlank(message = "Password is required")
	@Size(min = 6, message = "Password must be at least 6 characters")
	private String password;

	@NotBlank(message = "Role is required")
	@Pattern(regexp = "MANAGER|EMPLOYEE", message = "Role must be ADMIN or EMPLOYEE")
	private String role;

//    private Long departmentId;
//    private String email;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
    
    
}
