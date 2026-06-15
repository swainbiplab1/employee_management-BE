package employee.management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import employee.management.dto.EmployeeProjectViewDto;
import employee.management.entity.EmployeeProject;
import employee.management.entity.EmployeeProjectId;

@Repository
public interface EmployeeProjectRepository extends JpaRepository<EmployeeProject, EmployeeProjectId>{

	@Query("""
		    SELECT new employee.management.dto.EmployeeProjectViewDto(
		        e.employeeId,
		        e.name,
		        p.projectId,
		        p.projectName,
		        ep.assignedDate
		    )
		    FROM EmployeeProject ep
		    JOIN Employee e ON e.employeeId = ep.id.employeeId
		    JOIN Project p ON p.projectId = ep.id.projectId
		""")
		List<EmployeeProjectViewDto> getAllAssignments();
	
	@Query("""
		    SELECT new employee.management.dto.EmployeeProjectViewDto(
		        e.employeeId,
		        e.name,
		        p.projectId,
		        p.projectName,
		        ep.assignedDate
		    )
		    FROM EmployeeProject ep
		    JOIN Employee e ON e.employeeId = ep.id.employeeId
		    JOIN Project p ON p.projectId = ep.id.projectId
		    WHERE e.employeeId = :employeeId
		""")
		List<EmployeeProjectViewDto> getAssignmentsByEmployeeId(
		        @Param("employeeId") Long employeeId);
	
	
	boolean existsByIdEmployeeId(Long employeeId);
	
}
