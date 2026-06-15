package employee.management.service;

import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import employee.management.dto.LoginReqDto;
import employee.management.dto.ServiceResponse;
import employee.management.entity.User;
import employee.management.exception.RecordNotFoundException;
import employee.management.repository.UserRepository;
import employee.management.util.CommonUtility;
import employee.management.util.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService{
	
	private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

	@Autowired
	CommonUtility commonUtility;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public ServiceResponse login(LoginReqDto request) {

		log.info("|_________________User login starts__________________|");
		
		User user = userRepository.findByUsername(request.getUsername())
				.orElseThrow(() -> new RecordNotFoundException("Invalid Credentials"));

		if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {

			throw new RecordNotFoundException("Invalid Credentials");
		}

		String token = jwtUtil.generateToken(user);

		JSONObject json = new JSONObject();

		json.put("token", token);
		json.put("username", user.getUsername());
		json.put("role", user.getRole());

		return commonUtility.successResponse("Login Successful", json);
	}

}
