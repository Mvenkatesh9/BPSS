
package com.cliniv.app.controller.rest;

import com.cliniv.app.model.OTP;
import com.cliniv.app.model.ForgotPassword;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestMethod;
import com.cliniv.app.model.LoginResponseModel;
import com.cliniv.app.model.AppResponse;
import org.springframework.web.bind.annotation.RequestBody;
import com.cliniv.app.model.LoginRequestModel;
import org.slf4j.LoggerFactory;
import com.cliniv.app.service.EmailService;
import com.cliniv.app.service.OTPService;
import com.cliniv.app.service.SMSService;
import com.cliniv.app.dao.DeviceTokenDAO;
import com.cliniv.app.entity.UserEntity;

import org.springframework.beans.factory.annotation.Autowired;
import com.cliniv.app.service.UserService;
import org.slf4j.Logger;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({ "/login" })
public class LoginRestController
{
    public static final String AUTHENTICATE = "/authenticate";
    public static final String FORGOT_PASSWORD = "/forgotPassword";
    public static final String CREATE_USER = "/createUser";
    private static final String SEND_SMS_OTP = "/sendSMSOtp";
    private static final String CHANGE_PASSWORD = "/changepassword";
    private static final Logger logger;
    @Autowired
    UserService userService;
    @Autowired
    DeviceTokenDAO deviceTokenDAO;
    @Autowired
    OTPService otpService;
    @Autowired
    SMSService smsService;
    @Autowired
    EmailService emailService;
    
    static {
        logger = LoggerFactory.getLogger(LoginRestController.class);
    }
    
    @RequestMapping(value = LoginRestController.AUTHENTICATE, method = { RequestMethod.POST })
    @ResponseBody
    public AppResponse authenticate(@RequestBody LoginRequestModel loginDetails) {
        final AppResponse response = new AppResponse();
        try {
            if (loginDetails != null) {
                LoginResponseModel loginResponse = userService.isValid(loginDetails);
                if (loginResponse != null) {
    	        	System.out.println("SuccessCh : " + loginResponse.getUserId());
                    response.setResult(loginResponse);
                    response.setStatus("Success");
                }
                else {
                    response.setMessage("Invalid Details, Please Try Again!");
                    response.setStatus("Fail");
                }
            }
        }
        catch (Exception e) {
            response.setMessage("Please enter valid details");
            response.setStatus("Fail");
        }
        return response;
    }
        
    @RequestMapping(value = LoginRestController.FORGOT_PASSWORD, method = { RequestMethod.POST })
    @ResponseBody
    public AppResponse forgotPassword(@RequestBody final ForgotPassword forgotPassword) {
        LoginRestController.logger.info("Request received for login");
        final AppResponse response = new AppResponse();
        try {
            final OTP otp = new OTP();
            otp.setOtp(forgotPassword.getOtp());
            UserEntity user = userService.findByUsername(forgotPassword.getUserName());
            if (forgotPassword.getNewPassword() != null && forgotPassword.getConfirmPassword() != null && forgotPassword.getNewPassword().equals(forgotPassword.getConfirmPassword())) {
                if (user != null) {
                    otp.setVerificationId(user.getPhone().toString());
                    otp.setType("MOBILE");
                    otpService.verifyOTP(otp);
                    if ("VERIFIED".equals(otp.getStatus())) {
                        //this.userService.updatePassword(forgotPassword, user.getUserSecurityId());
                        response.setMessage("Success");
                        response.setStatus("Success");
                    }
                    else if ("EXPIRED".equals(otp.getStatus())) {
                        response.setMessage("OTP Expired. Please generate another OTP");
                        response.setStatus("Fail");
                    }
                    else {
                        response.setMessage("Invalid OTP");
                        response.setStatus("Fail");
                    }
                }
                else {
                    response.setMessage("Invalid Login Id");
                    response.setStatus("Fail");
                }
            }
            else {
                response.setMessage("Password and confirm  password does not match");
                response.setStatus("Fail");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            response.setMessage("Error occuured while updating password");
            response.setStatus("Error");
        }
        return response;
    }
    
    @RequestMapping(value = LoginRestController.CREATE_USER, method = { RequestMethod.POST })
    @ResponseBody
    public AppResponse createUser(@RequestBody UserEntity userEnt) {
        final AppResponse response = new AppResponse();
        try {
            if (userEnt != null) {
                if (userService.createUser(userEnt)) {
                	 response.setMessage("User Created Successfully!");
                    response.setStatus("Success");
                }
                else {
                    response.setMessage("Invalid Details, Please Try Again!");
                    response.setStatus("Fail");
                }
            }
        }
        catch (Exception e) {
            response.setMessage("Please enter valid details");
            response.setStatus("Fail");
        }
        return response;
    }
}
