package employee.management.service;

import employee.management.dto.LoginReqDto;
import employee.management.dto.ServiceResponse;

public interface AuthService {

	ServiceResponse login(LoginReqDto request);

}
