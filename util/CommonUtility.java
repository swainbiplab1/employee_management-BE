package employee.management.util;

import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONObject;
import org.springframework.stereotype.Component;

import employee.management.dto.ServiceResponse;

@Component
public class CommonUtility {

	public ServiceResponse successResponse(String message) {

		return new ServiceResponse(Constants.MESSAGE_STATUS.SUCCESS, message, null);
	}

	public ServiceResponse successResponse(String message, JSONObject data) {

		List<JSONObject> list = new ArrayList<>();
		list.add(data);

		return new ServiceResponse(Constants.MESSAGE_STATUS.SUCCESS, message, list);
	}

	public ServiceResponse failedResponse(String message) {

		return new ServiceResponse(Constants.MESSAGE_STATUS.FAILED, message, null);
	}
}
