package employee.management.dto;

import java.time.LocalDate;

public class AssignEmployeeProjectRequestDto {

	    private Long employeeId;
	    private Long projectId;
	    private LocalDate assignedDate;

	    public Long getEmployeeId() {
	        return employeeId;
	    }

	    public void setEmployeeId(Long employeeId) {
	        this.employeeId = employeeId;
	    }

	    public Long getProjectId() {
	        return projectId;
	    }

	    public void setProjectId(Long projectId) {
	        this.projectId = projectId;
	    }

	    public LocalDate getAssignedDate() {
	        return assignedDate;
	    }

	    public void setAssignedDate(LocalDate assignedDate) {
	        this.assignedDate = assignedDate;
	    }
}
