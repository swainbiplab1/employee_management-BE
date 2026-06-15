package employee.management.dto;

public class DepartmentResponseDto {

	private Long departmentId;
	private String departmentName;

	public DepartmentResponseDto(Long departmentId, String departmentName) {

		this.departmentId = departmentId;
		this.departmentName = departmentName;
	}

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	    
	    
}
