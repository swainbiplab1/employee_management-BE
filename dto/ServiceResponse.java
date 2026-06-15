package employee.management.dto;

import java.util.List;

import org.json.simple.JSONObject;

public class ServiceResponse {

	private String code;
	
	private String message;
	
	private List<JSONObject> object;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<JSONObject> getObject() {
		return object;
	}

	public void setObject(List<JSONObject> object) {
		this.object = object;
	}

	public ServiceResponse(String code, String message, List<JSONObject> object) {
		super();
		this.code = code;
		this.message = message;
		this.object = object;
	}
	
	
}
