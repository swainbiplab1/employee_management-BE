package employee.management.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import employee.management.dto.DepartmentResponseDto;
import employee.management.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {
	
	private static final Logger log = LoggerFactory.getLogger(DepartmentServiceImpl.class);

	@Autowired
	DepartmentRepository departmentRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	public List<DepartmentResponseDto> getAllDepartments() {
		
		String encode = passwordEncoder.encode("ramram");
		
		log.info("Encoded password:::::  {}", encode); 

		return departmentRepository.findAll().stream()
				.map(dept -> new DepartmentResponseDto(dept.getDepartmentId(), dept.getDepartmentName())).toList();
	}
}
