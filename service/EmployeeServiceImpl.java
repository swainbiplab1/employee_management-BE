package employee.management.service;

import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import employee.management.dto.EmployeeRequestDto;
import employee.management.dto.ServiceResponse;
import employee.management.entity.Department;
import employee.management.entity.Employee;
import employee.management.entity.User;
import employee.management.exception.BadRequestException;
import employee.management.exception.DuplicateEmployeeException;
import employee.management.exception.RecordNotFoundException;
import employee.management.repository.DepartmentRepository;
import employee.management.repository.EmployeeRepository;
import employee.management.repository.UserRepository;
import employee.management.util.CommonUtility;
import employee.management.util.Constants;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);
	
	@Autowired
	CommonUtility commonUtility;
	
	@Autowired
	EmployeeRepository employeeRepository;
	
	@Autowired
    DepartmentRepository departmentRepository;
	
	@Autowired
    UserRepository userRepository;

	@Override
	public ServiceResponse createEmployee(EmployeeRequestDto dto, Long userId) {

		log.info("|_________________Employee creation starts__________________|");
		
		Department department = departmentRepository.findById(dto.getDepartmentId())
				.orElseThrow(() -> new RecordNotFoundException("Department not found"));

		User user = userRepository.findById(userId).orElseThrow(() -> new RecordNotFoundException("User not found"));
		
		if (employeeRepository.existsByEmailIgnoreCase(dto.getEmail())) {
	        throw new DuplicateEmployeeException("Employee already exists");
	    }
		
		Employee employee = new Employee();

		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		employee.setDepartment(department);
		employee.setCreatedBy(user);

		Employee savedEmployee = employeeRepository.save(employee);

		JSONObject json = new JSONObject();

		json.put("employeeId", savedEmployee.getEmployeeId());
		json.put("name", savedEmployee.getName());
		json.put("email", savedEmployee.getEmail());
		json.put("departmentId", department.getDepartmentId());

		return commonUtility.successResponse("Employee Created Successfully", json);
	}
	
	
	
	
	@Override
	public ServiceResponse updateEmployee(Long id, EmployeeRequestDto dto) {

		log.info("|_________________Employee updation starts__________________|"); 
		
		Employee emp = employeeRepository.findById(id)
				.orElseThrow(() -> new RecordNotFoundException("Employee not found"));

		Department dept = departmentRepository.findById(dto.getDepartmentId())
				.orElseThrow(() -> new RecordNotFoundException("Department not found"));
		
		if (employeeRepository.existsByEmailIgnoreCaseAndEmployeeIdNot(
	            dto.getEmail(), id)) {

	        throw new DuplicateEmployeeException("Employee email already exists. can not update");
	    }

		emp.setName(dto.getName());
		emp.setEmail(dto.getEmail());
		emp.setDepartment(dept);

		Employee updated = employeeRepository.save(emp);

		JSONObject json = new JSONObject();

		json.put("employeeId", updated.getEmployeeId());
		json.put("name", updated.getName());
		json.put("email", updated.getEmail());
		json.put("departmentId", updated.getDepartment().getDepartmentId());

		return commonUtility.successResponse("Employee Updated Successfully", json);
	}
	

	@Override
	public ServiceResponse deleteEmployee(Long id) {

		log.info("|_________________Employee deletion starts__________________|"); 
		
		Employee emp = employeeRepository.findById(id)
				.orElseThrow(() -> new RecordNotFoundException("Employee not found"));

		
		try {
	        employeeRepository.delete(emp);
	        employeeRepository.flush(); // force DB validation immediately

	    } catch (DataIntegrityViolationException e) {
	        throw new BadRequestException(
	                "Employee is assigned to a project and cannot be deleted");
	    }

		return commonUtility.successResponse("Employee Deleted Successfully");
	}
	
	@Override
	public ServiceResponse getAllEmployees() {

		List<Employee> employees = employeeRepository.findAll();

		List<JSONObject> list = new ArrayList<>();

		for (Employee emp : employees) {

			JSONObject json = new JSONObject();

			json.put("employeeId", emp.getEmployeeId());
			json.put("name", emp.getName());
			json.put("email", emp.getEmail());
			json.put("departmentId", emp.getDepartment() != null ? emp.getDepartment().getDepartmentId() : null);
			json.put("departmentName", emp.getDepartment() != null ? emp.getDepartment().getDepartmentName() : null);
			
			list.add(json);
		}

		return new ServiceResponse(Constants.MESSAGE_STATUS.SUCCESS, "Employees fetched successfully", list);
	}


}
