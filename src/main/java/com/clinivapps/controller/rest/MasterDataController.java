
package com.clinivapps.controller.rest;

import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.clinivapps.model.AppResponse;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.Mail;
import com.clinivapps.model.SMS;
import com.clinivapps.model.SectionModel;
import com.clinivapps.model.StudyAdminReport;
import com.clinivapps.model.User;
import com.clinivapps.model.ZoneReportModel;
import com.clinivapps.service.EmailService;
import com.clinivapps.service.MasterDataService;
import com.clinivapps.service.SMSService;
import com.clinivapps.service.SectionService;
import com.clinivapps.service.StudyPatientsService;
import com.clinivapps.service.StudyService;
import com.clinivapps.service.UserService;
import com.clinivapps.util.PasswordProtector;

@Controller
@RequestMapping("/masterdata")
public class MasterDataController {
	public static final String CREATE_VIDEO_ROOM = "/createRoom";
	public static final String GET_PDF = "/getPDF";
	public static final String DECRYPT_STRING = "/decryptStr";
	public static final String ENCRYPT_STRING = "/encryptStr";
	public static final String SEND_APP_UPDATE = "/sendAppUpdate";
	public static final String RESEND_SMS = "/resendSMS";
	public static final String STUDY_ADMIN_REPORT = "/studyAdminReport";
	public static final String ZONE_REPORT = "/zoneReport";
	public static final String SITE_ZONE_REPORT = "/siteZoneReport";
	public static final String PATIENT_COUNT_BY_ZONE = "/patientCountByZone";
	public static final String SOURCE_DOC_COUNT_BY_STATUS_ZONE = "/sourceDocCountByStatusAndZone";
	public static final String SEND_EMAILS = "/sendEmailtoRoles";
	public static final String UPDATE_RAND_FORM = "/updateRandForm";

	@Autowired
	MasterDataService masterDataService;

	@Autowired
	UserService userService;
	
	@Autowired
	SMSService smsService;
	
	@Autowired
	EmailService emailService;
	
	@Autowired
	StudyService studyService;
	
	@Autowired
	StudyPatientsService studyPatientService;
	
	@Autowired
	SectionService sectionService;
	
	@RequestMapping(value = MasterDataController.CREATE_VIDEO_ROOM, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse createVideoRoom() {
		final AppResponse response = new AppResponse();
		try {
			
			masterDataService.createVideo();
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	
	@RequestMapping(value = MasterDataController.GET_PDF, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getPDF() {
		final AppResponse response = new AppResponse();
		try {
			
			masterDataService.getImagePDF();
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = MasterDataController.ENCRYPT_STRING, method = { RequestMethod.GET })
	@ResponseBody
	public String encryptStrring(@RequestParam("input") String input) {
		String response = "";
		response = PasswordProtector.encrypt(input);
		return response;
	}
	@RequestMapping(value = MasterDataController.DECRYPT_STRING, method = { RequestMethod.GET })
	@ResponseBody
	public String decryptStrring(@RequestParam("input") String input) {
		String response = "";
		response = PasswordProtector.decrypt(input);
		return response;
	}
	@RequestMapping(value = MasterDataController.SEND_APP_UPDATE, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse sendUpdateInfo(@RequestParam("role")Integer roleId, @RequestParam("count")Integer count) {
		final AppResponse response = new AppResponse();
		try {
			List<User> userModels = userService.findByStatusRoleId(roleId, "Active", count);
			String role = "Investigator";
			if (roleId == 4) {
				role = "Co-Investigator";
			}
			else if (roleId == 5) {
				role = "Coordinator";
			}
			for (int i = 0; i < userModels.size(); i++) {
				User user = userModels.get(i);
				//user.setMobileNo("8555045372");
					String password = PasswordProtector.decrypt(user.getPassword());
					System.out.print("\n" + user.getMobileNo() + "-" + password);
					 final SMS sms = new SMS();
	                    sms.setPhoneNumber(user.getMobileNo());
	                    sms.setTemplate("ACCOUNT_ACTIVATION_UPDATE");
	                    final Map<String, String> valueMap = new HashMap<String, String>();
	                    valueMap.put("LOGIN", user.getMobileNo());
	                    valueMap.put("PASSWORD",  password);
	                    valueMap.put("ROLE", role);
	                    valueMap.put("NAME", String.valueOf(user.getFullName()));
	                    valueMap.put("LINK", "(http://onelink.to/mihstudy)");
	                    valueMap.put("TITLE", "MIH Study");
	                    valueMap.put("PHARMA", "Sun Pharma.");

	                    sms.setValueMap(valueMap);
	                   smsService.sendSMS(sms);
	                    
                 final Mail mail = new Mail();
                 mail.setTemplateName("Your Account is now Active Update");
                 mail.setSubject("Sun Pharma - MIH Study - App Update / Login Credentials");
                 //mail.setMailTo("venkat@cliniv.in");
                 mail.setMailTo(user.getEmailId());
                 mail.setMailBcc("info@cliniv.in");
                 mail.setValueMap(valueMap);
                 emailService.sendMailWithFile(mail);
				}
			
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = MasterDataController.RESEND_SMS, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse resendAppInfo(@RequestParam("role")Integer roleId, @RequestParam("mobile")String mobile) {
		final AppResponse response = new AppResponse();
		try {
			User user = userService.findByMobileAndRoleId(roleId,mobile);
			String role = "Investigator";
			if (roleId == 4) {
				role = "Co-Investigator";
			}
			else if (roleId == 5) {
				role = "Coordinator";
			}
				//user.setMobileNo("8555045372");
					String password = PasswordProtector.decrypt(user.getPassword());
					System.out.print("\n" + user.getMobileNo() + "-" + password);
					 final SMS sms = new SMS();
	                    sms.setPhoneNumber(user.getMobileNo());
	                    sms.setTemplate("ACCOUNT_ACTIVATION");
	                    final Map<String, String> valueMap = new HashMap<String, String>();
	                    valueMap.put("LOGIN", user.getMobileNo());
	                    valueMap.put("PASSWORD", password);
	                    valueMap.put("ROLE", role);
	                    valueMap.put("NAME", String.valueOf(user.getFullName()));
	                    valueMap.put("LINK", "http://onelink.to/mihstudy");
	                    valueMap.put("TITLE", "SRPL-CLI-PAD Study");
	                    valueMap.put("PHARMA", "Stempeutics Pharma.");
	                    sms.setValueMap(valueMap);
	                    smsService.sendSMS(sms);

	                    final Mail mail = new Mail();
	                    mail.setTemplateName("Your Account is now Active");
	                    mail.setSubject("Stempeutics Pharma - SRPL-CLI-PAD Study - Login Credentials");
	                    mail.setMailTo(user.getEmailId());
	                    mail.setMailBcc("info@cliniv.in");
	                    mail.setValueMap(valueMap);
	                    emailService.sendMailWithFile(mail);
				
			
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = MasterDataController.STUDY_ADMIN_REPORT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getStudyAdminReport(@RequestParam("studyCode")String studyCode) {
		final AppResponse response = new AppResponse();
		try {
			StudyAdminReport dataReport = studyService.getStudyAdminReport();
					response.setResult(dataReport);
					response.setStatus("Success");
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("STUDY ADMIN REPORT");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(0);
					logModel.setDescription("Study Admin Report");
					masterDataService.createLogReport(logModel);
				
			}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = MasterDataController.ZONE_REPORT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getZoneReport(@RequestParam("studyCode")String studyCode) {
		final AppResponse response = new AppResponse();
		try {
			ZoneReportModel dataReport = studyPatientService.findAllZoneReport();
					response.setResult(dataReport);
					response.setStatus("Success");
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("ZONE ADMIN REPORT");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(0);
					logModel.setDescription("Study Zone Report");
					masterDataService.createLogReport(logModel);
				
			}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = MasterDataController.SITE_ZONE_REPORT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getSiteZoneReport(@RequestParam("studyCode")String studyCode) {
		final AppResponse response = new AppResponse();
		try {
			ZoneReportModel dataReport = studyPatientService.findAllSiteZoneReport();
					response.setResult(dataReport);
					response.setStatus("Success");
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("SITE ZONE ADMIN REPORT");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(0);
					logModel.setDescription("Site Zone Report");
					masterDataService.createLogReport(logModel);
				
			}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = MasterDataController.SEND_EMAILS, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse sendEmailToRoles() {
		final AppResponse response = new AppResponse();
		try {
			studyPatientService.sendVisitFollowup();
			response.setStatus("Success");
			response.setMessage("PI Signature added Sucessfully!");
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}
//	@RequestMapping(value = MasterDataController.UPDATE_RAND_FORM, method = { RequestMethod.GET })
//	@ResponseBody
//	public AppResponse getUpdatedFormsByTypeDate() {
//		final AppResponse response = new AppResponse();
//		try {
//			sectionService.updateRandForm();
//			response.setStatus("Success");
//		}
//		catch (Exception e) {
//			e.printStackTrace();
//			response.setMessage("Error occured getting data");
//			response.setStatus("Error");
//		}
//		return response;
//	}
}
