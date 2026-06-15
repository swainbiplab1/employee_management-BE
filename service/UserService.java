package employee.management.service;

import employee.management.dto.ServiceResponse;
import employee.management.dto.UserRegRequestDto;

public interface UserService {

	ServiceResponse  register(UserRegRequestDto request);

}
