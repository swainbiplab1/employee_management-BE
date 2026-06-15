package employee.management.dto;

public class EmployeeRequestDto {

	 private String name;
	 private String email;
	 private Long departmentId;
	 
	 
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getDepartmentId() {
		return departmentId;
	}
	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}
	@Override
	public String toString() {
		return "EmployeeRequestDto [name=" + name + ", email=" + email + ", departmentId=" + departmentId + "]";
	}
	    
	
	
	    
}
