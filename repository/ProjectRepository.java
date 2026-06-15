package employee.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import employee.management.entity.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long>{

	boolean existsByProjectNameIgnoreCase(String projectName);
	
	boolean existsByProjectNameIgnoreCaseAndProjectIdNot(String projectName, Long projectId);
}
