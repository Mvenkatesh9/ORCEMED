package com.clinivapps.controller.web;

import java.awt.Desktop;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import com.clinivapps.dao.DisplayPictureDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.entity.SponsorTrailSiteEntity;
import com.clinivapps.entity.UserEntity;
import com.clinivapps.model.StudyModel;
import com.clinivapps.model.StudyReportModel;
import com.clinivapps.model.TreatmentReportModel;
import com.clinivapps.model.ConsolidatedReportModel;
import com.clinivapps.model.DemographicReportModel;
import com.clinivapps.model.InvestigationsReportModel;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.Mail;
import com.clinivapps.model.PatientCountReportModel;
import com.clinivapps.model.QueryDetailsModel;
import com.clinivapps.model.QueryModel;
import com.clinivapps.model.QuestionModel;
import com.clinivapps.model.SMS;
import com.clinivapps.model.SectionModel;
import com.clinivapps.model.SiteCountReportModel;
import com.clinivapps.model.SiteReportModel;
import com.clinivapps.model.SourceDocumentModel;
import com.clinivapps.model.StudyDocumentModel;
import com.clinivapps.model.TrialSiteModel;
import com.clinivapps.model.User;
import com.clinivapps.model.VisitSectionModel;
import com.clinivapps.model.ZoneReportModel;
import com.clinivapps.service.StudyService;
import com.clinivapps.service.CommonTeamService;
import com.clinivapps.service.EmailService;
import com.clinivapps.service.MasterDataService;
import com.clinivapps.service.QueryService;
import com.clinivapps.service.QuestionService;
import com.clinivapps.service.SMSService;
import com.clinivapps.service.SectionService;
import com.clinivapps.service.StudyPatientsService;
import com.clinivapps.service.UserService;
import com.clinivapps.util.ClinIVException;
import com.clinivapps.util.OTPUtil;
import com.clinivapps.util.PasswordProtector;

@Controller
@RequestMapping("/web/admin")
public class AdminDashboardController {

	@Autowired
	DisplayPictureDAO dispictureDAO;
	@Autowired
	UserDAO userDAO;
	@Autowired
	UserService userService;

	@Autowired
	StudyService studyService;

	@Autowired
	EmailService emailService;

	@Autowired
	SMSService smsService;

	@Autowired
	StudyPatientsService studyPatientService;

	@Autowired
	CommonTeamService commonTeamService;

	@Autowired
	SectionService sectionService;

	@Autowired
	QuestionService questionService;

	@Autowired
	MasterDataService masterDataService;

	@Autowired
	QueryService queryService;

	protected static Logger logger = Logger.getLogger("controller");

	@RequestMapping(value = "/dashboard", method = RequestMethod.GET)
	public ModelAndView geUserValidatorPage(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				StudyReportModel reportModel = studyService.getStudyDashboardReportsData();
				mnv.addObject("reportModel", reportModel);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("CLINIV ADMIN LOGGED IN");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Cliniv Admin Logged into the System");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/dashboard");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/crf", method = RequestMethod.GET)
	public ModelAndView getCrf(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", sectionService.findAllVisits());
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("CRF Visits");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Case Report Form Visits");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/admin/sections");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/sectionsByVisit", method = RequestMethod.GET)
	public ModelAndView getSectionByVisit(HttpServletRequest request, Model model, @RequestParam Integer visitId,
			@RequestParam String visitName) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", sectionService.findByVisitId(visitId));
					mnv.addObject("visitName", visitName);
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("CRF Visits");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Case Report Form Visits");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/admin/sectionsByVisit");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/formFields", method = RequestMethod.GET)
	public ModelAndView getFormFields(HttpServletRequest request, Model model, @RequestParam Integer sectionId,
			@RequestParam String sectionName) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			System.out.println(userSecuritId);
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());

			if (userEnt != null) {

				try {
					model.addAttribute("questionsList", questionService.findBySectionId(sectionId));
					model.addAttribute("section", sectionName);
				} catch (Exception e) {
					model.addAttribute("questionList", e.getMessage());
				}

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("FORM FIELDS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("List of Fields for " + sectionName);
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/questions");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/createQuestion", method = RequestMethod.POST)
	public ModelAndView createQuestion(@RequestParam Map<String, String[]> reqParam,
			@RequestParam("sectionId") String sectionId, @RequestParam("crf") String crfId, HttpServletRequest request,
			Model model) {
		ModelAndView mnv = new ModelAndView();

		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			System.out.println(userSecuritId);
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			try {
				ArrayList<String> questionArray = new ArrayList<String>();
				ArrayList<String> typeArray = new ArrayList<String>();
				ArrayList<String> commentsArray = new ArrayList<String>();
				ArrayList<String> optionsArray = new ArrayList<String>();

				Map map = request.getParameterMap();
				for (Object key : map.keySet()) {
					String keyStr = (String) key;
					String[] value = (String[]) map.get(keyStr);
					System.out.println(" Length: " + value.length);
					for (int i = 0; i < value.length; i++) {
						if (key.equals("question")) {
							System.out.println("question : " + value[i]);
							questionArray.add(value[i]);
						} else if (key.equals("type")) {
							System.out.println("type : " + value[i]);
							typeArray.add(value[i]);
						} else if (key.equals("comments")) {
							System.out.println("comments : " + value[i]);
							commentsArray.add(value[i]);
						} else if (key.equals("options")) {
							System.out.println("options : " + value[i]);
							optionsArray.add(value[i]);
						}
					}
				}
				if (questionArray.size() == typeArray.size()) {
					for (int i = 0; i < questionArray.size(); i++) {
						QuestionModel questionModel = new QuestionModel();
						if (typeArray.get(i).equals("Fill_Blank")) {
							questionModel.setSectionId(Integer.parseInt(sectionId));
							questionModel.setQuestionTitle(questionArray.get(i));
							questionModel.setQuestionType(typeArray.get(i));
							questionModel.setQuestionComments(commentsArray.get(i));
							model.addAttribute("question", questionModel);
							questionService.createQuestion(model);

						} else {
							questionModel.setSectionId(Integer.parseInt(sectionId));
							questionModel.setQuestionTitle(questionArray.get(i));
							questionModel.setQuestionType(typeArray.get(i));
							questionModel.setQuestionComments(commentsArray.get(i));
							questionModel.setOptions(optionsArray.get(i));
							model.addAttribute("question", questionModel);
							questionService.createQuestion(model);
						}
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			mnv.setViewName("redirect:/web/admin/questions");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;

	}

	@RequestMapping(value = "/getSectionByCRF", method = RequestMethod.GET)
	public @ResponseBody String getSectionByCRF(@RequestParam String crfId, Model model) {
		StringBuilder buffer = new StringBuilder();
		List<SectionModel> sectionsList = new ArrayList<SectionModel>();
		Map<String, String> tmap = new HashMap<String, String>();
		sectionsList = sectionService.findByVisitId(Integer.parseInt(crfId));
		if (null != sectionsList & sectionsList.size() > 0) {
			for (int j = 0; j < sectionsList.size(); j++) {
				tmap.put(sectionsList.get(j).getSectionId().toString(), sectionsList.get(j).getTitle());
			}
		}
		model.addAttribute("sectionsList", sectionsList);
		for (String key : tmap.keySet()) {
			buffer.append("<option value=" + key + ">" + tmap.get(key) + "</option>");
		}
		return buffer.toString();
	}

	@RequestMapping(value = "/createSection", method = RequestMethod.POST)
	public ModelAndView createSection(@RequestParam Map<String, String[]> reqParam, @RequestParam("crfId") String crfId,
			HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());

			try {
				ArrayList<String> sectionArray = new ArrayList<String>();
				ArrayList<String> descriptionArray = new ArrayList<String>();

				Map map = request.getParameterMap();
				for (Object key : map.keySet()) {
					String keyStr = (String) key;
					String[] value = (String[]) map.get(keyStr);
					System.out.println(" Length: " + value.length);
					for (int i = 0; i < value.length; i++) {
						if (key.equals("section")) {
							System.out.println("Section : " + value[i]);
							sectionArray.add(value[i]);
						} else if (key.equals("description")) {
							System.out.println("Description : " + value[i]);
							descriptionArray.add(value[i]);
						}

					}
				}

				if (sectionArray.size() == descriptionArray.size()) {

					for (int i = 0; i < sectionArray.size(); i++) {
						SectionModel sectionModel = new SectionModel();
						sectionModel.setTitle(sectionArray.get(i));
						sectionModel.setDescription(descriptionArray.get(i));
						model.addAttribute("section", sectionModel);
						sectionService.createSection(model);
					}
				}

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("CREATE SECTION");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Sponsor Logged into the System");
				masterDataService.createLogReport(logModel);
			} catch (Exception e) {
				e.printStackTrace();
			}

			mnv.setViewName("redirect:/web/admin/sections");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;

	}

	@RequestMapping(value = "/medicalTeam", method = RequestMethod.GET)
	public ModelAndView getAllMeidcalTeam(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());

			if (userEnt != null) {
				try {
					model.addAttribute("managerList", commonTeamService.findAllMedicalTeam());
					model.addAttribute("type", "Medical Team");
				} catch (Exception e) {
					model.addAttribute("managerList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("MEDICAL TEAM");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Medical Team List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/commonTeam");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;
	}

	@RequestMapping(value = "/marketingTeam", method = RequestMethod.GET)
	public ModelAndView getAllMarketingTeam(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());

			if (userEnt != null) {
				try {
					model.addAttribute("managerList", commonTeamService.findAllMarketingTeam());
					model.addAttribute("type", "Marketing Team");
				} catch (Exception e) {
					model.addAttribute("managerList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("MARKETING TEAM");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Medical Team List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/commonTeam");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;
	}

	@RequestMapping(value = "/craTeam", method = RequestMethod.GET)
	public ModelAndView getAllCRATeam(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("managerList", commonTeamService.findAllMarketingTeam());
					model.addAttribute("type", "CRA Team");
				} catch (Exception e) {
					model.addAttribute("managerList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("CRA TEAM");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("CRA Team List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/commonTeam");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;
	}

	@RequestMapping(value = "/updatePassword", method = RequestMethod.POST)
	public ModelAndView updatePassword(Model model, @RequestParam("email") String email,
			@RequestParam("newPassword") String newPassword, @RequestParam("confirmPassword") String confirmPassword)
			throws ClinIVException {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		// companyManagerService.updateManagerStatus(managerId,status);
		userService.updatePassword(email, newPassword);
		mnv.setViewName("redirect:/web/admin/dashboard");
		return mnv;
	}

	@RequestMapping(value = "/updateUserStatus", method = RequestMethod.POST)
	public ModelAndView updateStatus(Model model, @RequestParam("userId") Integer userId,
			@RequestParam("viewName") String viewName, @RequestParam("statusValue") String statusValue) {
		ModelAndView mnv = new ModelAndView();
		userService.updateUserStatus(userId, statusValue);
		model.addAttribute("directorstatus");
		if (viewName.equals("Medical Team"))
			mnv.setViewName("redirect:/web/admin/medicalTeam");

		else
			mnv.setViewName("redirect:/web/admin/marketingTeam");

		return mnv;
	}

	@RequestMapping(value = "/changePassword", method = RequestMethod.GET)
	public ModelAndView forgotPasswordByCompanyId(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());

			if (userEnt != null) {

				try {
					model.addAttribute("email", userEnt.getEmailId());
				} catch (Exception e) {
					model.addAttribute("email", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("CHANGE PASSWORD");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Change Password");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/changePassword");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/studyInfo", method = RequestMethod.GET)
	public ModelAndView getStudyData(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());

			if (userEnt != null) {

				try {
					List<StudyModel> studyList = studyService.findAll();
					model.addAttribute("studyData", studyList.get(0));
					// model.addAttribute("therapeuticList", therapeuticService.findAll());

				} catch (Exception e) {
					model.addAttribute("studyList", e.getMessage());
				}

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STYDY INFORMATION");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Complete Study Information");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/studyInfo");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;
	}

	@RequestMapping(value = "/userManuals", method = RequestMethod.GET)
	public ModelAndView getUserManuals(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("USER MANUALS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("All Stakeholder User Manuals");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/userManuals");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/studyDocuments", method = RequestMethod.GET)
	public ModelAndView getStudyDocumentsByStudy(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("docsList", studyService.getStudyDocumentData("ALL"));
				} catch (Exception e) {
					model.addAttribute("docsList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY DOCUMENTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("All the Study Documents List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/studyDocuments");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/createDocument", method = RequestMethod.POST)
	public ModelAndView createDocument(@RequestParam("title") String documentTitle,
			@RequestParam("file") MultipartFile file, HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {

				try {
					StudyDocumentModel studyDocModel = new StudyDocumentModel();
					studyDocModel.setFileType("PDF");
					studyDocModel.setTitle(documentTitle);
					model.addAttribute("study", studyDocModel);
					model.addAttribute("file", file);

					studyService.createStudyDocument(model);

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mnv.setViewName("redirect:/web/admin/studyDocuments");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;

	}

	@RequestMapping(value = "/trialSites", method = RequestMethod.GET)
	public ModelAndView getTrailSitesById(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {

				try {
					model.addAttribute("trailSiteList", studyService.getAllSites());
				} catch (Exception e) {
					model.addAttribute("trailSiteList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("TRIAL SITES");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("List of Trial Sites");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/trialsites");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/createTrialSite", method = RequestMethod.POST)
	public ModelAndView createTrailSite(@RequestParam("siteName") String siteName,
			@RequestParam("location") String location, @RequestParam("address") String address,
			@RequestParam("siteCode") String siteCode, @RequestParam("state") String state,
			@RequestParam("zone") String zone, HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					TrialSiteModel trailSiteModel = new TrialSiteModel();
					trailSiteModel.setLocation(location);
					trailSiteModel.setSiteName(siteName);
					trailSiteModel.setAddress(address);
					trailSiteModel.setSiteCode(siteCode);
					trailSiteModel.setState(state);
					trailSiteModel.setZone(zone);
					model.addAttribute("trailSite", trailSiteModel);
					studyService.createTrailSite(model);

				} catch (Exception e) {
					e.printStackTrace();
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ADD NEW TRIAL SITE");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("New Trial Site");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("redirect:/web/admin/trialSites");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;

	}

	@RequestMapping(value = "/trialSiteUsers", method = RequestMethod.GET)
	public ModelAndView getTrailSitesUsersById(HttpServletRequest request, @RequestParam Integer siteId,
			@RequestParam String siteNameL, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("siteId", siteId);
					model.addAttribute("siteNameL", siteNameL);
					model.addAttribute("userList", studyService.getSiteUsersBySite(siteId, siteNameL));
				} catch (Exception e) {
					model.addAttribute("userList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("TRIAL SITE USERS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("List of Trial Site Users");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/siteTeam");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/createNewSiteUser", method = RequestMethod.POST)
	public ModelAndView createTrailSiteUser(@RequestParam("siteName") String siteName,
			@RequestParam("siteId") Integer siteId, @RequestParam("email") String email,
			@RequestParam("fullName") String fullName, @RequestParam("mobile") String mobile,
			@RequestParam("qualification") String qualification, @RequestParam("regNumber") String regNumber,
			@RequestParam("role") String role, HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				model.addAttribute("siteNameL", siteName);
				try {
					mobile = mobile.replace(" ", "");
					email = email.replace(" ", "");
					User user = new User();
					user.setFullName(fullName);
					user.setMobileNo(mobile);
					user.setEmailId(email);
					user.setRoleName(role);
					String fourDigitToken = OTPUtil.generateFourDigitToken();
					user.setPassword(PasswordProtector.encrypt(fourDigitToken));
					studyService.createTrailSiteUser(user, siteId, qualification, regNumber);
					final SMS sms = new SMS();
					sms.setPhoneNumber(user.getMobileNo());
					sms.setTemplate("ACCOUNT_ACTIVATION");
					final Map<String, String> valueMap = new HashMap<String, String>();
					valueMap.put("LOGIN", user.getEmailId());
					valueMap.put("PASSWORD", fourDigitToken);
					valueMap.put("ROLE", role);
					valueMap.put("NAME", String.valueOf(user.getFullName()));
					valueMap.put("LINK", "");
//					valueMap.put("LINK", "https://main.dcxqk7xw2by6e.amplifyapp.com");
					valueMap.put("TITLE", "ELU42 Study");
					valueMap.put("PHARMA", "Vedic");
					sms.setValueMap(valueMap);
					// smsService.sendSMS(sms);

					final Mail mail = new Mail();
					mail.setTemplateName("Your Account is now Active");
					mail.setSubject("Cliniv - ELU42 Study - Login Credentials");
					mail.setMailTo(user.getEmailId());
					mail.setMailBcc("info@cliniv.in");
					mail.setValueMap(valueMap);
					emailService.sendMailWithFile(mail);

				} catch (Exception e) {
					e.printStackTrace();
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ADD NEW TRIAL SITE USER");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("New Trial Site User");
				masterDataService.createLogReport(logModel);
			}
			mnv.addObject("siteId", siteId);
			mnv.addObject("siteNameL", siteName);
			mnv.setViewName("redirect:/web/admin/trialSiteUsers");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;

	}

	@RequestMapping(value = "/openword", method = RequestMethod.POST)
	public ModelAndView uploadDocFile(Model model, @RequestParam("docExcel") MultipartFile file,
			HttpServletRequest request) throws URISyntaxException {

		ModelAndView mnv = new ModelAndView();
		String filePath = request.getServletContext().getRealPath("/");
		File f1 = new File(filePath + "/" + file.getOriginalFilename());
		try {
			file.transferTo(f1);
			FileInputStream fileStream = new FileInputStream(f1);
			// Create file object
			Desktop.getDesktop().open(f1);
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return mnv;
	}

	@RequestMapping(value = "/studyReports", method = RequestMethod.GET)
	public ModelAndView getStudyReportsByStudy(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		StudyReportModel reportModel = new StudyReportModel();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {

				try {
					reportModel = studyService.getStudyReportsData();
					model.addAttribute("reportModel", reportModel);
					mnv.addObject("reportModel", reportModel);
				} catch (Exception e) {
					model.addAttribute("reportModel", e.getMessage());
				}

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Study Reports of All Enrolled");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/studyReports");
		} else {
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/adverseEventsAll", method = RequestMethod.GET)
	public ModelAndView getAdverseByStudy(HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("advList", sectionService.findByAllAdv(9));
				} catch (Exception e) {
					model.addAttribute("advList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ADVERSE EVENTS LIST");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Adverse Events List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/advEventsList");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/adverseEvents", method = RequestMethod.GET)
	public ModelAndView getAdverseByCategory(HttpServletRequest request, Model model,
			@RequestParam("categoryId") Integer categoryId, @RequestParam("patientId") String patientId) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				model.addAttribute("patientId", patientId);
				try {
					model.addAttribute("advList", sectionService.findByAllByCategoryId(categoryId, patientId));
				} catch (Exception e) {
					model.addAttribute("advList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ADVERSE EVENTS BY PATIENT");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Adverse Events List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/advEvents");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/queries", method = RequestMethod.GET)
	public ModelAndView getAllQueries(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", queryService.findAll());
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("ALL QUERIES");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("All Queries");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/admin/queries");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/subjectQueries", method = RequestMethod.GET)
	public ModelAndView getSubjectQueries(HttpServletRequest request, Model model, @RequestParam String patientId,
			@RequestParam Integer questionId) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", queryService.findByPaientQuestionId(patientId, questionId));
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("SUBJECT QUERIES");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Subject Queries");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/admin/queries");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/queryDetails", method = RequestMethod.GET)
	public ModelAndView getAllQueryDetails(HttpServletRequest request, Model model, @RequestParam Integer queryId) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", queryService.findDetailsByQueryId(queryId));
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("ALL QUERIES DETAILS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("All Queries DEtails");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/admin/queryDetails");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/createQuery", method = RequestMethod.POST)
	public ModelAndView createQuery(@RequestParam("patientId") String patientId,
			@RequestParam("sectionId") Integer sectionId, @RequestParam("categoryId") Integer categoryId,
			@RequestParam("questionId") Integer questionId, @RequestParam("assignedRole") String assignedRole,
			@RequestParam("comments") String comments, HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					QueryModel queryDataModel = new QueryModel();
					queryDataModel.setAssignedRole(assignedRole);
					queryDataModel.setComments(comments);
					queryDataModel.setPatientId(patientId);
					queryDataModel.setQuestionId(questionId);
					queryDataModel.setRaisedUserId(userEnt.getUserId());
					queryDataModel.setSectionId(sectionId);
					queryDataModel.setCategoryId(categoryId);
//					model.addAttribute("query", queryDataModel);
					queryService.createQuery(queryDataModel, userEnt.getRole());

					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("CREATE QUERY");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Create query ");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mnv.addObject("patientId", patientId);
			mnv.addObject("sectionId", sectionId);
			mnv.addObject("categoryId", categoryId);
			mnv.setViewName("redirect:/web/admin/subjectFields");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/updateQuery", method = RequestMethod.POST)
	public ModelAndView updateQueryStatus(@RequestParam("queryDetailId") Integer queryDetailId,
			@RequestParam("queryId") Integer queryId, @RequestParam("comments") String comments,
			@RequestParam("status") String status, HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					QueryDetailsModel queryDataModel = new QueryDetailsModel();
					queryDataModel.setComments(comments);
					queryDataModel.setDetailId(queryDetailId);
					queryDataModel.setQueryId(queryId);
					queryService.updateQueryStatus(queryDataModel, userEnt.getRole(), status, userEnt.getUserId());
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("UPDATED QUERY STATUS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Create query ");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mnv.addObject("queryId", queryId);
			mnv.setViewName("redirect:/web/admin/queryDetails");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/logReports", method = RequestMethod.GET)
	public ModelAndView getLogReportsById(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PRE DOWNLOAD LOG REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Complete Log Reports");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/logReports");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = { "/logReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadLogReportData(final Model model, @RequestParam String startDate,
			@RequestParam String endDate, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();

			Map<String, List<LogReportModel>> reportDataMap = (Map<String, List<LogReportModel>>) masterDataService
					.getAllLogReportsDownload(startDate, endDate);

			if (reportDataMap != null) {
				view = new ModelAndView("LogReports", "LogReports", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD LOG REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Accessed Complete Log Reports");
					masterDataService.createLogReport(logModel);
				}
			} else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("/web/admin/logReports");
			}
		}
		return view;
	}

	@RequestMapping(value = "/subjects", method = RequestMethod.GET)
	public ModelAndView getAllSubjects(HttpServletRequest request, Model model, @RequestParam("siteIdS") String siteIdS,
			@RequestParam("siteNameS") String siteNameS) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("subjectsList",
							studyPatientService.findBySite(Integer.parseInt(siteIdS), "ALL"));
					model.addAttribute("siteName", siteNameS);
					model.addAttribute("siteId", siteIdS);
				} catch (Exception e) {
					model.addAttribute("subjectsList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SUBJECTS LIST");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Subjects List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/subjects");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/updateSubjectStatus", method = RequestMethod.POST)
	public ModelAndView updateSubjectStatus(HttpServletRequest request, Model model,
			@RequestParam("patientIdS") String patientIdS, @RequestParam("statusValue") String statusValue,
			@RequestParam("siteIdS") String siteIdS, @RequestParam("siteNameS") String siteNameS) {
		ModelAndView mnv = new ModelAndView();
		String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
		UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
		mnv.addObject("FullName", userEnt.getFullName());
		if (userEnt != null) {
			studyPatientService.updatePatientStatus(patientIdS, statusValue);
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("UPDATE SUBJECT STATUS");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userEnt.getUserId());
			logModel.setTrailParticipant(patientIdS);
			logModel.setDescription("Update Subject Status as " + statusValue);
			masterDataService.createLogReport(logModel);
		}
		model.addAttribute("siteNameS", siteNameS);
		model.addAttribute("siteIdS", siteIdS);
		mnv.setViewName("redirect:/web/admin/subjects");

		return mnv;
	}

	@RequestMapping(value = "/demographic", method = RequestMethod.GET)
	public ModelAndView getDemographicData(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("DEMOGRAPHIC INFORMATION");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Demogrphic Data");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/demographic");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}

		return mnv;
	}

	@RequestMapping(value = "/subjectVisits", method = RequestMethod.GET)
	public ModelAndView getSubjectVisits(HttpServletRequest request, Model model, @RequestParam String patientId) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", studyPatientService.findByPatientVisit(patientId));
					model.addAttribute("patientId", patientId);
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("SUBJECT CRF VISITS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Subject Visit List");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/admin/subjectVisits");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/subjectCrf", method = RequestMethod.GET)
	public ModelAndView getSubjectCrf(HttpServletRequest request, Model model, @RequestParam String patientId,
			@RequestParam Integer visitId) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", studyPatientService.findWebPatientVisit(patientId, visitId));
					model.addAttribute("patientId", patientId);
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("SUBJECT CRF");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Subject Case Report Form");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/admin/subjectCRF");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/subjectFields", method = RequestMethod.GET)
	public ModelAndView getFormFieldsBySubject(HttpServletRequest request, Model model, @RequestParam String patientId,
			@RequestParam Integer sectionId, @RequestParam Integer categoryId) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			System.out.println(userSecuritId);
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				VisitSectionModel modelData = studyPatientService.findWebVisitsByPatient(patientId, sectionId,
						categoryId);
				try {
					model.addAttribute("questionsData", modelData);
					model.addAttribute("patientId", patientId);
					model.addAttribute("sectionId", sectionId);
					model.addAttribute("categoryId", categoryId);
				} catch (Exception e) {
					model.addAttribute("questionsData", e.getMessage());
				}

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SUBJECT FORM FIELDS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("List of Fields for " + modelData.getTitle());
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/subjectQuestions");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/subjectDocs", method = RequestMethod.GET)
	public ModelAndView getSourceDocsBySubject(HttpServletRequest request, Model model,
			@RequestParam String patientIdD) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			System.out.println(userSecuritId);
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				List<SourceDocumentModel> modelData = studyPatientService.findSourceDocumentByPatient(patientIdD);
				try {
					model.addAttribute("dataList", modelData);
					model.addAttribute("patientId", patientIdD);
				} catch (Exception e) {
					model.addAttribute("questionsData", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SUBJECT Source Documents");
				logModel.setTrailParticipant(patientIdD);
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Subject Source Documents");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/sourceDocuments");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/dataReports", method = RequestMethod.GET)
	public ModelAndView getDataReportsById(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				model.addAttribute("siteList", studyService.getAllSites());
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("DATA REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Data Reports Category");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/dataReports");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = { "/demoGraphicReport.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadDemographicReportData(final Model model, @RequestParam String siteNameD,
			@RequestParam String siteIdD, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, List<DemographicReportModel>> reportDataMap;
			if (siteNameD.equals("ALL")) {
				siteIdD = "0";
				reportDataMap = (Map<String, List<DemographicReportModel>>) masterDataService
						.getDemographicDataDownload(Integer.parseInt(siteIdD));
			} else {
				reportDataMap = (Map<String, List<DemographicReportModel>>) masterDataService
						.getDemographicDataDownload(Integer.parseInt(siteIdD));
			}
			if (reportDataMap != null) {
				view = new ModelAndView("DemographicReport", "DemographicReport", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD DEMOGRPHIC REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded Demographci Data");
					masterDataService.createLogReport(logModel);
				}
			} else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("/web/admin/dataReports");
			}
		}
		return view;
	}

	@RequestMapping(value = { "/treatmentReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadTreatmentReportData(final Model model, @RequestParam String siteNameT,
			@RequestParam String siteIdT, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, List<TreatmentReportModel>> reportDataMap;
			if (siteNameT.equals("ALL")) {
				siteIdT = "0";
				reportDataMap = (Map<String, List<TreatmentReportModel>>) masterDataService
						.getTreatmentDataDownload(Integer.parseInt(siteIdT));
			} else {
				reportDataMap = (Map<String, List<TreatmentReportModel>>) masterDataService
						.getTreatmentDataDownload(Integer.parseInt(siteIdT));
			}
			if (reportDataMap != null) {
				view = new ModelAndView("TreatmentReport", "TreatmentReport", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD TREATMENT REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded Treatment Data");
					masterDataService.createLogReport(logModel);
				}
			} else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("/web/admin/dataReports");
			}
		}
		return view;
	}

	@RequestMapping(value = { "/investigationsReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadInvestigationsReportData(final Model model, @RequestParam String siteNameI,
			@RequestParam String siteIdI, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, List<InvestigationsReportModel>> reportDataMap;
			if (siteNameI.equals("ALL")) {
				siteIdI = "0";
				reportDataMap = (Map<String, List<InvestigationsReportModel>>) masterDataService
						.getInvestigationsDataDownload(Integer.parseInt(siteIdI));
			} else {
				reportDataMap = (Map<String, List<InvestigationsReportModel>>) masterDataService
						.getInvestigationsDataDownload(Integer.parseInt(siteIdI));
			}
			if (reportDataMap != null) {
				view = new ModelAndView("InvestigationsReport", "InvestigationsReport", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD TREATMENT REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded Treatment Data");
					masterDataService.createLogReport(logModel);
				}
			} else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("/web/admin/dataReports");
			}
		}
		return view;
	}
	@RequestMapping(value = "/zoneReports", method = RequestMethod.GET)
	public ModelAndView getZoneReportsById(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				ZoneReportModel reportModel = studyPatientService.findAllZoneReport();
				model.addAttribute("reportData", reportModel);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ZONE REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Zone Reports");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/zoneReport");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/studyStatusReports", method = RequestMethod.GET)
	public ModelAndView getStudyStatusReportsById(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				StudyReportModel reportModel = studyService.getStudyReportsData();
				mnv.addObject("reportData", reportModel);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY STATUS REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Study Status Report");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/studyStatusReport");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/siteReport", method = RequestMethod.GET)
	public ModelAndView getSiteReportsById(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				model.addAttribute("siteList", studyService.getAllSites());
				model.addAttribute("reportData", studyPatientService.findAllSiteReport());
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SITE REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Data Site Reports");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/siteReport");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/siteReportFilter", method = RequestMethod.GET)
	public @ResponseBody SiteReportModel getSiteReportFilter(@RequestParam Integer siteId, Model model) {
		SiteReportModel reportData = new SiteReportModel();
		if (siteId == 0) {
			reportData = studyPatientService.findAllSiteReport();
		} else {
			reportData = studyPatientService.findAllSiteReportBySite(siteId);

		}
		return reportData;
	}

	@RequestMapping(value = "/dataAnalysis", method = RequestMethod.GET)
	public ModelAndView getOutcomeReportsById(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				model.addAttribute("outcomeCount", studyPatientService.findOutcomeReport("Yes", "No", "No", "No"));
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("OUTCOME REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Outcome Reports");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/admin/outcomeReport");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/dataAnalysisFilter", method = RequestMethod.GET)
	public @ResponseBody Integer getOutcomeReportsFilter(@RequestParam String hsCRP, @RequestParam String urineAlb,
			@RequestParam String hba1c, @RequestParam String bmi, Model model) {
		Integer outcomeCount = 0;
		outcomeCount = studyPatientService.findOutcomeReport(hsCRP, urineAlb, hba1c, bmi);
		return outcomeCount;
	}

	@SuppressWarnings("resource")
	@RequestMapping(value = "/uploadDoctors", method = RequestMethod.POST)
	public ModelAndView uploadFile(Model model, @RequestParam("docExcel") MultipartFile file,
			HttpServletRequest request) throws IOException {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());

			String path = file.getOriginalFilename();

			String filePath = request.getServletContext().getRealPath("/");
			File f1 = new File(filePath + "/" + file.getOriginalFilename());
			file.transferTo(f1);

			FileInputStream fileStream = new FileInputStream(f1);
			Workbook workbook = null;

			if (path.endsWith("xlsx")) {
				XSSFWorkbook workbook1 = new XSSFWorkbook(fileStream);
				DataFormatter formatter = new DataFormatter(Locale.US); // creating formatter using the default locale

				// Get first/desired sheet from the workbook
				Sheet sheet = workbook1.getSheetAt(0);
				Row row;
				for (int i = 1; i <= sheet.getLastRowNum(); i++) {
					row = (Row) sheet.getRow(i);
					String siteCode;
					if (row.getCell(0) == null) {
						siteCode = "null";
					} else
						siteCode = row.getCell(0).toString();
					String siteName;
					if (row.getCell(1) == null) {
						siteName = "null";
					} else
						siteName = row.getCell(1).toString();
					String address;
					if (row.getCell(2) == null) {
						address = "null";
					} else
						address = row.getCell(2).toString();
					String location;
					if (row.getCell(3) == null) {
						location = "null";
					} else
						location = row.getCell(3).toString();
					String state;
					if (row.getCell(4) == null) {
						state = "null";
					} else
						state = row.getCell(4).toString();
					String zone;
					if (row.getCell(5) == null) {
						zone = "null";
					} else
						zone = row.getCell(5).toString();

					String fullName;
					if (row.getCell(6) == null) {
						fullName = "null";
					} else
						fullName = row.getCell(6).toString();
					String mobileNumber;
					if (row.getCell(7) == null) {
						mobileNumber = "null";
					} else
						mobileNumber = formatter.formatCellValue(row.getCell(7));
					String email;
					if (row.getCell(8) == null) {
						email = null;
					} else
						email = row.getCell(8).toString();

					String role;
					if (row.getCell(9) == null) {
						role = null;
					} else
						role = row.getCell(9).toString();

					String qualification;
					if (row.getCell(10) == null) {
						qualification = null;
					} else
						qualification = row.getCell(10).toString();

					String regNumber;
					if (row.getCell(11) == null) {
						regNumber = null;
					} else
						regNumber = formatter.formatCellValue(row.getCell(11));

					mobileNumber = mobileNumber.replace(" ", "");
					siteCode = siteCode.replace(" ", "");
					email = email.replace(" ", "");
					if (!studyService.isSiteUserAdded(mobileNumber)) {
						TrialSiteModel trailSiteModel = new TrialSiteModel();
						trailSiteModel.setLocation(location);
						trailSiteModel.setSiteName(siteName);
						trailSiteModel.setSiteCode(siteCode);
						trailSiteModel.setState(state);
						trailSiteModel.setZone(zone);
						trailSiteModel.setAddress(address);
						model.addAttribute("trailSite", trailSiteModel);
						studyService.createTrailSite(model);

						LogReportModel logModel = new LogReportModel();
						logModel.setActivity("ADD NEW TRIAL SITE");
						logModel.setCreatedDate(Calendar.getInstance().getTime());
						logModel.setUserId(userEnt.getUserId());
						logModel.setDescription("New Trial Site");
						masterDataService.createLogReport(logModel);

						User user = new User();
						fullName = "Dr. " + fullName;
						user.setFullName(fullName);
						user.setMobileNo(mobileNumber);
						user.setEmailId(email);
						user.setRoleName(role);
						String fourDigitToken = OTPUtil.generateFourDigitToken();
						user.setPassword(PasswordProtector.encrypt(fourDigitToken));
						try {
							studyService.createTrailSiteUserBySiteCode(user, siteCode, qualification, regNumber);

							user.setPassword(PasswordProtector.encrypt(user.getMobileNo().substring(0, 4)));
							final SMS sms = new SMS();
							sms.setPhoneNumber(user.getMobileNo());
							sms.setTemplate("ACCOUNT_ACTIVATION");
							final Map<String, String> valueMap = new HashMap<String, String>();

							valueMap.put("LOGIN", user.getMobileNo());
							valueMap.put("PASSWORD", fourDigitToken);
							valueMap.put("ROLE", role);
							valueMap.put("NAME", String.valueOf(user.getFullName()));
							valueMap.put("LINK", "(http://onelink.to/mihstudy)");
							valueMap.put("TITLE", "Demo Study");
							valueMap.put("PHARMA", "Cliniv Pharma.");

							sms.setValueMap(valueMap);
							smsService.sendSMS(sms);

							final Mail mail = new Mail();
							mail.setTemplateName("Your Account is now Active");
							mail.setSubject("Cliniv Pharma - Demo Study - Login Credentials");
							mail.setMailTo(user.getEmailId());
							mail.setMailBcc("info@cliniv.in");
							mail.setValueMap(valueMap);
							emailService.sendMailWithFile(mail);

							LogReportModel newLogModel = new LogReportModel();
							newLogModel.setActivity("ADD NEW TRIAL SITE USER");
							newLogModel.setCreatedDate(Calendar.getInstance().getTime());
							newLogModel.setUserId(userEnt.getUserId());
							newLogModel.setDescription("New Trial Site User");
							masterDataService.createLogReport(newLogModel);

							System.out.print("\n" + mobileNumber);

						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} catch (ParseException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					} else {
						System.out.print("\n Duplicate Site: " + mobileNumber + " \n");
					}
				}
			} else {
				throw new IllegalArgumentException("The specified file is not Excel file");
			}

			mnv.setViewName("redirect:/web/admin/trialSites");
			model.addAttribute("message", "File: " + file.getOriginalFilename() + " has been uploaded successfully!");
			return mnv;
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
			return mnv;
		}

	}

	@SuppressWarnings("resource")
	@RequestMapping(value = "/uploadDoctorsMasterFile", method = RequestMethod.POST)
	public ModelAndView uploadMasterFile(Model model, @RequestParam("docExcel") MultipartFile file,
			HttpServletRequest request) throws IOException, ParseException {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());

			String path = file.getOriginalFilename();

			String filePath = request.getServletContext().getRealPath("/");
			File f1 = new File(filePath + "/" + file.getOriginalFilename());
			file.transferTo(f1);

			FileInputStream fileStream = new FileInputStream(f1);
			Workbook workbook = null;

			if (path.endsWith("xlsx")) {
				XSSFWorkbook workbook1 = new XSSFWorkbook(fileStream);
				DataFormatter formatter = new DataFormatter(Locale.US); // creating formatter using the default locale

				// Get first/desired sheet from the workbook
				Sheet sheet = workbook1.getSheetAt(0);
				Row row;
				for (int i = 1; i <= sheet.getLastRowNum(); i++) {
					row = (Row) sheet.getRow(i);
					String zone;
					if (row.getCell(0) == null) {
						zone = "null";
					} else
						zone = row.getCell(0).toString();

					String region;
					if (row.getCell(1) == null) {
						region = "null";
					} else
						region = row.getCell(1).toString();

					String drName;
					if (row.getCell(2) == null) {
						drName = "null";
					} else
						drName = row.getCell(2).toString();

					String speciality;
					if (row.getCell(3) == null) {
						speciality = "null";
					} else
						speciality = row.getCell(3).toString();

					String siteCode;
					if (row.getCell(4) == null) {
						siteCode = "null";
					} else
						siteCode = row.getCell(4).toString();
					String siteName;
					if (row.getCell(5) == null) {
						siteName = "null";
					} else
						siteName = row.getCell(5).toString();
					String address;
					if (row.getCell(6) == null) {
						address = "null";
					} else
						address = row.getCell(6).toString();
					String city;
					if (row.getCell(7) == null) {
						city = "null";
					} else
						city = row.getCell(7).toString();
					String hq;
					if (row.getCell(8) == null) {
						hq = "null";
					} else
						hq = row.getCell(8).toString();
					String area;
					if (row.getCell(9) == null) {
						area = "null";
					} else
						area = row.getCell(9).toString();
					String state;
					if (row.getCell(10) == null) {
						state = "null";
					} else
						state = row.getCell(10).toString();
					String invFullName;
					if (row.getCell(11) == null) {
						invFullName = "null";
					} else
						invFullName = row.getCell(11).toString();
					String invQualification;
					if (row.getCell(12) == null) {
						invQualification = "null";
					} else
						invQualification = row.getCell(12).toString();
					String invSpeciality;
					if (row.getCell(13) == null) {
						invSpeciality = "null";
					} else
						invSpeciality = row.getCell(13).toString();
					String invRegNumber;
					if (row.getCell(14) == null) {
						invRegNumber = "null";
					} else
						invRegNumber = formatter.formatCellValue(row.getCell(14));
					String invMobileNumber;
					if (row.getCell(15) == null) {
						invMobileNumber = "null";
					} else
						invMobileNumber = formatter.formatCellValue(row.getCell(15));
					String invEmailId;
					if (row.getCell(16) == null) {
						invEmailId = "null";
					} else
						invEmailId = formatter.formatCellValue(row.getCell(16));

					String invEmailDate;
					if (row.getCell(17) == null) {
						invEmailDate = "null";
					} else
						invEmailDate = formatter.formatCellValue(row.getCell(17));
					String invEmailStatus;
					if (row.getCell(18) == null) {
						invEmailStatus = "null";
					} else
						invEmailStatus = formatter.formatCellValue(row.getCell(18));
					String invMobileStatus;
					if (row.getCell(19) == null) {
						invMobileStatus = "null";
					} else
						invMobileStatus = formatter.formatCellValue(row.getCell(19));

					String clinivRemarks;
					if (row.getCell(20) == null) {
						clinivRemarks = "null";
					} else
						clinivRemarks = formatter.formatCellValue(row.getCell(20));
					String sponsorRemarks;
					if (row.getCell(21) == null) {
						sponsorRemarks = "null";
					} else
						sponsorRemarks = formatter.formatCellValue(row.getCell(21));

					SponsorTrailSiteEntity trailSiteModel = new SponsorTrailSiteEntity();
					trailSiteModel.setSiteCode(siteCode);
					trailSiteModel.setSiteName(siteName);
					trailSiteModel.setAddress(address);
					trailSiteModel.setCity(city);
					trailSiteModel.setHq(hq);
					trailSiteModel.setArea(area);
					trailSiteModel.setRegion(region);
					trailSiteModel.setZone(zone);
					trailSiteModel.setState(state);
					trailSiteModel.setInvName(invFullName);
					trailSiteModel.setInvQualification(invQualification);
					trailSiteModel.setInvSpeciality(invSpeciality);
					trailSiteModel.setInvRegNumber(invRegNumber);
					trailSiteModel.setInvMobile(invMobileNumber);
					trailSiteModel.setInvEmailId(invEmailId);
					trailSiteModel.setDrName(drName);
					trailSiteModel.setSpeciality(speciality);

					DateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH);

					if (invEmailDate.length() > 6) {
						Date date = format.parse(invEmailDate);
						trailSiteModel.setInvEmailDate(date);
					}
					trailSiteModel.setInvEmailStatus(invEmailStatus);
					trailSiteModel.setInvMobileStatus(invMobileStatus);

					trailSiteModel.setClinivRemarks(clinivRemarks);
					trailSiteModel.setSponsorRemarks(sponsorRemarks);

					model.addAttribute("trailSite", trailSiteModel);
					studyService.createMasterTrailSite(model);

				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("MASTER TRIAL SITE");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("New Master Trial Site Data Added");
				masterDataService.createLogReport(logModel);
			}

			else {
				throw new IllegalArgumentException("The specified file is not Excel file");
			}

			mnv.setViewName("redirect:/web/admin/trialSites");
			model.addAttribute("message", "File: " + file.getOriginalFilename() + " has been uploaded successfully!");
			return mnv;
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
			return mnv;
		}

	}

	@SuppressWarnings("resource")
	@RequestMapping(value = "/uploadDoctorsResend", method = RequestMethod.POST)
	public ModelAndView uploadFileResendDoctor(Model model, @RequestParam("docExcel") MultipartFile file,
			HttpServletRequest request) throws IOException {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			String path = file.getOriginalFilename();

			String filePath = request.getServletContext().getRealPath("/");
			File f1 = new File(filePath + "/" + file.getOriginalFilename());
			file.transferTo(f1);

			FileInputStream fileStream = new FileInputStream(f1);
			Workbook workbook = null;

			if (path.endsWith("xlsx")) {
				XSSFWorkbook workbook1 = new XSSFWorkbook(fileStream);
				DataFormatter formatter = new DataFormatter(Locale.US); // creating formatter using the default locale

				// Get first/desired sheet from the workbook
				Sheet sheet = workbook1.getSheetAt(0);
				Row row;
				for (int i = 1; i <= sheet.getLastRowNum(); i++) {
					row = (Row) sheet.getRow(i);
					String siteCode;
					if (row.getCell(0) == null) {
						siteCode = "null";
					} else
						siteCode = row.getCell(0).toString();

					String mobileNumber;
					if (row.getCell(1) == null) {
						mobileNumber = "null";
					} else
						mobileNumber = formatter.formatCellValue(row.getCell(1));
					String email;
					if (row.getCell(2) == null) {
						email = null;
					} else
						email = row.getCell(2).toString();

					String role;
					if (row.getCell(3) == null) {
						role = null;
					} else
						role = row.getCell(3).toString();

					mobileNumber = mobileNumber.replace(" ", "");
					siteCode = siteCode.replace(" ", "");
					email = email.replace(" ", "");
					User user = userService.findByMobileNumberAndRoleId(mobileNumber, 3);
					// user.setMobileNo("8555045372");
					if (user.getUserId() != null) {
						String password = PasswordProtector.decrypt(user.getPassword());
						System.out.print("\n" + mobileNumber + "-" + password);
						final SMS sms = new SMS();
						sms.setPhoneNumber(user.getMobileNo());
						sms.setTemplate("ACCOUNT_ACTIVATION");
						final Map<String, String> valueMap = new HashMap<String, String>();
						valueMap.put("LOGIN", user.getMobileNo());
						valueMap.put("PASSWORD", password);
						valueMap.put("ROLE", role);
						valueMap.put("NAME", String.valueOf(user.getFullName()));
						valueMap.put("LINK", "(http://onelink.to/mihstudy)");
						valueMap.put("TITLE", "REGENACIP Study");
						valueMap.put("PHARMA", "CIPLA.");

						sms.setValueMap(valueMap);
						smsService.sendSMS(sms);

						final Mail mail = new Mail();
						mail.setTemplateName("Your Account is now Active");
						mail.setSubject("CIPLA - REGENACIP Study - Login Credentials");
						mail.setMailTo(user.getEmailId());
						mail.setMailBcc("info@cliniv.in");
						mail.setValueMap(valueMap);
						emailService.sendMailWithFile(mail);
					}
				}
			}

			else {
				throw new IllegalArgumentException("The specified file is not Excel file");
			}

			mnv.setViewName("redirect:/web/admin/trialSites");
			model.addAttribute("message", "File: " + file.getOriginalFilename() + " has been uploaded successfully!");
			return mnv;
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
			return mnv;
		}

	}

	@RequestMapping(value = { "/patientCountReport.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadPatientCountReportData(final Model model, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, List<PatientCountReportModel>> reportDataMap;
			reportDataMap = (Map<String, List<PatientCountReportModel>>) masterDataService
					.getPatientCountDataDownload();

			if (reportDataMap != null) {
				view = new ModelAndView("PatientCountReport", "PatientCountReport", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD PATIENT COUNT REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded Patient Count Report Data");
					masterDataService.createLogReport(logModel);
				}
			} else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("/web/admin/dataReports");
			}
		}
		return view;
	}

	@RequestMapping(value = { "/siteDataReport.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadSitePatientCountReportData(final Model model, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, List<PatientCountReportModel>> reportDataMap;
			reportDataMap = (Map<String, List<PatientCountReportModel>>) masterDataService
					.getPatientCountDataDownload();

			if (reportDataMap != null) {
				view = new ModelAndView("SiteDataReport", "SiteDataReport", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD SITE WISE REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded Patient Count Report Data");
					masterDataService.createLogReport(logModel);
				}
			} else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("/web/admin/dataReports");
			}
		}
		return view;
	}

	@RequestMapping(value = { "/ConsolidatedReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadConsolidatedReportData(final Model model, @RequestParam String patientId,
			@RequestParam Integer visitId, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, ConsolidatedReportModel> reportDataMap = (Map<String, ConsolidatedReportModel>) masterDataService
					.getConsildatedDataDownload(patientId, visitId);

			if (reportDataMap != null) {
				view = new ModelAndView("ConsolidatedReport", "ConsolidatedReport", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD CONSOLIDATED REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded Consolidated Data");
					masterDataService.createLogReport(logModel);
				}
			} else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("/web/admin/dataReports");
			}
		}
		return view;
	}

	@RequestMapping(value = { "/SiteCountReport.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadSiteCountReportData(final Model model, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, List<SiteCountReportModel>> reportDataMap;
			reportDataMap = (Map<String, List<SiteCountReportModel>>) masterDataService.getSiteCountDataDownload();
			if (reportDataMap != null) {
				view = new ModelAndView("SiteCountReport", "SiteCountReport", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD SITE COUNT REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded Patient Count Report Data");
					masterDataService.createLogReport(logModel);
				}
			} else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("/web/admin/dataReports");
			}
		}
		return view;
	}

	@RequestMapping(value = "/sendFollowup", method = RequestMethod.GET)
	public @ResponseBody String sendFollowup() {
		studyPatientService.sendVisitFollowup();
		return "Sent";
	}

}
