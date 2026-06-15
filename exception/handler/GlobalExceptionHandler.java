package employee.management.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import employee.management.dto.ServiceResponse;
import employee.management.exception.BadRequestException;
import employee.management.exception.DuplicateEmployeeException;
import employee.management.exception.DuplicateProjectException;
import employee.management.exception.RecordNotFoundException;
import employee.management.exception.ResourceAlreadyExistsException;
import employee.management.util.Constants;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceAlreadyExistsException.class)
	public ResponseEntity<ServiceResponse> handleRecordAlreadyExistsException(ResourceAlreadyExistsException ex) {

		ServiceResponse response = new ServiceResponse(Constants.MESSAGE_STATUS.FAILED, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}

	@ExceptionHandler(RecordNotFoundException.class)
	public ResponseEntity<ServiceResponse> handleRecordNotFoundException(RecordNotFoundException ex) {

		ServiceResponse response = new ServiceResponse(Constants.MESSAGE_STATUS.FAILED, ex.getMessage(), null);
		
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ServiceResponse> handleException(Exception ex) {

		ServiceResponse response = new ServiceResponse(Constants.MESSAGE_STATUS.FAILED, "Something went wrong", null);

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}
	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ServiceResponse> handleBadRequestException(BadRequestException ex) {

		ServiceResponse response = new ServiceResponse(Constants.MESSAGE_STATUS.FAILED, ex.getMessage(), null);

		return ResponseEntity.badRequest().body(response);
	}
	
	@ExceptionHandler(DuplicateProjectException.class)
	public ResponseEntity<ServiceResponse> handleDuplicateProjectException(DuplicateProjectException ex) {

		ServiceResponse response = new ServiceResponse(Constants.MESSAGE_STATUS.FAILED, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}
	
	@ExceptionHandler(DuplicateEmployeeException.class)
	public ResponseEntity<ServiceResponse> handleDuplicateEmployeeException(DuplicateEmployeeException ex) {

		ServiceResponse response = new ServiceResponse(Constants.MESSAGE_STATUS.FAILED, ex.getMessage(), null);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}
	
	
}
