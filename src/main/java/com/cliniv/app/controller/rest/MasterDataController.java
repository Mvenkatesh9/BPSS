
package com.cliniv.app.controller.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.cliniv.app.entity.UserEntity;
import com.cliniv.app.model.AWSImageModel;
import com.cliniv.app.model.AppResponse;
import com.cliniv.app.model.RequestModel;
import com.cliniv.app.service.MasterDataService;
import com.cliniv.app.service.UserService;

@Controller
@RequestMapping("/masterdata")
public class MasterDataController {
	public static final String GET_ALL_REQUESTS_BY_USER = "/getAllRequestsbyUser";
	public static final String CREATE_REQUEST = "/createRequest";
	public static final String CREATE_NEW_USER = "/createNewUser";

	@Autowired
	MasterDataService masterDataService;

	@Autowired
	UserService userService;

	@RequestMapping(value = MasterDataController.CREATE_REQUEST, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse create(@RequestBody RequestModel signatureModel) {
		final AppResponse response = new AppResponse();
		try {
			if (masterDataService.createRequest(signatureModel)) {
				response.setMessage("Request Added Successfully!");
				response.setStatus("Success");
			} else {
				response.setMessage("Date Not Matched, Please Contact Admin");
				response.setStatus("Fail");
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}

	@RequestMapping(value = MasterDataController.CREATE_NEW_USER, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse createNewUser(@RequestBody UserEntity userModel) {
		final AppResponse response = new AppResponse();
		try {
			if (userService.createUser(userModel)) {
				response.setMessage("User Created Successfully!");
				response.setStatus("Success");
			} else {
				response.setMessage("User Already Created!, Please login");
				response.setStatus("Fail");
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}

	@RequestMapping(value = MasterDataController.GET_ALL_REQUESTS_BY_USER, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getAllRequestsByUser(@RequestParam("userName") String userName) {
		final AppResponse response = new AppResponse();
		try {
			System.out.print("Data" + "Testtt");
			response.setResult(masterDataService.getRequestsByUser(userName));
			response.setStatus("Success");
		} catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}

}
