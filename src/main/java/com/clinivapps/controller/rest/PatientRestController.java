
package com.clinivapps.controller.rest;

import com.clinivapps.model.PatientProfileModel;
import com.clinivapps.model.PatientStudyVisitModel;
import com.clinivapps.model.SectionModel;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import com.clinivapps.model.SourceDocumentModel;
import com.clinivapps.model.StudyMobilePatientModel;
import com.clinivapps.model.StudyPatientModel;
import com.clinivapps.model.VisitSectionModel;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import com.clinivapps.model.AppResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.slf4j.LoggerFactory;
import com.clinivapps.service.EmailService;
import com.clinivapps.service.OTPService;
import com.clinivapps.service.SMSService;
import com.clinivapps.service.StudyService;
import com.clinivapps.service.StudyPatientsService;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.service.MasterDataService;
import com.clinivapps.dao.DeviceTokenDAO;
import com.clinivapps.dao.StudyPatientsDAO;

import org.springframework.beans.factory.annotation.Autowired;
import com.clinivapps.service.UserService;
import org.slf4j.Logger;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({ "/patient" })
public class PatientRestController{
	public static final String ENROLL_NEW_PATIENT = "/enrollNewPatient";
	public static final String UPDATE_PATIENT = "/updatePatient";
	public static final String APPROVE_PATIENT_VISIT = "/approvePatientVisit";
	public static final String GET_ALL_PATIENTS = "/getAllPatients";
	public static final String GET_ALL_PATIENTS_BY_SITE_ID_STATUS = "/getAllPatientsBySiteAndStatus";
	public static final String GET_STUDY_BY_MOBILE_NUMBER_AND_PATIENT_ID = "/getStudyByPatientNumberAndPatient";
	public static final String GET_PATIENT_DETAILS = "/getPatientDetailsById";
	public static final String GET_ALL_PATIENTS_BY_STATUS = "/getAllPatientsByStatus";
	public static final String SUBMIT_SOURCE_DOCUMENT = "/submitSourceDocument";
	public static final String UPDATE_SOURCE_DOCUMENT = "/updateSourceDocument";
	public static final String GET_SOURCE_DOCUMENT_BY_CATEGORY_VISIT = "/getSourceDocumentByCategoryVisit";
	public static final String GET_SOURCE_DOCUMENT_BY_VISIT= "/getSourceDocumentByVisit";
	public static final String GET_PATIENT_QUESTIONS_BY_SECTION = "/getPatientVisitsBySection";
	public static final String GET_PATIENT_QUESTIONS_BY_CATEGORY = "/getPatientVisitsByCategory";
	public static final String GET_PATIENT_VISITS = "/getPatientVisits";
	public static final String GET_PATIENT_DAIRY_BY_PATIENT = "/getPatientDairyByPatient";
	public static final String APPROVE_PATIENT = "/approvePatient";
	public static final String GENERATE_CRF = "/generateCrf";
	public static final String ADD_NEW_VISITS = "/addNewVisit";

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
	@Autowired
	StudyPatientsService studyPatientService;
	@Autowired
	StudyService studyService;
	@Autowired
	MasterDataService masterDataService;
	@Autowired
	StudyPatientsDAO stuyPatientsDAO;
	static {
		logger = LoggerFactory.getLogger(PatientRestController.class);
	}

	@RequestMapping(value = PatientRestController.ENROLL_NEW_PATIENT, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse register(@RequestBody StudyPatientModel studyPatientModel) {
		final AppResponse response = new AppResponse();
		try {
			if (studyPatientModel != null) {
				StudyPatientModel checkUser = studyPatientService.findByPatientAndDoctor(studyPatientModel);
				if (checkUser.getEnrolledUserId() != null) {
					if (checkUser.getStatus().equals("SCREENING")) {
						studyPatientModel.setPatientId(checkUser.getPatientId());
						String patId = studyPatientService.updatePatient(studyPatientModel);
						response.setMessage(patId);
						response.setStatus("Success");
						LogReportModel logModel = new LogReportModel();
						logModel.setActivity("UPDATE PATIENT");
						logModel.setCreatedDate(Calendar.getInstance().getTime());
						logModel.setUserId(studyPatientModel.getEnrolledUserId());
						logModel.setDescription("Updated Patient Data");
						masterDataService.createLogReport(logModel);
					}
					else {
						response.setMessage("For the above details, Patient is already Created, Please change the Mobile Number");
						response.setStatus("Fail");
					}
				}
				else {
					if(studyPatientModel.getCrfQuestionModel().get(0).getAnswer().equals("Yes")) {
						String patId = studyPatientService.enrollNewPatient(studyPatientModel);
						if (patId.contains("Was the subject")) {
							response.setMessage(patId);
							response.setStatus("Fail");
						}
						else {
							response.setMessage(patId);
							response.setStatus("Success");
							LogReportModel logModel = new LogReportModel();
							logModel.setActivity("ENROLL NEW PATIENT");
							logModel.setCreatedDate(Calendar.getInstance().getTime());
							logModel.setUserId(studyPatientModel.getEnrolledUserId());
							logModel.setDescription("Enrolling new patient");
							masterDataService.createLogReport(logModel);
						}
					}
					else {
						response.setMessage("Was the subject enrolled for the study after providing informed consent? must be Yes");
						response.setStatus("Fail");
					}
					
				}
			}
			else {
				response.setMessage("Already Created");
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
	@RequestMapping(value = PatientRestController.UPDATE_PATIENT, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse updatePatient(@RequestBody StudyPatientModel studyPatientModel) {
		final AppResponse response = new AppResponse();
		try {
			if (studyPatientModel != null) {
				PatientProfileModel checkUser = studyPatientService.findByPatientId(studyPatientModel.getPatientId());
				if (checkUser.getEnrolledUserId() != null) {
					studyPatientService.updatePatient(studyPatientModel);
					response.setMessage("Patient Updated Successfully!");
					response.setStatus("Success");
					LogReportModel logModel = new LogReportModel();
					logModel.setActivity("UPDATE PATIENT");
					logModel.setCreatedDate(Calendar.getInstance().getTime());
					logModel.setUserId(studyPatientModel.getEnrolledUserId());
					logModel.setDescription("Updated Patient Data, Reason: " + studyPatientModel.getRemarks());
					masterDataService.createLogReport(logModel);
				}
				else {
					response.setMessage("No Patient Created for the following details");
					response.setStatus("Fail");
				}
			}
			else {
				response.setMessage("Already Created");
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

	@RequestMapping(value = PatientRestController.APPROVE_PATIENT_VISIT, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse approvePatientLabData(@RequestBody PatientStudyVisitModel patModel) {
		final AppResponse response = new AppResponse();
		try {
			if (studyPatientService.approvePatientVisit(patModel)) {
				response.setMessage("Patient Visit Approved Successfully!");
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PATIENT VISIT APPROVED");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(patModel.getUserId());
				logModel.setTrailParticipant(patModel.getPatientId());
				logModel.setDescription("Patient visit approved successfully by Investigator");
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setMessage("Source Document is not attached!");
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
	@RequestMapping(value = PatientRestController.GET_ALL_PATIENTS, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getAllPatientsByStudyId(@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<StudyMobilePatientModel> studyPatientModel = studyPatientService.findAllSubjects();
			if (studyPatientModel != null) {
				response.setResult(studyPatientModel);
				response.setStatus("Success");
				
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ALL PATIENTS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setDescription("All Patients in the Study");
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

	@RequestMapping(value = PatientRestController.GET_ALL_PATIENTS_BY_SITE_ID_STATUS, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getAllPatientsBySiteAndStatus(@RequestParam("siteId")Integer siteId,
			@RequestHeader("userId")Integer userId, @RequestParam("status")String status) {
		final AppResponse response = new AppResponse();
		try {
			List<StudyMobilePatientModel> studyPatientModel = new ArrayList<StudyMobilePatientModel>();
			Integer totalCount = 0;
			studyPatientModel = studyPatientService.findBySite(siteId, status);
			if(studyPatientModel != null) {
					totalCount = stuyPatientsDAO.findBySite(siteId).size();
				}
			if (studyPatientModel != null) {
				response.setResult(studyPatientModel);
				response.setStatus("Success");
				response.setMessage(totalCount.toString());
			}
			else {
				response.setMessage("Invalid user Id");
				response.setStatus("Fail");
			}
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("ALL PATIENTS");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userId);
			logModel.setDescription("All Patients in the Site");
			masterDataService.createLogReport(logModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}
	
	@RequestMapping(value = PatientRestController.GET_ALL_PATIENTS_BY_STATUS, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getAllPatientsByStudyAndStatus( @RequestParam("status")String status,@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<StudyPatientModel> studyPatientModel = studyPatientService.findByStatus(status);
			if (studyPatientModel != null) {
				response.setResult(studyPatientModel);
				response.setStatus("Success");
			}
			else {
				response.setMessage("Invalid user Id");
				response.setStatus("Fail");
			}
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("ALL PATIENTS BY STUDY");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userId);
			logModel.setDescription("All Patients in the Study");
			masterDataService.createLogReport(logModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}


	@RequestMapping(value = PatientRestController.SUBMIT_SOURCE_DOCUMENT, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse submitSourceDocument(@RequestBody SourceDocumentModel docModel) {
		final AppResponse response = new AppResponse();
		try {
				studyPatientService.createSourceDocument(docModel);
				response.setMessage("Document Uploaded Successfully!");
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SOURCE DOCUMENT UPLOADED");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(docModel.getUserId());
				logModel.setTrailParticipant(docModel.getPatientId());
				logModel.setDescription("Source Document Uploaded");
				masterDataService.createLogReport(logModel);
			
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = PatientRestController.UPDATE_SOURCE_DOCUMENT, method = { RequestMethod.POST })
	@ResponseBody
	public AppResponse updateSourceDocument(@RequestBody SourceDocumentModel docModel) {
		final AppResponse response = new AppResponse();
		try {
				studyPatientService.updateSourceDocument(docModel);
				response.setMessage("Document Updated Successfully!");
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SOURCE DOCUMENT REPLACED");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(docModel.getUserId());
				logModel.setTrailParticipant(docModel.getPatientId());
				logModel.setDescription("Source Document Replaced");
				masterDataService.createLogReport(logModel);
			
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = PatientRestController.GET_SOURCE_DOCUMENT_BY_VISIT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getVisitDataBySectionPatient(@RequestParam("patientId")String patientId, @RequestParam("visitId")Integer visitId,
			@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<SourceDocumentModel> documentData = studyPatientService.findSourceDocumentByVisit(patientId, visitId);
			if (documentData != null) {
				response.setResult(documentData);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SOURCE DOCUMENTS LIST");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Source Docuements");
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
	@RequestMapping(value = PatientRestController.GET_SOURCE_DOCUMENT_BY_CATEGORY_VISIT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getDocDataBySectionPatientVisit(@RequestParam("patientId")String patientId, @RequestParam("sectionId")Integer sectionId,
			@RequestParam("visitId")Integer visitId,@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<SourceDocumentModel> documentData = studyPatientService.findSourceDocumentByCategoryVisit(patientId, sectionId, visitId);
			if (documentData != null) {
				response.setResult(documentData);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("SOURCE DOCUMENTS LIST");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Source Docuements");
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
	@RequestMapping(value = PatientRestController.GET_PATIENT_QUESTIONS_BY_SECTION, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getVisitDataBySectionPatient(@RequestParam("patientId")String patientId, @RequestParam("sectionId")Integer sectionId,
			@RequestParam("visitId")Integer visitId, @RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			VisitSectionModel patientVisitData = studyPatientService.findVisitsByPatientAndSection(sectionId, patientId, visitId);
			if (patientVisitData != null) {
				response.setResult(patientVisitData);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PATIENT CRF Data");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Patient CRF data");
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
	@RequestMapping(value = PatientRestController.GET_PATIENT_QUESTIONS_BY_CATEGORY, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getVisitDataByCategoryPatient(@RequestParam("patientId")String patientId, @RequestParam("categoryId")Integer categoryId,
			@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			VisitSectionModel patientVisitData = studyPatientService.findVisitsByPatientAndCategoryQuery(categoryId, patientId);
			if (patientVisitData != null) {
				response.setResult(patientVisitData);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PATIENT CRF Data");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Patient CRF data");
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

	@RequestMapping(value = PatientRestController.GET_PATIENT_VISITS, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getVisitDataByStudyPatient(@RequestParam("patientId")String patientId,@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<PatientStudyVisitModel> patientVisitData = studyPatientService.findVisitDataByPatient(patientId);
			if (patientVisitData != null) {
				response.setResult(patientVisitData);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PATIENT VISITS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Patient Visits");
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
	@RequestMapping(value = PatientRestController.GET_PATIENT_DETAILS, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getPatientDetailsById(@RequestParam("patientId")String patientId,@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			PatientProfileModel profileModel = studyPatientService.findByPatientId(patientId);
			if (profileModel != null) {
				response.setResult(profileModel);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PATIENT DETAILS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Patient Details");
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
	@RequestMapping(value = PatientRestController.GET_PATIENT_DAIRY_BY_PATIENT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getPatientDataByStudyMonth(@RequestParam("patientId")String patientId, @RequestParam("fromDate")String fromDate, 
			@RequestParam("toDate")String toDate,@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			List<SectionModel> patientDairyList = studyPatientService.getPatientDairyDataBydates(patientId, fromDate, toDate);
			if (patientDairyList != null) {
				response.setResult(patientDairyList);
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PATIENT DIARY DATA");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Patient Diary Data");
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
	@RequestMapping(value = PatientRestController.APPROVE_PATIENT, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse getPatientDataByStudyMonth(@RequestParam("patientId")String patientId,
			@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			if(studyPatientService.generatePdf(patientId, userId)) {
				response.setStatus("Success");
				response.setMessage("Patient Approved Sucessfully!");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PATIENT APPROVED");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Patient Approved by the Investigator: " + patientId);
				masterDataService.createLogReport(logModel);
			}
			else {
				response.setStatus("Fail");
				response.setMessage("Couple of queries are pending for this patient, Please complete...");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = PatientRestController.GENERATE_CRF, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse generatePatientPdfFile(@RequestParam("patientId")String patientId,
			@RequestHeader("userId")Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			studyPatientService.getImagePDF(patientId, userId);
//			studyPatientService.getImagePDFEmpty();
				response.setStatus("Success");
				response.setMessage("PI Signature added Sucessfully!");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("PI SIGNATURE");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("PI Signature added: " + patientId);
				masterDataService.createLogReport(logModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}
	@RequestMapping(value = PatientRestController.ADD_NEW_VISITS, method = { RequestMethod.GET })
	@ResponseBody
	public AppResponse addNewVisit(@RequestParam("patientId") String patientId,
			@RequestHeader("userId") Integer userId) {
		final AppResponse response = new AppResponse();
		try {
			if (studyPatientService.addNewVisit(patientId, userId)) {
				response.setResult("Visit Added Successfully!, Please check in the list");
				response.setStatus("Success");
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("ADD UNSCHEDULED VISIT");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(patientId);
				logModel.setDescription("Added Unscheduled Visit");
				masterDataService.createLogReport(logModel);
			} else {
				response.setMessage("Invalid user Id");
				response.setStatus("Fail");
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.setMessage("Error occuured, Please contact customer support");
			response.setStatus("Error");
		}
		return response;
	}
}
