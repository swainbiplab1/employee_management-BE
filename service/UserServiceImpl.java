package employee.management.service;

import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import employee.management.dto.ServiceResponse;
import employee.management.dto.UserRegRequestDto;
import employee.management.entity.Employee;
import employee.management.entity.User;
import employee.management.exception.BadRequestException;
import employee.management.exception.RecordNotFoundException;
import employee.management.exception.ResourceAlreadyExistsException;
import employee.management.repository.DepartmentRepository;
import employee.management.repository.EmployeeRepository;
import employee.management.repository.UserRepository;
import employee.management.util.CommonUtility;

@Service
public class UserServiceImpl implements UserService{
	
	private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
	
	@Autowired
	CommonUtility commonUtility;
	
	@Autowired
	MessageSource messageSource;

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	EmployeeRepository employeeRepository;
	
	@Autowired
	EmployeeService employeeService;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	DepartmentRepository departmentRepository;

	public ServiceResponse register(UserRegRequestDto request) {
		
		log.info("|_________________User registration starts__________________|");
		
		if ("ADMIN".equalsIgnoreCase(request.getRole())) {
			throw new BadRequestException("Admin registration is not allowed");
		}

		Employee employee = employeeRepository.findByEmail(request.getUsername())
				.orElseThrow(() -> new RecordNotFoundException("Employee not found. Contact administrator."));

		if (userRepository.findByUsername(request.getUsername()).isPresent()) {

			throw new ResourceAlreadyExistsException("Username already exists");
		}

		User user = new User();

		user.setUsername(employee.getEmail());
		user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
		user.setRole(request.getRole());
		user.setIsActive(true);

		User savedUser = userRepository.save(user);
		
		// Create employee automatically
//		if ("EMPLOYEE".equalsIgnoreCase(request.getRole())) {
//
//			Department department = departmentRepository.findById(request.getDepartmentId())
//					.orElseThrow(() -> new RecordNotFoundException("Department not found"));
//
//			Employee employee = new Employee();
//
//			employee.setName(request.getUsername());
//			employee.setEmail(request.getEmail());
//			employee.setDepartment(department);
//
//			// createdBy can be self or admin depending on design
//			employee.setCreatedBy(savedUser);
//
//			employeeRepository.save(employee);
//		}

		JSONObject json = new JSONObject();

		json.put("userId", savedUser.getUserId());
		json.put("username", savedUser.getUsername());
		json.put("role", savedUser.getRole());
		json.put("isActive", savedUser.getIsActive());

		return commonUtility.successResponse("User Registered Successfully", json);

	}

}
