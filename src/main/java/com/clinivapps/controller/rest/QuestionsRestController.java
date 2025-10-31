package com.clinivapps.controller.rest;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import com.clinivapps.model.SectionModel;
import com.clinivapps.model.StudyVisitModel;
import com.clinivapps.model.UpdateCRFQuestionModel;
import com.clinivapps.model.VisitSectionModel;

import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.QuestionModel;
import com.clinivapps.entity.VisitEntity;
import com.clinivapps.model.AppResponse;
import com.clinivapps.model.CRFQuestionModel;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.clinivapps.service.EmailService;
import com.clinivapps.service.MasterDataService;
import com.clinivapps.service.QuestionService;
import com.clinivapps.service.SectionService;
import com.clinivapps.service.StudyDoctorsService;
import com.clinivapps.service.StudyPatientsService;
import com.clinivapps.service.StudyService;
import org.springframework.beans.factory.annotation.Autowired;
import com.clinivapps.service.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({ "/question" })
public class QuestionsRestController{
	public static final String GET_ALL_VISITS = "/getAllVisits";
	public static final String GET_ALL_SECTIONS_BY_VISIT = "/getAllSectionsByVisitId";
	public static final String GET_PATIENT_SECTIONS_BY_VISIT = "/getPatientSectionsByVisit";
	public static final String GET_UPDATED_SECTIONS_BY_VISIT = "/getUpdatedSectionsByVisitSection";
	public static final String GET_ALL_QUESTIONS_BYID = "/getAllQuestionsById";
	public static final String GET_FORM_BY_TYPE = "/getFormByType";
	public static final String GET_QUESTION_DETAILS_BY_ID = "/getQuestionDetailsById";
	public static final String GET_ALL_QUESTIONS_BY_PATIENT = "/getAllQuestionsByPatient";
	public static final String SUBMIT_QUESTIONS = "/submitQuestions";
	public static final String GET_FORMS_BY_PATIENT_DATE = "/getUpdatedFormsByPatientDate";
	public static final String GET_FORMS_BY_PATIENT = "/getUpdatedFormsByPatient";
	public static final String UPDATE_FORM = "/updateForm";
	public static final String APPROVE_FORM = "/approveForm";
	public static final String GET_FORM_DATA_BY_CATEGORY = "/getUpdatedDataByCategory";

	@Autowired
	UserService userService;
	@Autowired
	StudyService studyService;
	@Autowired
	StudyDoctorsService studyDoctorsService;
	@Autowired
	StudyPatientsService studyPatientService;
	@Autowired
	SectionService sectionService;
	@Autowired
	QuestionService questionService;
	@Autowired
	MasterDataService masterDataService;
	@Autowired
	EmailService emailService;	

	@RequestMapping(value = QuestionsRestController.GET_ALL_VISITS, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getAllSections(@RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<StudyVisitModel> sectionList = sectionService.findAllVisits();
			response.setResult(sectionList);
			response.setStatus("Success");
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = QuestionsRestController.GET_ALL_SECTIONS_BY_VISIT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getAllSections(@RequestParam("visitId") Integer visitId, @RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<SectionModel> sectionList = sectionService.findByVisitId(visitId);
			response.setResult(sectionList);
			response.setStatus("Success");
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("STUDY CRF SECTIONS");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userId);
			logModel.setDescription("Study CRF Section Details");
			masterDataService.createLogReport(logModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = QuestionsRestController.GET_ALL_QUESTIONS_BYID, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getAllQuestions(@RequestParam("sectionId") Integer sectionId,@RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<QuestionModel> questionList = questionService.findBySectionId(sectionId);
			if (questionList != null) {
				response.setResult(questionList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY CRF QUESTIONS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("Study CRF Question Details");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("Invalid user Id");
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
	@RequestMapping(value = QuestionsRestController.GET_PATIENT_SECTIONS_BY_VISIT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getPatientSections(@RequestParam("patientId") String patientId, 
			@RequestParam("visitId") Integer visitId, @RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<SectionModel> sectionList = new ArrayList<>();
			if (visitId != 0) {
				sectionList = sectionService.findByPatientVisitId(visitId, patientId);
			}
			else {
				sectionList = sectionService.findByFilledDataByPatientId(patientId);
			}
			response.setResult(sectionList);
			response.setStatus("Success");
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("PATIENT CRF SECTIONS");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userId);
			logModel.setDescription("Patient CRF Section Details");
			masterDataService.createLogReport(logModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = QuestionsRestController.GET_UPDATED_SECTIONS_BY_VISIT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getUpdatedPatientSections(@RequestParam("patientId") String patientId, 
			@RequestParam("visitId") Integer visitId,@RequestParam("sectionId") Integer sectionId, @RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<SectionModel> sectionList = sectionService.findByPatientVisitSectionId(visitId, sectionId, patientId);
			response.setResult(sectionList);
			response.setStatus("Success");
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("PATIENT CRF SECTIONS");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userId);
			logModel.setDescription("Patient CRF Section Details");
			masterDataService.createLogReport(logModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = QuestionsRestController.GET_QUESTION_DETAILS_BY_ID, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getQuestionDetails(@RequestParam("questionId") Integer questionId,@RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			QuestionModel questionList = questionService.findByQuestionId(questionId);
			if (questionList != null) {
				response.setResult(questionList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("DETAILED QUESTION");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("Question Details");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("Invalid user Id");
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
	@RequestMapping(value = QuestionsRestController.GET_ALL_QUESTIONS_BY_PATIENT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getQuestionDetailsByPatient(@RequestParam("sectionId") Integer sectionId,
			@RequestParam("patientId") String patientId, @RequestParam("visitId") Integer visitId,
			@RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<QuestionModel> questionList = questionService.findBySectionAndPatientId(sectionId,visitId, patientId);
			if (questionList != null) {
				response.setResult(questionList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("QUESTION LIST");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("Question List");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("Invalid user Id");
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
	@RequestMapping(value = QuestionsRestController.GET_FORM_BY_TYPE, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getFormByType(@RequestParam("type") String type,@RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			Integer sectionId = 0;
			if (type.equals("TREATMENT")) 
				sectionId = 5;
			else if (type.equals("AE")) 
				sectionId = 6;
			else if (type.equals("CONCOMITANT")) 
				sectionId = 7;
			
			List<QuestionModel> questionList = questionService.findBySectionId(sectionId);
			if (questionList != null) {
				response.setResult(questionList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("STUDY FORM " + type);
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("Study CRF Question Details");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("Invalid user Id");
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
	@RequestMapping(value = QuestionsRestController.SUBMIT_QUESTIONS, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse submiQuestions(@RequestBody List<CRFQuestionModel> crfQuestionModel) {
		final AppResponse response = new AppResponse();
		try {
			if (crfQuestionModel != null) {
				String statusStr = sectionService.submitQuestions(crfQuestionModel, crfQuestionModel.get(0).getPatientId());
				if (statusStr.equals("Success")) {
					String result = "";
					String statusD = "Success";
					String messageD = "Data Updated Successfully!";
					response.setStatus(statusD);
					response.setMessage(messageD);
					response.setResult(result);
				}
				else {
					response.setStatus("Fail");
					response.setMessage(statusStr);
				}
			}
			else {
				response.setMessage("Invalid Data!");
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
	@RequestMapping(value = QuestionsRestController.UPDATE_FORM, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse updateForm(@RequestBody List<CRFQuestionModel> crfQuestionModel) {
		final AppResponse response = new AppResponse();
		try {
			if (crfQuestionModel != null) {
				String statusStr = sectionService.updateForm(crfQuestionModel);
				if (statusStr.equals("Success")) {
					String result = "";
					String statusD = "Success";
					String messageD = "Data Updated Successfully!";
					response.setStatus(statusD);
					response.setMessage(messageD);
					response.setResult(result);
				}
				else {
					response.setMessage(statusStr);
					response.setStatus("Fail");
				}
			}
			else {
				response.setMessage("Invalid Data!");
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
	@RequestMapping(value = QuestionsRestController.GET_FORMS_BY_PATIENT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getUpdatedFormsByType(@RequestParam("patientId") String patientId, @RequestParam("sectionId") Integer sectionId, 
			 @RequestParam("visitId") Integer visitId, @RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<SectionModel> sectionList = sectionService.findCategoryFromByPatientVisitSection(patientId, sectionId, visitId);
			response.setResult(sectionList);
			response.setStatus("Success");
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("CRF UPDATED DATA");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userId);
			logModel.setDescription("CRF Updated Details");
			masterDataService.createLogReport(logModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}

	@RequestMapping(value = QuestionsRestController.GET_FORMS_BY_PATIENT_DATE, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getUpdatedFormsByTypeDate(@RequestParam("patientId") String patientId, @RequestParam("sectionId") Integer sectionId,
			@RequestHeader("userId") Integer userId, @RequestParam("fromDate") String fromDate, @RequestParam("toDate") String toDate) {
		final AppResponse response = new AppResponse();
		try {
			List<SectionModel> sectionList = sectionService.findCategoryFromByPatientSectionDate(patientId, sectionId, fromDate, toDate);
			response.setResult(sectionList);
			response.setStatus("Success");
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("STUDY CRF UPDATED FORMS");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userId);
			logModel.setDescription("Study CRF Forms Updated Details");
			masterDataService.createLogReport(logModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occured getting data");
			response.setStatus("Error");
		}
		return response;
	}
	
	
	
	@RequestMapping(value = QuestionsRestController.APPROVE_FORM, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse approveForm(@RequestBody List<CRFQuestionModel> crfQuestionModel) {
		final AppResponse response = new AppResponse();
		try {
			if (crfQuestionModel != null) {
				sectionService.approveQuestions(crfQuestionModel);
				response.setStatus("Success");
				response.setMessage("CRF Approved Successfully!");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("CRF Approved");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(crfQuestionModel.get(0).getUserId());
				logModel.setTrailParticipant(crfQuestionModel.get(0).getPatientId());
				logModel.setDescription("Form Data Approved");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("Invalid Data!");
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
	
	
	@RequestMapping(value = QuestionsRestController.GET_FORM_DATA_BY_CATEGORY, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getVisitDataByVisitPatient(@RequestParam("patientId")String patientId, @RequestParam("categoryId")Integer categoryId,
			@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			VisitSectionModel patientVisitData = sectionService.findVisitsByPatientAndCategory(categoryId, patientId);
			if (patientVisitData != null) {
				response.setResult(patientVisitData);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("FORM DETAILED DATA");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Form Data");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("Invalid user Id");
				response.setStatus("Fail");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}


}
