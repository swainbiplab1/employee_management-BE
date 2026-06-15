package employee.management.dto;

import java.time.LocalDate;

public class EmployeeProjectViewDto {

	private Long employeeId;
    private String employeeName;

    private Long projectId;
    private String projectName;

    private LocalDate assignedDate;

    public EmployeeProjectViewDto() {}

    public EmployeeProjectViewDto(Long employeeId, String employeeName,
                                  Long projectId, String projectName,
                                  LocalDate assignedDate) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.projectId = projectId;
        this.projectName = projectName;
        this.assignedDate = assignedDate;
    }

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public Long getProjectId() {
		return projectId;
	}

	public void setProjectId(Long projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public LocalDate getAssignedDate() {
		return assignedDate;
	}

	public void setAssignedDate(LocalDate assignedDate) {
		this.assignedDate = assignedDate;
	}
    
    
}
