package com.clinivapps.controller.web;

import java.io.IOException;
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
import com.clinivapps.model.StudyVisitModel;
import com.clinivapps.model.TreatmentReportModel;
import com.clinivapps.model.ConsolidatedReportModel;
import com.clinivapps.model.DemographicReportModel;
import com.clinivapps.model.InvestigationsReportModel;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.PatientStudyVisitModel;
import com.clinivapps.model.QueryDetailsModel;
import com.clinivapps.model.QueryDownloadModel;
import com.clinivapps.model.QueryModel;
import com.clinivapps.model.QuestionnaireStatusModel;
import com.clinivapps.model.SectionModel;
import com.clinivapps.model.SiteReportModel;
import com.clinivapps.model.SourceDocumentModel;
import com.clinivapps.model.StudyMobilePatientModel;
import com.clinivapps.model.TrialSiteModel;
import com.clinivapps.model.VisitSectionModel;
import com.clinivapps.model.ZoneReportModel;
import com.clinivapps.service.StudyService;
import com.clinivapps.service.CommonTeamService;
import com.clinivapps.service.MasterDataService;
import com.clinivapps.service.PdfDownloadDynamicService;
import com.clinivapps.service.QueryService;
import com.clinivapps.service.QuestionService;
import com.clinivapps.service.SectionService;
import com.clinivapps.service.StudyPatientsService;
import com.clinivapps.service.UserService;
import com.clinivapps.util.ClinIVException;

@Controller
@RequestMapping("/web/cra")
public class CRADashboardController {

	@Autowired
	DisplayPictureDAO dispictureDAO;
	@Autowired
	UserDAO userDAO;
	@Autowired
	UserService userService;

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

	@Autowired
	QueryService queryService;
	
	@Autowired
	PdfDownloadDynamicService pdfService;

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
				logModel.setActivity("CRA LOGGED IN");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("CRA Logged into the System");
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/cra/dashboard");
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
					logModel.setActivity("CRF");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Case Report Form");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/cra/sections");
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
			mnv.setViewName("/web/cra/sectionsByVisit");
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
			mnv.setViewName("/web/cra/questions");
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
			mnv.setViewName("/web/cra/commonTeam");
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
					model.addAttribute("managerList", commonTeamService.findAllMedicalTeam());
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
			mnv.setViewName("/web/cra/commonTeam");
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
			mnv.setViewName("/web/cra/commonTeam");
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
		mnv.setViewName("redirect:/web/cra/dashboard");
		return mnv;
	}

	@RequestMapping(value = "/updateUserStatus", method = RequestMethod.POST)
	public ModelAndView updateStatus(Model model, @RequestParam("userId") Integer userId,
			@RequestParam("viewName") String viewName, @RequestParam("statusValue") String statusValue) {
		ModelAndView mnv = new ModelAndView();
		userService.updateUserStatus(userId, statusValue);
		model.addAttribute("directorstatus");
		if (viewName.equals("Medical Team"))
			mnv.setViewName("redirect:/web/cra/medicalTeam");

		else
			mnv.setViewName("redirect:/web/cra/marketingTeam");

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
			mnv.setViewName("/web/cra/changePassword");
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
			mnv.setViewName("/web/cra/studyInfo");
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
			mnv.setViewName("/web/cra/userManuals");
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
			mnv.setViewName("/web/cra/studyDocuments");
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
			mnv.setViewName("/web/cra/trialsites");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/createTrialSite", method = RequestMethod.POST)
	public ModelAndView createTrailSite(@RequestParam("siteName") String siteName,
			@RequestParam("location") String location, @RequestParam("cName") String contactName,
			@RequestParam("cNumber") String contactNumber, @RequestParam("siteCode") String siteCode,
			@RequestParam("state") String state, @RequestParam("zone") String zone, HttpServletRequest request,
			Model model) {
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
					trailSiteModel.setContactNumber(contactNumber);
					trailSiteModel.setContactName(contactName);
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
			mnv.setViewName("redirect:/web/cra/trialSites");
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
			mnv.setViewName("/web/cra/siteTeam");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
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
			mnv.setViewName("/web/cra/studyReports");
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
					model.addAttribute("advList", sectionService.findByAllAdv(22));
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
			mnv.setViewName("/web/cra/advEventsList");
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
			mnv.setViewName("/web/cra/advEvents");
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
			mnv.setViewName("/web/cra/queries");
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
			mnv.setViewName("/web/cra/queries");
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
			mnv.setViewName("/web/cra/queryDetails");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/createQuery", method = RequestMethod.POST)
	public ModelAndView createQuery(@RequestParam("patientId") String patientId,
			@RequestParam("sectionId") Integer sectionId, @RequestParam("visitId") Integer visitId,
			@RequestParam("categoryId") Integer categoryId, @RequestParam("questionId") Integer questionId,
			@RequestParam("assignedRole") String assignedRole, @RequestParam("comments") String comments,
			HttpServletRequest request, Model model) {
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
					queryDataModel.setVisitId(visitId);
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
			mnv.addObject("visitId", visitId);
			mnv.setViewName("redirect:/web/cra/subjectFields");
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
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mnv.addObject("queryId", queryId);
			mnv.setViewName("redirect:/web/cra/queryDetails");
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
			mnv.setViewName("/web/cra/logReports");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}
	@RequestMapping(value = "/logReportsView", method = RequestMethod.POST)
	public ModelAndView getLogsByDate(HttpServletRequest request, Model model, @RequestParam String startDate,
			@RequestParam String endDate) {
		logger.debug("Received request to show subjectsByDate page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
//			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			try {
				mnv.addObject("startDate", startDate);
				mnv.addObject("endDate", endDate);
				model.addAttribute("dataList", masterDataService.getAllLogReportsByDate(startDate, endDate));

			} catch (Exception e) {
				model.addAttribute("docsList", e.getMessage());
			}
			mnv.setViewName("/web/cra/logReports");

		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}
	@RequestMapping(value = { "/logReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadLogReportData(final Model model, @RequestParam String startDateD,
			@RequestParam String endDateD, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();

			Map<String, List<LogReportModel>> reportDataMap = (Map<String, List<LogReportModel>>) masterDataService
					.getAllLogReportsDownload(startDateD, endDateD);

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
				view.setViewName("/web/cra/logReports");
			}
		}
		return view;
	}

	@RequestMapping(value = "/subjects", method = RequestMethod.GET)
	public ModelAndView getAllSubjectsBySite(HttpServletRequest request, Model model,
			@RequestParam("siteIdS") String siteIdS, @RequestParam("siteNameS") String siteNameS) {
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
			mnv.setViewName("/web/cra/subjectsFilter");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/subjectsAll", method = RequestMethod.GET)
	public ModelAndView getAllSubjects(HttpServletRequest request, Model model) {
		logger.info("Request received to show druglist");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("subjectsList", studyPatientService.findAllSubjects());
					model.addAttribute("siteList", studyService.getAllSites());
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
			mnv.setViewName("/web/cra/subjects");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/subjectsAllSiteFilter", method = RequestMethod.GET)
	public @ResponseBody List<StudyMobilePatientModel> getSiteReportFilterSubjects(@RequestParam Integer siteId,
			@RequestParam String siteName, Model model) {
		List<StudyMobilePatientModel> reportData = new ArrayList<StudyMobilePatientModel>();
		if (siteId == 0) {
			reportData = studyPatientService.findByAll();
		} else {
			reportData = studyPatientService.findBySite(siteId, "ALL");
		}
		return reportData;
	}

	@RequestMapping(value = "/subjectsByDate", method = RequestMethod.POST)
	public ModelAndView getsubjectsByDate(HttpServletRequest request, Model model, @RequestParam String startDate,
			@RequestParam String endDate) {
		logger.debug("Received request to show subjectsByDate page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					mnv.addObject("startDate", startDate);
					mnv.addObject("endDate", endDate);
					model.addAttribute("subjectsList", studyPatientService.findAllSubjectsByDate(startDate, endDate));

				} catch (Exception e) {
					model.addAttribute("docsList", e.getMessage());
				}
			}
			mnv.setViewName("/web/cra/subjectsByDate");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/subjectsByDateF", method = RequestMethod.GET)
	public ModelAndView getsubjectsByDateGET(HttpServletRequest request, Model model, @RequestParam String startDate,
			@RequestParam String endDate) {
		logger.debug("Received request to show subjectsByDate page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					mnv.addObject("startDate", startDate);
					mnv.addObject("endDate", endDate);
					model.addAttribute("subjectsList", studyPatientService.findAllSubjectsByDate(startDate, endDate));

				} catch (Exception e) {
					model.addAttribute("docsList", e.getMessage());
				}
			}
			mnv.setViewName("/web/cra/subjectsByDate");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/updateSubjectStatus", method = RequestMethod.POST)
	public ModelAndView updateSubjectStatus(HttpServletRequest request, Model model,
			@RequestParam("patientIdS") String patientIdS, @RequestParam("statusValue") String statusValue,
			@RequestParam("startDateS") String startDateS, @RequestParam("endDateS") String endDateS) {
		ModelAndView mnv = new ModelAndView();
		String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
		UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
		mnv.addObject("FullName", userEnt.getFullName());
		if (userEnt != null) {
			studyPatientService.updatePatientStatus(patientIdS, statusValue);
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("UPDATE PATIENT STATUS");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userEnt.getUserId());
			logModel.setTrailParticipant(patientIdS);
			logModel.setDescription("Update Patient Status as " + statusValue);
			masterDataService.createLogReport(logModel);
		}
		mnv.addObject("startDate", startDateS);
		mnv.addObject("endDate", endDateS);
		mnv.setViewName("redirect:/web/cra/subjectsByDateF");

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
			mnv.setViewName("/web/cra/demographic");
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
					List<PatientStudyVisitModel> dataList = studyPatientService.findByPatientVisit(patientId);
					model.addAttribute("dataList", dataList);
					model.addAttribute("addDataList", studyPatientService.findByPatient(patientId));
					model.addAttribute("patientId", patientId);
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("PATIENT CRF VISITS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Patient Visit List");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/cra/subjectVisits");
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
			model.addAttribute("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					List<PatientStudyVisitModel> dataList = studyPatientService.findWebPatientVisit(patientId, visitId);
					List<SourceDocumentModel> modelData = studyPatientService.findSourceDocumentByVisit(patientId,
							visitId);
					model.addAttribute("dataList", dataList);
					model.addAttribute("docList", modelData);
					model.addAttribute("patientId", patientId);
					model.addAttribute("visitId", visitId);
					model.addAttribute("visitName", dataList.get(0).getVisitName());
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("PATIENT CRF");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Subject Case Report Form");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/cra/subjectCRF");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}

	@RequestMapping(value = "/subjectFields", method = RequestMethod.GET)
	public ModelAndView getFormFieldsBySubject(HttpServletRequest request, Model model, @RequestParam String patientId,
			@RequestParam Integer sectionId, @RequestParam Integer categoryId, @RequestParam Integer visitId) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			System.out.println(userSecuritId);
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				VisitSectionModel modelData = studyPatientService.findWebVisitsSourceDocByPatient(patientId, sectionId,
						categoryId, visitId);
				try {
					model.addAttribute("dataList",
							studyPatientService.findVisitSectionsMulti(patientId, visitId, sectionId));
					model.addAttribute("questionsData", modelData);
					model.addAttribute("patientStatus", modelData.getPatientStatus());
					model.addAttribute("patientId", patientId);
					model.addAttribute("patientName", modelData.getPatientName());
					model.addAttribute("serialNumber", modelData.getPatientNumber());
					model.addAttribute("sectionId", sectionId);
					model.addAttribute("categoryId", categoryId);
					model.addAttribute("visitId", visitId);
				} catch (Exception e) {
					model.addAttribute("questionsData", e.getMessage());
				}
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PATIENT FORM FIELDS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("List of Fields for " + modelData.getTitle());
				masterDataService.createLogReport(logModel);
			}
			mnv.setViewName("/web/cra/subjectQuestions");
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
			mnv.setViewName("/web/cra/sourceDocuments");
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
			mnv.setViewName("/web/cra/dataReports");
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
				view.setViewName("/web/cra/dataReports");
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
				view.setViewName("/web/cra/dataReports");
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
				view.setViewName("/web/cra/dataReports");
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
			mnv.setViewName("/web/cra/zoneReport");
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
			mnv.setViewName("/web/cra/studyStatusReport");
		} else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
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
			mnv.setViewName("/web/cra/outcomeReport");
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
	@RequestMapping(value = "/updateSDVByVisit", method = RequestMethod.POST)
	public ModelAndView updateSDVCheckByVisit(Model model, HttpServletRequest request,
			@RequestParam("statusSDVV") String statusSDVV,
			@RequestParam("vstIdSDVV") Integer vstIdSDVV, @RequestParam("patIdSDVV") String patIdSDVV)
			throws ClinIVException {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			if (userEnt != null) {
				studyPatientService.updatePatientSDVStatusByVisit(vstIdSDVV, statusSDVV, patIdSDVV);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SDV CHECK UPDATE VISIT");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("SDV Status Updated Successfully Visit: " + vstIdSDVV);
				masterDataService.createLogReport(logModel);
				//mnv.addObject("visitId", vstIdSDVV);
				mnv.addObject("patientId", patIdSDVV);
				mnv.setViewName("redirect:/web/cra/subjectVisits");
			}
		}
		return mnv;
	}
	@RequestMapping(value = "/updateSDVCheck", method = RequestMethod.POST)
	public ModelAndView updateSDVCheck(Model model, HttpServletRequest request,
			@RequestParam("catIdSDV") Integer catIdSDV, @RequestParam("statusSDV") String statusSDV,
			@RequestParam("vstIdSDV") Integer vstIdSDV, @RequestParam("patIdSDV") String patIdSDV)
			throws ClinIVException {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			if (userEnt != null) {
				studyPatientService.updatePatientCRFStatus(catIdSDV, statusSDV);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SDV CHECK UPDATE");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setCategoryId(String.valueOf(catIdSDV));
				logModel.setTrailParticipant(patIdSDV);
				logModel.setDescription("SDV Status Updated Successfully " + statusSDV);
				masterDataService.createLogReport(logModel);
				mnv.addObject("patientId", patIdSDV);
				if(vstIdSDV == 0) {
					mnv.setViewName("redirect:/web/cra/subjectVisits");
				}
				else {
					mnv.addObject("visitId", vstIdSDV);
					mnv.setViewName("redirect:/web/cra/subjectCrf");
				}
			}
		}
		return mnv;
	}

	@RequestMapping(value = "/updateSDVCheckQ", method = RequestMethod.POST)
	public ModelAndView updateSDVCheckQ(Model model, HttpServletRequest request,
			@RequestParam("catIdSDV") Integer catIdSDV, @RequestParam("statusSDV") String statusSDV,
			@RequestParam("questionIdSDV") Integer questionIdSDV, @RequestParam("patIdSDV") String patIdSDV,
			@RequestParam("vstIdSDV") Integer vstIdSDV, @RequestParam("sectIdSDV") Integer sectIdSDV)
			throws ClinIVException {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			if (userEnt != null) {
				studyPatientService.updatePatientCRFStatusQuest(catIdSDV, questionIdSDV, statusSDV);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SDV CHECK UPDATE FIELD");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setCategoryId(String.valueOf(catIdSDV));
				logModel.setTrailParticipant(patIdSDV);
				logModel.setQuestionId(questionIdSDV);
				logModel.setDescription("SDV Status Updated Successfully: " + statusSDV);
				masterDataService.createLogReport(logModel);
				if(vstIdSDV == 0) {
					mnv.addObject("patientIdA", patIdSDV);
					mnv.addObject("categoryIdA", catIdSDV);
					mnv.setViewName("redirect:/web/cra/subjectAddFields");
				}
				else {
					mnv.addObject("patientId", patIdSDV);
					mnv.addObject("categoryId", catIdSDV);
					mnv.addObject("sectionId", sectIdSDV);
					mnv.addObject("visitId", vstIdSDV);
					mnv.setViewName("redirect:/web/cra/subjectFields");
				}
			}
		}
		return mnv;
	}

	@RequestMapping(value = "/updateDataLock", method = RequestMethod.POST)
	public ModelAndView updateDataLock(Model model, HttpServletRequest request,
			@RequestParam("catIdLock") Integer catIdLock, @RequestParam("statusLock") String statusLock,
			@RequestParam("vstIdLock") Integer vstIdLock, @RequestParam("patIdLock") String patIdLock)
			throws ClinIVException {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			if (userEnt != null) {
				studyPatientService.updatePatientCRFLockStatus(catIdLock, statusLock);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("DATA LOCK CHECK UPDATE");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Data Lock Status Updated Successfully:" + catIdLock);
				masterDataService.createLogReport(logModel);
				mnv.addObject("visitId", vstIdLock);
				mnv.addObject("patientId", patIdLock);
				mnv.setViewName("redirect:/web/cra/subjectCrf");
			}
		}
		return mnv;
	}

	@RequestMapping(value = "/subjectAddFields", method = RequestMethod.GET)
	public ModelAndView getAddFormFieldsBySubject(HttpServletRequest request, Model model,
			@RequestParam String patientIdA, @RequestParam Integer categoryIdA) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			System.out.println(userSecuritId);
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				VisitSectionModel modelData = studyPatientService.findVisitsByPatientAndCategory(categoryIdA,
						patientIdA);
				try {
					model.addAttribute("questionsData", modelData);
					model.addAttribute("patientId", patientIdA);
					model.addAttribute("categoryId", categoryIdA);
					model.addAttribute("visitId", modelData.getVisitId());
					model.addAttribute("sectionId", modelData.getQuestions().get(0).getSectionId());
					model.addAttribute("patientStatus", modelData.getPatientStatus());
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
			mnv.setViewName("/web/cra/subjectQuestionsAdd");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}
	@RequestMapping(value = { "/PatientVisitReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadConsolidatedReportDataByPatient(final Model model, @RequestParam Integer visitIdC,
			@RequestParam String patientIdC, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, ConsolidatedReportModel> reportDataMap = (Map<String, ConsolidatedReportModel>)masterDataService.getConsildatedDataDownload(patientIdC, visitIdC);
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
			}
			else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("redirect:/web/cra/subjectVisits"); 
			}
		}
		return view;
	}
	@RequestMapping(value = { "/VisitFormReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadFormConsolidatedReportDataByPatient(Model model, @RequestParam Integer visitIdV,
			 HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, ConsolidatedReportModel> reportDataMap = (Map<String, ConsolidatedReportModel>)masterDataService.getConsildatedDataDownloadByVisit(visitIdV);
			if (reportDataMap != null) {
				view = new ModelAndView("ConsolidatedReportV", "ConsolidatedReportV", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD VISIT FORM REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded Form Visit Data");
					masterDataService.createLogReport(logModel);
				}
			}
			else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("redirect:/web/cra/crfVisits"); 
			}
		}
		return view;
	}

	@RequestMapping(value = "/crfVisits", method = RequestMethod.GET)
	public ModelAndView getCrfVisits(HttpServletRequest request, Model model) {
		logger.debug("Received request to show admin page");
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", sectionService.findAllVisitsForDownload());
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("CRF VISITS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Case Report Form Visits");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/cra/visitSections");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}
	@RequestMapping(value = { "/QueryReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadQueryReport(Model model,
			 HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, List<QueryDownloadModel>> reportDataMap = (Map<String, List<QueryDownloadModel>>)masterDataService.getQueryDownload();
			if (reportDataMap != null) {
				view = new ModelAndView("QueryReport", "QueryReport", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD QUERY REPORT");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded Query Report");
					masterDataService.createLogReport(logModel);
				}
			}
			else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("redirect:/web/cra/queries"); 
			}
		}
		return view;
	}
	@RequestMapping(value = { "/AllFormReports.xls" }, method = { RequestMethod.POST })
	public ModelAndView downloadAllFormConsolidatedReportData(Model model, HttpServletRequest request) {
		ModelAndView view = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			Map<String, ConsolidatedReportModel> reportDataMap = (Map<String, ConsolidatedReportModel>) masterDataService
					.getConsildatedDataDownloadAllVisits();
			if (reportDataMap != null) {
				view = new ModelAndView("ConsolidatedReportA", "ConsolidatedReportA", reportDataMap);
				UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
				if (userEnt != null) {
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOAD ALL FORM REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloaded All Form Data");
					masterDataService.createLogReport(logModel);
				}
//				 view.setViewName("redirect:/web/cra/crfVisitsC");
			} else {
				view.addObject("deviceMsg", "No Data Found!");
				view.setViewName("redirect:/web/cra/crfVisits");
			}
		}
		return view;
	}
	@RequestMapping(value = "/downloadLogs", method = RequestMethod.GET)
	public ModelAndView getDownloadLogs(HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					model.addAttribute("dataList", masterDataService.findAllLogsDownload());
					model.addAttribute("siteList", studyService.findAllSites());
					model.addAttribute("formList", sectionService.findAll());
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("DOWNLOADED LOGS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Downloadable Logs");
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("/web/cra/downloadLogs");
		} else {
			mnv.addObject("url", "./support.do");
			mnv.addObject("url_name", "Support");
			mnv.setViewName("/web/auth/loginpage");
		}
		return mnv;
	}
	@RequestMapping(value = "/patBySite", method = RequestMethod.GET)
	public @ResponseBody List<StudyMobilePatientModel> getCountryByRegion(@RequestParam String siteId) {
		List<StudyMobilePatientModel> dataList = studyPatientService.findAllSubjectsById(siteId);
		System.out.print("SiteId:" + dataList.size());
		return dataList;
	}
//	@RequestMapping(value = "/createNewDownload", method = RequestMethod.POST)
//	public ModelAndView createNewDownloadLogs(HttpServletRequest request, 
//			@RequestParam("category") String category, Model model) {
//		ModelAndView mnv = new ModelAndView();
//		if (request.getSession().getAttribute("UserSecuritId") != null) {
//			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
//			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
//			mnv.addObject("FullName", userEnt.getFullName());
//			if (userEnt != null) {
//				try {
//					masterDataService.createNewLog(category, userEnt.getUserId());
//					LogReportModel logModel = new LogReportModel();
//					logModel.setActivity("NEW DOWNLOAD LOG");
//					logModel.setCreatedDate(Calendar.getInstance().getTime());
//					logModel.setUserId(userEnt.getUserId());
//					logModel.setDescription("Created New Download Log - " + category);
//					masterDataService.createLogReport(logModel);
//				} catch (Exception e) {
//					model.addAttribute("dataList", e.getMessage());
//				}
//			}
//			mnv.setViewName("redirect:/web/cra/downloadLogs");
//		} else {
//			mnv.addObject("url", "./support.do");
//			mnv.addObject("url_name", "Support");
//			mnv.setViewName("/web/auth/loginpage");
//		}
//		return mnv;
//	}
	@RequestMapping(value = "/createNewDownload", method = RequestMethod.POST)
	public ModelAndView createNewDownloadLogs(HttpServletRequest request, 
			@RequestParam("category") String category,
			@RequestParam("startDate") String startDate,
			@RequestParam(value = "patientId", required = false) String patientId,
			@RequestParam(value = "visitId", required = false) String visitId,
			@RequestParam(value = "secId", required = false) String secId,
			@RequestParam("endDate") String endDate,Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName", userEnt.getFullName());
			if (userEnt != null) {
				try {
					masterDataService.createNewLog(category, userEnt.getUserId(), startDate, endDate, secId, visitId,patientId);
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("NEW DOWNLOAD LOG");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userEnt.getUserId());
					logModel.setDescription("Created New Download Log - " + category);
					masterDataService.createLogReport(logModel);
				} catch (Exception e) {
					model.addAttribute("dataList", e.getMessage());
				}
			}
			mnv.setViewName("redirect:/web/cra/downloadLogs");
		} else {
			mnv.addObject("url", "./support.do");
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
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				model.addAttribute("siteList", studyService.getAllSites());
				model.addAttribute("reportData", studyPatientService.findAllSiteReport());
//				LogReportModel logModel = new LogReportModel();
//				logModel.setActivity("SITE REPORTS");
//				logModel.setCreatedDate(Calendar.getInstance().getTime());
//				logModel.setUserId(userEnt.getUserId());
//				logModel.setDescription("Accessed Data Site Reports");
//				masterDataService.createLogReport(logModel);	
			}
			mnv.setViewName("/web/cra/siteReport");
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}

	@RequestMapping(value = "/siteReportFilter", method = RequestMethod.GET)
	public @ResponseBody SiteReportModel getSiteReportFilter(@RequestParam Integer siteId, Model model) {
		SiteReportModel reportData = new SiteReportModel();
		if (siteId == 0) {
			reportData = studyPatientService.findAllSiteReport();
		}
		else {
			reportData = studyPatientService.findAllSiteReportBySite(siteId);

		}
		return reportData;
	}
	@RequestMapping(value = "/siteSummaryReport", method = RequestMethod.GET)
	public ModelAndView getSiteReportsSummary(HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				model.addAttribute("siteList", studyPatientService.findAllSiteReportModel());
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SITE REPORTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Data Site Reports");
				masterDataService.createLogReport(logModel);	
			}
			mnv.setViewName("/web/cra/siteSummaryReport");
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/siteSummaryReportFilter", method = RequestMethod.GET)
	public ModelAndView getSiteReportsSummaryFilter(HttpServletRequest request,
			@RequestParam Map<String, String[]> reqParam, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			mnv.addObject("FullName",userEnt.getFullName());
			if (userEnt != null) {
				
//				ArrayList<String> fromDateArray = new ArrayList<String>();
//				ArrayList<String> toDateArray = new ArrayList<String>();
//
//				Map map = request.getParameterMap();
//				for (Object key : map.keySet()) {
//					String keyStr = (String) key;
//					String[] value = (String[]) map.get(keyStr);
//					System.out.println(" Length: " + value.length);
//					for (int i = 0; i < value.length; i++) {
//						if (key.equals("fromDate")) {
//							System.out.println("From Date : " + value[i]);
//							fromDateArray.add(value[i]);
//						} else if (key.equals("toDate")) {
//							System.out.println("To Date : " + value[i]);
//							toDateArray.add(value[i]);
//						}
//					}
//				}
//				if (fromDateArray.size() == toDateArray.size()) {
//					for (int i = 0; i < sectionArray.size(); i++) {
//						SectionModel sectionModel = new SectionModel();
//						sectionModel.setStudyId(Integer.parseInt(crfId));
//						sectionModel.setCompanyId(companyId);
//						sectionModel.setTitle(sectionArray.get(i));
//						sectionModel.setDescription(descriptionArray.get(i));
//						model.addAttribute("section", sectionModel);
//						sectionService.createSection(model);
//					}
//				}
				
//				LogReportModel logModel = new LogReportModel();
//				logModel.setActivity("SITE REPORTS");
//				logModel.setCreatedDate(Calendar.getInstance().getTime());
//				logModel.setUserId(userEnt.getUserId());
//				logModel.setDescription("Accessed Data Site Reports");
//				masterDataService.createLogReport(logModel);	
			}
			mnv.setViewName("/web/cra/siteSummaryReport");
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/customReport1", method = RequestMethod.GET)
	public ModelAndView getCustomReport1(HttpServletRequest request, Model model) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			if (userEnt != null) {
				model.addAttribute("dataList", studyPatientService.findCustomReport1());
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("CUSTOM DASHBOARD REPORT 1");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Custom Dashboard Report One");
				masterDataService.createLogReport(logModel);	
			}
			mnv.setViewName("/web/cra/customReport1");
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/customReport2", method = RequestMethod.GET)
	public ModelAndView getCustomReport2(HttpServletRequest request, Model model,
			@RequestParam Integer visitId,@RequestParam Integer siteId) {
		ModelAndView mnv = new ModelAndView();
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			if (userEnt != null) {
				List<StudyVisitModel>visitList = sectionService.findAllVisits();
				StudyVisitModel modelCheck = new StudyVisitModel();
				modelCheck.setVisitId(0);
				modelCheck.setVisitName("Additional Forms");
				visitList.add(modelCheck);
				model.addAttribute("visitList", visitList);
				model.addAttribute("siteList", studyService.findAllSites());
				model.addAttribute("dataList", studyPatientService.findCustomReport2(visitId, siteId));
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("CUSTOM DASHBOARD REPORT 2");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userEnt.getUserId());
				logModel.setDescription("Accessed Custom Dashboard Report Two");
				masterDataService.createLogReport(logModel);	
			}
			mnv.setViewName("/web/cra/customReport2");
		}
		else {
			mnv.addObject("url", "./support");
			mnv.addObject("url_name","Support");
			mnv.setViewName("/web/auth/loginpage"); 
		}
		return mnv;
	}
	@RequestMapping(value = "/deleteQuery", method = RequestMethod.POST)
	public @ResponseBody String deleteQuery(Model model, HttpServletRequest request,
			@RequestParam("queryIdD") Integer queryIdD,
			@RequestParam("comments") String comments)
			throws ClinIVException, IOException {
		String status = "no";
		if (request.getSession().getAttribute("UserSecuritId") != null) {
			String userSecuritId = request.getSession().getAttribute("UserSecuritId").toString();
			UserEntity userEnt = userDAO.findBySecurityId(Integer.parseInt(userSecuritId));
			if (userEnt != null) {
				queryService.deleteQueryStatus(queryIdD, comments, userEnt.getUserId());
				status = "yes";
			}
		}
		return status;
	}
}
