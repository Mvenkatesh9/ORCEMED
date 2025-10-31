package com.clinivapps.controller.web;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import com.clinivapps.dao.DisplayPictureDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.entity.UserEntity;
import com.clinivapps.model.StudyModel;
import com.clinivapps.model.StudyReportModel;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.SectionModel;
import com.clinivapps.model.SourceDocumentModel;
import com.clinivapps.model.TrialSiteModel;
import com.clinivapps.model.VisitSectionModel;
import com.clinivapps.model.ZoneReportModel;
import com.clinivapps.service.StudyService;
import com.clinivapps.service.CommonTeamService;
import com.clinivapps.service.MasterDataService;
import com.clinivapps.service.QuestionService;
import com.clinivapps.service.SectionService;
import com.clinivapps.service.StudyPatientsService;
import com.clinivapps.service.UserService;
import com.clinivapps.util.ClinIVException;

@Controller
@RequestMapping("/web/medical")
public class MedicalTeamDashboardController {

	@Autowired
	DisplayPictureDAO dispictureDAO;	
	@Autowired
	UserDAO userDAO;	
	@Autowired
	UserService  userService;	

	@Autowired
	StudyService studyService;	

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

	protected static Logger logger = Logger.getLogger("controller");

	@RequestMapping(value = "/dashboard", method = RequestMethod.GET)
	public ModelAndView geUserValidatorPage(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				StudyReportModel reportModel = studyService.getStudyReportsData();
				mnv.addObject("reportModel",reportModel);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SPONSOR LOGGED IN");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Sponsor Logged into the System");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/dashboard");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", sectionService.findAll());
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("ECRF");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Case Report Form");
					masterDataService.createLogReport(logModel);
				}catch(Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/medical/sections");  	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/formFields", method = RequestMethod.GET)
	public ModelAndView getFormFields(HttpServletRequest request, Model model,@RequestParam Integer sectionId, @RequestParam String sectionName) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			System.out.println(userSecuritId);
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {

				try {
					model.addAttribute("questionsList", questionService.findBySectionId(sectionId));
					model.addAttribute("section", sectionName);
				}catch(Exception e) {
					model.addAttribute("questionList", e.getMessage());
				}

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("FORM FIELDS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("List of Fields for " + sectionName);
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/questions");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	
	@RequestMapping(value = "/getSectionByCRF", method = RequestMethod.GET)
	public @ResponseBody String getSectionByCRF(@RequestParam String crfId,Model model) {
		StringBuilder buffer =new StringBuilder();
		List<SectionModel> sectionsList = new ArrayList<SectionModel>();
		Map<String,String> tmap = new HashMap<String,String>();
		sectionsList = sectionService.findByVisitId(Integer.parseInt(crfId));
		if(null!=sectionsList &sectionsList.size() > 0) {
			for(int j=0;j<sectionsList.size();j++) {
				tmap.put(sectionsList.get(j).getSectionId().toString(), sectionsList.get(j).getTitle());
			}

		}
		model.addAttribute("sectionsList",sectionsList);
		for(String key : tmap.keySet()){
			buffer.append("<option value="+key +">" +tmap.get(key) +"</option>");
		}
		return buffer.toString();
	}
	@RequestMapping(value = "/medicalTeam", method = RequestMethod.GET)
	public ModelAndView getAllMeidcalTeam(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("managerList", commonTeamService.findAllMedicalTeam());
					model.addAttribute("type", "Medical Team");
				}catch(Exception e) {
					model.addAttribute("managerList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("MEDICAL TEAM");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Medical Team List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/commonTeam");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("managerList", commonTeamService.findAllMarketingTeam());
					model.addAttribute("type", "Marketing Team");
				}catch(Exception e) {
					model.addAttribute("managerList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("MARKETING TEAM");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Medical Team List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/commonTeam");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}

		return mnv;
	}
	@RequestMapping(value = "/updatePassword", method = RequestMethod.POST)
	public ModelAndView updatePassword(Model model, @RequestParam("email") String email, @RequestParam("newPassword") String newPassword,
			@RequestParam("confirmPassword") String confirmPassword) throws ClinIVException {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		//companyManagerService.updateManagerStatus(managerId,status);
		userService.updatePassword(email, newPassword);
		mnv.setViewName("redirect:/web/medical/dashboard");  
		return mnv;
	}
	@RequestMapping(value = "/updateUserStatus", method = RequestMethod.POST)
	public ModelAndView updateStatus(Model model, @RequestParam("userId") Integer userId,@RequestParam("viewName") String viewName,
			@RequestParam("statusValue") String statusValue){
		ModelAndView mnv = new ModelAndView();
		userService.updateUserStatus(userId, statusValue);
		model.addAttribute("directorstatus");
		if (viewName.equals("Medical Team")) 
			mnv.setViewName("redirect:/web/medical/medicalTeam");

		else
			mnv.setViewName("redirect:/web/medical/marketingTeam");

		return mnv;
	}
	@RequestMapping(value = "/changePassword", method = RequestMethod.GET)
	public ModelAndView forgotPasswordByCompanyId(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {

				try {
					model.addAttribute("email", userEnt.getEmailId());
				}catch(Exception e) {
					model.addAttribute("email", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("CHANGE PASSWORD");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Change Password");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/changePassword");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {

				try {
					List<StudyModel> studyList = studyService.findAll();
					model.addAttribute("studyData", studyList.get(0));
					//model.addAttribute("therapeuticList", therapeuticService.findAll());

				}catch(Exception e) {
					model.addAttribute("studyList", e.getMessage());
				}

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STYDY INFORMATION");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Complete Study Information");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/studyInfo");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("USER MANUALS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("All Stakeholder User Manuals");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/userManuals");  	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("docsList", studyService.getStudyDocumentData("ALL"));
				}catch(Exception e) {
					model.addAttribute("docsList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY DOCUMENTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("All the Study Documents List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/studyDocuments");  	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {

				try {
					model.addAttribute("trailSiteList", studyService.getAllSites());
				}catch(Exception e) {
					model.addAttribute("trailSiteList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("TRIAL SITES");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("List of Trial Sites");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/trialsites");  	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/createTrialSite", method = RequestMethod.POST)
	public ModelAndView createTrailSite(@RequestParam("siteName") String siteName,
			@RequestParam("location") String location,@RequestParam("cName") String contactName,@RequestParam("cNumber") String contactNumber,
			@RequestParam("siteCode") String siteCode,@RequestParam("state") String state, @RequestParam("zone") String zone, HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				try {
					TrialSiteModel trailSiteModel = new TrialSiteModel();
					trailSiteModel.setLocation(location);
					trailSiteModel.setSiteName(siteName);
					trailSiteModel.setContactNumber(contactNumber);
					trailSiteModel.setContactName(contactName);
					trailSiteModel.setSiteCode(siteCode);
					trailSiteModel.setState(state);
					trailSiteModel.setZone(zone);
					model.addAttribute("trailSite",trailSiteModel);
					studyService.createTrailSite(model);

				}
				catch(Exception e) {
					e.printStackTrace();
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ADD NEW TRIAL SITE");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("New Trial Site");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("redirect:/web/medical/trialSites"); 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}

		return mnv;

	}
	@RequestMapping(value = "/trialSiteUsers", method = RequestMethod.GET)
	public ModelAndView getTrailSitesUsersById(HttpServletRequest request,@RequestParam Integer siteId, @RequestParam String siteNameL, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("siteId",siteId);
					model.addAttribute("siteNameL", siteNameL);
					model.addAttribute("userList", studyService.getSiteUsersBySite(siteId, siteNameL));
				}catch(Exception e) {
					model.addAttribute("userList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("TRIAL SITE USERS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("List of Trial Site Users");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/siteTeam");  	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {

				try {
					reportModel = studyService.getStudyReportsData();
					model.addAttribute("reportModel",reportModel);
					mnv.addObject("reportModel", reportModel);
				}
				catch(Exception e) {
					model.addAttribute("reportModel", e.getMessage());
				}

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Study Reports of All Enrolled");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/studyReports");  	 
		}
		else {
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("advList", sectionService.findByAllAdv(3));
				}catch(Exception e) {
					model.addAttribute("advList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ADVERSE EVENTS LIST");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Adverse Events List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/advEventsList");  	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/adverseEvents", method = RequestMethod.GET)
	public ModelAndView getAdverseByCategory(HttpServletRequest request, Model model, @RequestParam("categoryId") Integer categoryId, @RequestParam("patientId") String patientId) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				model.addAttribute("patientId", patientId);
				try {
					model.addAttribute("advList", sectionService.findByAllByCategoryId(categoryId, patientId));
				}catch(Exception e) {
					model.addAttribute("advList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ADVERSE EVENTS BY PATIENT");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Adverse Events List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/advEvents");  	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PRE DOWNLOAD LOG REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Complete Log Reports");
				masterDataService.createLogReport(logModel);	
			}
			mnv.setViewName("/web/medical/logReports");
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}

	@RequestMapping(value = { "/logReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadLogReportData(final Model model, @RequestParam String startDate, @RequestParam String endDate,HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();

			Map<String, List<LogReportModel>> reportDataMap = (Map<String, List<LogReportModel>>)masterDataService.getAllLogReportsDownload(startDate, endDate);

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
			}
			else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("/web/medical/logReports");
			}
		}
		return view;
	}
	@RequestMapping(value = "/subjects", method = RequestMethod.GET)
	public ModelAndView getAllSubjects(HttpServletRequest request, Model model, @RequestParam("siteIdS") String siteIdS, @RequestParam("siteNameS") String siteNameS) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("subjectsList", studyPatientService.findBySite(Integer.parseInt(siteIdS), "ALL"));
					model.addAttribute("siteName", siteNameS);
					model.addAttribute("siteId", siteIdS);
				}catch(Exception e) {
					model.addAttribute("subjectsList", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SUBJECTS LIST");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Subjects List");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/subjects");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/updateSubjectStatus", method = RequestMethod.POST)
	public ModelAndView updateSubjectStatus(HttpServletRequest request, Model model, @RequestParam("patientIdS") String patientIdS,
			@RequestParam("statusValue") String statusValue, @RequestParam("siteIdS") String siteIdS, @RequestParam("siteNameS") String siteNameS){
		ModelAndView mnv = new ModelAndView();
		String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
		UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
		mnv.addObject("FullName",userEnt.getFullName());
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
		mnv.setViewName("redirect:/web/medical/subjects");

		return mnv;
	}
	@RequestMapping(value = "/demographic", method = RequestMethod.GET)
	public ModelAndView getDemographicData(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {			
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("DEMOGRAPHIC INFORMATION");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Demogrphic Data");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/demographic");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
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
			mnv.addObject("FullName",userEnt.getFullName());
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
				}catch(Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/medical/subjectVisits");  	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/subjectCrf", method = RequestMethod.GET)
	public ModelAndView getSubjectCrf(HttpServletRequest request, Model model, @RequestParam String patientId,  @RequestParam Integer visitId) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", studyPatientService.findWebPatientVisit(patientId, visitId));
					model.addAttribute("patientId", patientId);
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("SUBJECT E-CRF");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Subject Case Report Form");
					masterDataService.createLogReport(logModel);
				}catch(Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/medical/subjectCRF");  	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/subjectFields", method = RequestMethod.GET)
	public ModelAndView getFormFieldsBySubject(HttpServletRequest request, Model model,
			@RequestParam String patientId,@RequestParam Integer sectionId, @RequestParam Integer categoryId) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			System.out.println(userSecuritId);
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				VisitSectionModel modelData = studyPatientService.findWebVisitsByPatient(patientId,sectionId,categoryId);
				try {
					model.addAttribute("questionsData", modelData);
					model.addAttribute("patientId", patientId);
					model.addAttribute("sectionId", sectionId);
					model.addAttribute("categoryId", categoryId);
				}catch(Exception e) {
					model.addAttribute("questionsData", e.getMessage());
				}

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SUBJECT FORM FIELDS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("List of Fields for " + modelData.getTitle());
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/medical/subjectQuestions");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/subjectDocs", method = RequestMethod.GET)
	public ModelAndView getSourceDocsBySubject(HttpServletRequest request, Model model, @RequestParam String patientIdD) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			System.out.println(userSecuritId);
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				List<SourceDocumentModel> modelData = studyPatientService.findSourceDocumentByPatient(patientIdD);
				try {
					model.addAttribute("dataList", modelData);
					model.addAttribute("patientId", patientIdD);
				}catch(Exception e) {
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
			mnv.setViewName("/web/medical/sourceDocuments");    	 
		}
		else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	
	@RequestMapping(value = "/zoneReports", method = RequestMethod.GET)
	public ModelAndView getZoneReportsById(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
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
			mnv.setViewName("/web/medical/zoneReport");
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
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
			mnv.addObject("FullName",userEnt.getFullName());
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
			mnv.setViewName("/web/medical/siteReport");
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
}

