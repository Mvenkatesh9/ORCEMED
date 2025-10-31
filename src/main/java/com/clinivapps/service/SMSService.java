package com.clinivapps.service;

import org.springframework.stereotype.*;
import org.springframework.beans.factory.annotation.*;
import org.apache.commons.logging.*;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.context.Context;

import com.clinivapps.model.*;
import org.springframework.web.client.*;
import java.io.*;
import com.clinivapps.util.*;
import java.util.*;
import org.springframework.http.*;

@Service("smsService")
public class SMSService
{
    public static final String VERIFY_NO = "VERIFY_NO";
    public static final String RESET_PASSWORD = "RESET_PASSWORD";
    public static final String ACCOUNT_ACTIVATION = "ACCOUNT_ACTIVATION";
    public static final String ACCOUNT_ACTIVATION_UPDATE = "ACCOUNT_ACTIVATION_UPDATE";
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
        templateMap.put("ACCOUNT_ACTIVATION_UPDATE_TEMPLATE", "Mobile_Activation_Update.vm");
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
            String message = stringWriter.toString();
            String baseURL = ClinIVProperty.getInstance().getProperties("sms.url");
            baseURL = String.valueOf(baseURL) + "&mobilenumber=" + sms.getPhoneNumber();
            baseURL = String.valueOf(baseURL) + "&message=" + message;
            SMSService.log.info((Object)("Sending text message to " + sms.getPhoneNumber()));
            ResponseEntity<String> response = (ResponseEntity<String>)restTemplate.getForEntity(baseURL, String.class, new Object[0]);
            SMSService.log.info((Object)("Response received from SMS country " + (String)response.getBody()));
            System.out.print((String)response.getBody());
        }
        catch (Exception e) {
            SMSService.log.error((Object)"Send SMS failed", (Throwable)e);
            System.out.print(e.getMessage());
        }
    }
}

