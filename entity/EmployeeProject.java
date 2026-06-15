package employee.management.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "employee_projects")
public class EmployeeProject {

    @EmbeddedId
    private EmployeeProjectId id;

    @Column(name = "assigned_date")
    private LocalDate assignedDate;

	public EmployeeProjectId getId() {
		return id;
	}

	public void setId(EmployeeProjectId id) {
		this.id = id;
	}

	public LocalDate getAssignedDate() {
		return assignedDate;
	}

	public void setAssignedDate(LocalDate assignedDate) {
		this.assignedDate = assignedDate;
	}
    
    
}
