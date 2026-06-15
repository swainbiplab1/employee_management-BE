package employee.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import employee.management.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
