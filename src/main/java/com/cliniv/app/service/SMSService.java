package com.cliniv.app.service;

import org.springframework.stereotype.*;
import org.apache.velocity.app.*;
import org.springframework.beans.factory.annotation.*;
import org.apache.commons.logging.*;
import com.cliniv.app.model.*;
import org.springframework.web.client.*;
import org.apache.velocity.context.*;
import java.io.*;
import org.apache.velocity.*;
import java.util.*;

@Service("smsService")
public class SMSService{
    public static final String VERIFY_NO = "VERIFY_NO";
    public static final String RESET_PASSWORD = "RESET_PASSWORD";
    public static final String ACCOUNT_ACTIVATION = "ACCOUNT_ACTIVATION";
    public static final String ENROLL_CONFIRMAION = "ENROLL_CONFIRMATION";
    public static final String NEW_APPOINTMENT = "NEW_APPOINTMENT";
    public static final String CONFIRM_APPOINTMENT = "CONFIRM_APPOINTMENT";
    public static final String FEEDBACK = "FEEDBACK";
    public static final String NOTIFICATION = "NOTIFICATION";
    public static final String INVITE = "INVITE";
    private Map<String, String> templateMap;
    private static final Log log;
    @Autowired
    private VelocityEngine velocityEngine;
    
    static {
        log = LogFactory.getLog(SMSService.class);
    }
    
    public SMSService() {
        (templateMap = new HashMap<String, String>()).put("VERIFY_NO_TEMPLATE", "Mobile_Verification.vm");
        templateMap.put("RESET_PASSWORD_TEMPLATE", "Mobile_PasswordReset.vm");
        templateMap.put("ACCOUNT_ACTIVATION_TEMPLATE", "Mobile_Activation.vm");
        templateMap.put("ENROLL_CONFIRMATION_TEMPLATE", "Mobile_ConfirmStudy.vm");
        templateMap.put("NEW_APPOINTMENT_TEMPLATE", "Mobile_NewAppointment.vm");
        templateMap.put("CONFIRM_APPOINTMENT_TEMPLATE", "Mobile_ConfirmAppointment.vm");
        templateMap.put("FEEDBACK_TEMPLATE", "Mobile_Feedback.vm");
        templateMap.put("NOTIFICATION_TEMPLATE", "Mobile_Notification.vm");
        templateMap.put("INVITE_TEMPLATE", "Mobile_Invite.vm");
    }
    
    public void sendSMS(final SMS sms) {
        try {
            final RestTemplate restTemplate = new RestTemplate();
            final Template template = velocityEngine.getTemplate((String)templateMap.get(String.valueOf(sms.getTemplate()) + "_TEMPLATE"));
            final VelocityContext velocityContext = new VelocityContext();
            final Map<String, String> valueMap = (Map<String, String>)sms.getValueMap();
            if (valueMap != null) {
                for (final String key : valueMap.keySet()) {
                    velocityContext.put(key, (Object)valueMap.get(key));
                }
            }
            final StringWriter stringWriter = new StringWriter();
            template.merge((Context)velocityContext, (Writer)stringWriter);
            final String messageStr = stringWriter.toString();
            String mobileNumber = "+91" + sms.getPhoneNumber();
 	       	
//	          Twilio.init(ClinivProperty.getInstance().getProperties("sms.accountSID"), ClinivProperty.getInstance().getProperties("sms.token"));
//	          Message message = Message
//	        	      .creator(new PhoneNumber(mobileNumber), new PhoneNumber(ClinivProperty.getInstance().getProperties("sms.number")),
//	        	        "ClinIV")
//	        	      .setBody(messageStr)
//	        	      .create();
//	          System.out.println(message.getSid());
//            
        }
        catch (Exception e) {
            SMSService.log.error((Object)"Send SMS failed", (Throwable)e);
        }
    }
}

