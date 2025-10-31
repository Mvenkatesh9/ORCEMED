package com.clinivapps.controller.web;

import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import com.clinivapps.model.DisplayPicture;
import com.clinivapps.model.ForgotPassword;
import com.clinivapps.model.Mail;
import com.clinivapps.model.OTP;
import com.clinivapps.model.Role;
import com.clinivapps.model.User;
import com.clinivapps.model.UserSecurityContext;
import com.clinivapps.service.DisplayPictureService;
import com.clinivapps.service.EmailService;
import com.clinivapps.service.MasterDataService;
import com.clinivapps.service.OTPService;
import com.clinivapps.service.UserService;
import com.clinivapps.util.ClinIVProperty;
import com.clinivapps.util.PasswordProtector;
import com.clinivapps.util.Util;

@Controller
@RequestMapping("/web/auth")
public class LoginController {

	@Autowired
	UserService userService;

	@Autowired
	OTPService otpService;

	@Autowired
	EmailService emailService;

	@Autowired
	MasterDataService masterDataService;

	@Autowired
	DisplayPictureService displayPictureService;

	protected static Logger logger = Logger.getLogger("controller");

	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public ModelAndView getLoginPage(@RequestParam(value = "error", required = false) boolean error, ModelMap model) {
		logger.debug("Received request to show login page");
		ModelAndView mnv = new ModelAndView();
		System.out.println("Received request to show login page");
		if (error == true) {
			// Assign an error message
			mnv.addObject("error", "You have entered an invalid username or password! or Study Access disabled!");
		} else {
			mnv.addObject("error", "");
		}
		mnv.addObject("url", "./support.do");
		mnv.addObject("url_name", "Support");
		mnv.setViewName("/web/auth/loginpage");
		return mnv;
	}

	@RequestMapping(value = "/common.do", method = RequestMethod.GET)
	public String getCommonPage(HttpServletRequest request) {
		System.out.println("Received request to show common page");
		UserSecurityContext context = null;
		String page = "";
		if (SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof UserSecurityContext) {
			boolean isAdmin = false;

			boolean isCompany = false; // Sponsor Login

			boolean isMedical = false; // Medical Login

			boolean isMarketing = false; // Medical Login

			boolean isDataManager = false; // Data Manager Login

			boolean isQC = false; // Quality Control Login

			boolean isCRA = false; // CRA Login
			
			boolean isReviewer = false; // CRA Login
			
			boolean isPM = false; // CRA Login
			
			boolean isQA = false; // CRA Login


			context = (UserSecurityContext) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (context != null) {
				for (Role role : context.getAuthorities()) {
					if ("ROLE_ADMIN".equalsIgnoreCase(role.getName())) {
						isAdmin = true;
					} else if ("ROLE_SPONSOR_ADMIN".equalsIgnoreCase(role.getName())) {
						isCompany = true;
					} else if ("ROLE_MEDICAL_TEAM".equalsIgnoreCase(role.getName())) {
						isCompany = true;
					} else if ("ROLE_MARKETING_TEAM".equalsIgnoreCase(role.getName())) {
						isCompany = true;
					} else if ("ROLE_DATA_MANAGER".equalsIgnoreCase(role.getName())) {
						isDataManager = true;
					} else if ("ROLE_QUALITY_CONTROL".equalsIgnoreCase(role.getName())) {
						isQC = true;
					} else if ("ROLE_CRA".equalsIgnoreCase(role.getName())) {
						isCRA = true;
					}else if ("ROLE_REVIEWER".equalsIgnoreCase(role.getName())) {
						isReviewer = true;
					}else if ("ROLE_QA".equalsIgnoreCase(role.getName())) {
						isQA = true;
					}else if ("ROLE_PM".equalsIgnoreCase(role.getName())) {
						isPM = true;
					}
				}
			}
			request.getSession().setAttribute("UserSecuritId", context.getUserSecurityId());
			DisplayPicture dp = displayPictureService.getUserDisplayPicture(context.getUserSecurityId());
			if (dp != null) {
				request.getSession().setAttribute("profiePicture", dp);
			}

			if (isAdmin) {
				page = "redirect:/web/admin/dashboard";
			}

			else if (isCompany) {
				page = "redirect:/web/sponsor/dashboard";
			}

			else if (isMedical) {
				page = "redirect:/web/medical/dashboard";
			} else if (isMarketing) {
				page = "redirect:/web/marketing/dashboard";
			} else if (isDataManager) {
				page = "redirect:/web/datamanager/dashboard";
			} else if (isQC) {
				page = "redirect:/web/qc/dashboard";
			} else if (isCRA) {
				page = "redirect:/web/cra/dashboard";
			}else if (isReviewer) {
				page = "redirect:/web/reviewer/dashboard";
			}else if (isPM) {
				page = "redirect:/web/pm/dashboard";
			}else if (isQA) {
				page = "redirect:/web/qa/dashboard";
			}
		}

		return page;
	}

	@RequestMapping(value = "/sendFPLinkToEmail.do", method = RequestMethod.GET)
	public @ResponseBody String verifyEmailId(@RequestParam String email) {
		int secId = 0;
		try {
			secId = userService.getUserSecurityId(email);
			OTP emailOTP = new OTP();
			emailOTP.setSecurityId(secId);
			emailOTP.setVerificationId(email);
			emailOTP.setType("EMAIL");
			emailOTP = otpService.reCreateOTP(emailOTP);
			sendEmailForVerification(emailOTP);
		} catch (Exception e) {
			secId = 0;
		}
		return secId > 0 ? "true" : "false";
	}

	@RequestMapping(value = "/fpForm.do", method = RequestMethod.GET)
	public ModelAndView getForgotPasswordForm(Model model, @RequestParam String token) { // TODO: after clicking on the
		Map<String, String> map = verifyToken(token);
		ModelAndView mnv = new ModelAndView();
		mnv.addObject("statusMsg", map.get("statusMsg"));
		mnv.addObject("email", map.get("email"));
		mnv.addObject("url", "./support.do");
		mnv.addObject("url_name", "Support");
		mnv.setViewName("/web/auth/forgotpassword");
		return mnv;
	}

	@RequestMapping(value = "/updatePassword.do", method = RequestMethod.POST)
	public String setUpdatePassword(@RequestParam("email") String email, @RequestParam("newPassword") String np,
			@RequestParam("confirmPassword") String cnp) {
		try {
			ForgotPassword fp = new ForgotPassword();
			fp.setUserName(email);
			fp.setNewPassword(np);
			int secId = userService.getUserSecurityId(email);
			userService.updatePassword(fp, secId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "redirect:/web/auth/login.do";
	}

	private void sendEmailForVerification(OTP emailOTP) {
		try {
			Mail mail = new Mail();
			mail.setTemplateName(EmailService.RESET_PASSWORD);
			mail.setMailTo(emailOTP.getVerificationId());
			String url = ClinIVProperty.getInstance().getProperties("cliniv.appurl") + "web/auth/fpForm.do?token=";
			String token = emailOTP.getVerificationId() + "CLINIV" + PasswordProtector.decrypt(emailOTP.getOtp());
			String encryteptoken = PasswordProtector.encrypt(token);
			encryteptoken = encryteptoken.replace('/', '.').replace('+', '-');
			url = url + encryteptoken;
			String name = "";
			User user = userService.findUserByEmailId(emailOTP.getVerificationId());
			if (user != null)
				name = Util.getTitle(user.getFullName());
			Map<String, String> map = new HashMap<String, String>();
			map.put("URL", url);
			map.put("NAME", name);
			mail.setValueMap(map);
			//mail.setMailCc("venkat@cliniv.in");
			mail.setSubject("Cliniv - EDC Study - Forgot Password");
			emailService.sendMail(mail);
			System.out.print("User:" + mail.getMailTo());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private Map<String, String> verifyToken(String token) {
		Map<String, String> map = new HashMap<String, String>();
		token = token.replace('.', '/').replace('-', '+');
		String decryptedPassword = PasswordProtector.decrypt(token);
		StringTokenizer tokenizer = new StringTokenizer(decryptedPassword, "CLINIV");
		String emailId = tokenizer.nextToken();
		String decToken = tokenizer.nextToken();
		OTP otp = new OTP();
		otp.setOtp(decToken);
		otp.setVerificationId(emailId);
		otp.setType("EMAIL");
		otp = otpService.verifyOTP(otp);
		if ("VERIFIED".equals(otp.getStatus())) {
			map.put("statusMsg", "success");
		} else if ("EXPIRED".equals(otp.getStatus())) {
			map.put("statusMsg", "fail");
		} else {
			map.put("statusMsg", "fail");
		}
		map.put("email", emailId);
		return map;
	}

}
