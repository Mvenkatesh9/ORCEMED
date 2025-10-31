
package com.clinivapps.controller.rest;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import com.clinivapps.model.StudyDocumentModel;
import com.clinivapps.model.StudyModel;
import com.clinivapps.model.StudyReportModel;
import com.clinivapps.model.TrialSiteModel;
import com.clinivapps.model.User;

import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.QueryDetailsModel;
import com.clinivapps.model.QueryModel;
import com.clinivapps.model.StudyDoctorModel;
import com.clinivapps.dao.QueryDAO;
import com.clinivapps.dao.SiteUserDAO;
import com.clinivapps.dao.TrailSiteDAO;
import com.clinivapps.entity.QueriesEntity;
import com.clinivapps.entity.SiteUsersEntity;
import com.clinivapps.entity.TrailSiteEntity;
import com.clinivapps.model.AppResponse;
import com.clinivapps.model.InclusionExcusionArrayModel;
import com.clinivapps.model.InclusionExcusionModel;
import com.clinivapps.service.EmailService;
import com.clinivapps.service.MasterDataService;
import com.clinivapps.service.QueryService;
import com.clinivapps.service.SMSService;
import com.clinivapps.service.StudyDoctorsService;
import com.clinivapps.service.StudyService;
import org.springframework.beans.factory.annotation.Autowired;
import com.clinivapps.service.UserService;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping({ "/study" })
public class StudyRestController{
	public static final String GET_ALL_STUDYS_BY_DOCTORID = "/getAllStudysByDocId";
	public static final String GET_ALL_STUDYS_BY_COMPANY_DOCTORID = "/getAllStudysByCompanyDocId";
	public static final String GET_STUDY_DETAILS_BYID = "/getStudyDetailsById";
	public static final String GET_STUDY_DETAILS_BY_LOGINID = "/getStudyDetailsByLoginId";
	public static final String GET_FAQS_BYID = "/getFaqsById";
	public static final String GET_STUDY_DOCUMENTS_BY_ID = "/getStudyDocumentsById";
	public static final String GET_STUDY_VISITS_BY_ID = "/getStudyVisitsById";
	public static final String GET_QUERIES_BY_SITE = "/getQueriesBySite";
	public static final String GET_QUERIES_BY_SITE_CATEGORY = "/getQueriesBySiteCategory";
	public static final String GET_QUERIES_BY_PATIENT = "/getQueriesByPatient";
	public static final String GET_QUERIES_BY_SITE_FILTER = "/getQueriesBySiteFilter";
	public static final String GET_QUERY_DETAILS_BY_ID = "/getQueryDetailsById";
	public static final String UPDATE_QUERY_STATUS = "/updateQueryStatus";
	public static final String GET_STUDY_STATUS_REPORT = "/getStudyStatusReport";
	public static final String SUBMIT_STUDY_APPROVAL = "/submitApproval";

	@Autowired
	UserService userService;
	@Autowired
	StudyService studyService;
	@Autowired
	StudyDoctorsService studyDoctorsService;
	@Autowired
	SMSService smsService;
	@Autowired
	EmailService emailService;
	@Autowired
	MasterDataService masterDataService;
	@Autowired
	QueryService queryService;
	@Autowired
	SiteUserDAO siteUserDAO;
	@Autowired
	TrailSiteDAO siteDAO;
	@Autowired
	QueryDAO queryDAO;
	
	@RequestMapping(value = StudyRestController.GET_STUDY_DETAILS_BY_LOGINID, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getStudyDetailsByStudyId(@RequestParam("loginId")String loginId) {
		final AppResponse response = new AppResponse();
		try {
			StudyModel studyModel = studyService.findByStudyId(1);
			if (studyModel != null) {
				User userData = userService.findByLoginId(loginId);
				if (userData.getUserId() != null) {
					List<SiteUsersEntity> siteUsers = siteUserDAO.findByUserId(userData.getUserId());
					List<TrailSiteEntity> sites = new ArrayList<>();
					List<QueriesEntity> queries = new ArrayList<>();
					for (SiteUsersEntity siteUser : siteUsers) {
						TrailSiteEntity siteEntity = siteDAO.findBySiteId(siteUser.getSiteId());
						studyModel.setTrailSiteName(siteEntity.getSiteName());
						studyModel.setSiteCode(siteEntity.getSiteCode());
						studyModel.setTrailSiteId(siteEntity.getId());
						queries = queryDAO.findByAssignedIdStatus(siteEntity.getId(),"OPEN");
						sites.add(siteEntity);
					}
					studyModel.setTrailSites(sites);
					Integer queryCount = queries.size();
					studyModel.setQueryCount(queryCount);
					response.setResult(studyModel);
					response.setStatus("Success");
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("STUDY DETAILS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userData.getUserId());
					logModel.setDescription("All Study Details");
					masterDataService.createLogReport(logModel);
				}
				else {
					studyModel.setStudyStatus("ACTIVE");
					//response.setResult(studyModel);
					response.setMessage("This User don't have Study Access, Please contact your Sponsor.");
					response.setStatus("Fail");
				}
			}
			else {
				response.setMessage("Invalid Data");
				response.setStatus("Fail");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = StudyRestController.GET_STUDY_DETAILS_BYID, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getStudyDetailsByStudyId(@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			StudyModel studyModel = studyService.findByStudyId(1);
			User userData = userService.findByUserId(userId);
			if (userData.getUserId() != null) {
				if (studyModel != null) {
					response.setResult(studyModel);
					response.setStatus("Success");
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("STUDY DETAILS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(userId);
					logModel.setDescription("All Study Details");
					masterDataService.createLogReport(logModel);
				}
				else {
					response.setMessage("Invalid Data");
					response.setStatus("Fail");
				}
			}
			else {
				studyModel.setStudyStatus("ACTIVE");
				response.setResult(studyModel);
				response.setStatus("Success");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}

	@RequestMapping(value = StudyRestController.GET_STUDY_DOCUMENTS_BY_ID, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getStudyDocumentsById(@RequestParam("type") String type,@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<StudyDocumentModel> documentList = studyService.getStudyDocumentData(type);
			if (documentList != null) {
				response.setResult(documentList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY DOCUMENTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("All Study Documents");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("No Data");
				response.setStatus("Fail");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = StudyRestController.GET_QUERIES_BY_PATIENT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getQueriesByPatientId(@RequestParam("patientId") String patientId,@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<QueryModel> queryList = queryService.findByPatientId(patientId);
			if (queryList != null) {
				response.setResult(queryList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PATIENT QUERIES");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("All Patient Queries");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("No Data");
				response.setStatus("Fail");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = StudyRestController.GET_QUERIES_BY_SITE, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getQueriesById(@RequestParam("siteId") Integer siteId,@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<QueryModel> queryList = queryService.findByAssignedId(siteId);
			if (queryList != null) {
				response.setResult(queryList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY VISITS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("All Study Visits");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("No Data");
				response.setStatus("Fail");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = StudyRestController.GET_QUERIES_BY_SITE_CATEGORY, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getQueriesBySectoinId(@RequestParam("siteId") Integer siteId,
			@RequestParam("categoryId") Integer categoryId,
			@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<QueryModel> queryList = queryService.findByAssignedIdAndCategory(siteId,categoryId);
			if (queryList != null) {
				response.setResult(queryList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY VISITS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("All Study Visits");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("No Data");
				response.setStatus("Fail");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = StudyRestController.GET_QUERIES_BY_SITE_FILTER, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getQueriesByIdFilterStatus(@RequestParam("siteId") Integer siteId,
			@RequestParam("patientId") String patientId, @RequestParam("visitId") Integer visitId,
			@RequestParam("sectionId") Integer sectionId, @RequestParam("questionId") Integer questionId,
			@RequestHeader("userId")Integer userId, @RequestParam("status")String status) {
		final AppResponse response = new AppResponse();
		try {
			List<QueryModel> queryList = queryService.findByFilterPatientVisits(visitId, sectionId,
					questionId, patientId, status, siteId);
			if (queryList != null) {
				response.setResult(queryList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SITE QUERIES BY STATUS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("All Site Queries with " + status);
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("No Data");
				response.setStatus("Fail");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = StudyRestController.GET_QUERY_DETAILS_BY_ID, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getQueryDetailsById(@RequestParam("queryId") Integer queryId,@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<QueryDetailsModel> queryList = queryService.findDetailsByQueryId(queryId);
			if (queryList != null) {
				response.setResult(queryList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY VISITS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("All Study Visits");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("No Data");
				response.setStatus("Fail");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = StudyRestController.UPDATE_QUERY_STATUS, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse updateQueryDetails(@RequestBody QueryDetailsModel queryDataModel) {
		final AppResponse response = new AppResponse();
		try {
			User userEnt = userService.findByUserId(queryDataModel.getUpdatedUserId());
			queryService.updateQuery(queryDataModel, userEnt.getRoleId());
			response.setMessage("Updated Successfully!");
			response.setStatus("Success");

		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}

	@RequestMapping(value = StudyRestController.GET_STUDY_STATUS_REPORT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getStudyStatusReport(@RequestParam("studyCode")String studyCode) {
		final AppResponse response = new AppResponse();
		try {
			
					StudyReportModel reportModel = studyService.getStudyReportCountData();
					
					response.setResult(reportModel);
					response.setStatus("Success");

					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("STUDY STATUS REPORTS");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(0);
					logModel.setDescription("Accessed Study Status Report");
					masterDataService.createLogReport(logModel);	
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	
}
