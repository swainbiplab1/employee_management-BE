package employee.management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import employee.management.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{

	
//	Optional<Employee> findByCreatedByUsername(String username);
	
	Optional<Employee> findByEmail(String email);
	
	boolean existsByEmailIgnoreCase(String email);
	
	boolean existsByEmailIgnoreCaseAndEmployeeIdNot(String email, Long employeeId);
}
