package com.clinivapps.service;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.clinivapps.dao.StudyDAO;
import com.clinivapps.dao.StudyPatientsDAO;
import com.clinivapps.dao.CRFQuestionDAO;
import com.clinivapps.dao.CRFQuestionMedicationDAO;
import com.clinivapps.dao.CRFSectionDAO;
import com.clinivapps.dao.DisplayPictureDAO;
import com.clinivapps.dao.PatientVisitDAO;
import com.clinivapps.dao.QueryDAO;
import com.clinivapps.dao.QueryDetailsDAO;
import com.clinivapps.dao.StudyDocumentsDAO;
import com.clinivapps.dao.QuestionDAO;
import com.clinivapps.dao.SectionDAO;
import com.clinivapps.dao.SiteUserDAO;
import com.clinivapps.dao.SourceDocumentDAO;
import com.clinivapps.dao.TrailSiteDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.dao.UserSecurityDAO;
import com.clinivapps.dao.VisitDAO;
import com.clinivapps.entity.StudyPatientsEntity;
import com.clinivapps.entity.TrailSiteEntity;
import com.clinivapps.entity.UserEntity;
import com.clinivapps.entity.UserSecurityEntity;
import com.clinivapps.entity.CRFQuestionsEntity;
import com.clinivapps.entity.CRFQuestionsMedicationEntity;
import com.clinivapps.entity.CRFSectionsEntity;
import com.clinivapps.entity.DisplayPictureEntity;
import com.clinivapps.entity.DownloadLogsEntity;
import com.clinivapps.entity.PatientVisitEntity;
import com.clinivapps.entity.QueriesEntity;
import com.clinivapps.entity.QueryDetailsEntity;
import com.clinivapps.entity.QuestionsEntity;
import com.clinivapps.entity.SectionEntity;
import com.clinivapps.entity.SiteUsersEntity;
import com.clinivapps.entity.SourceDocumentsEntity;
import com.clinivapps.entity.VisitEntity;
import com.clinivapps.model.CRFQuestionMedicationModel;
import com.clinivapps.model.CRFQuestionModel;
import com.clinivapps.model.CRFSectionModelN;
import com.clinivapps.model.CustomReportModel1;
import com.clinivapps.model.CustomReportModel2;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.Mail;
import com.clinivapps.model.PatientProfileModel;
import com.clinivapps.model.PatientStudyVisitModel;
import com.clinivapps.model.QuestionnaireStatusModel;
import com.clinivapps.model.SMS;
import com.clinivapps.model.SectionModel;
import com.clinivapps.model.SiteModelReportSummary;
import com.clinivapps.model.SiteReportModel;
import com.clinivapps.model.SiteReportSummaryDetails;
import com.clinivapps.model.SourceDocumentModel;
import com.clinivapps.model.StudyMobilePatientModel;
import com.clinivapps.model.StudyPatientModel;
import com.clinivapps.model.VisitQuestionModel;
import com.clinivapps.model.VisitSectionModel;
import com.clinivapps.model.ZoneReportFilterModel;
import com.clinivapps.model.ZoneReportModel;
import com.clinivapps.util.ClinIVProperty;
import com.clinivapps.util.FileUtil;
import com.clinivapps.util.OTPUtil;
import com.clinivapps.util.PasswordProtector;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.FontSelector;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfImportedPage;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.itextpdf.text.pdf.PdfWriter;

@Service("studyPatientsService")
@Transactional
public class StudyPatientsService {

	@Autowired
	StudyDAO studyDAO;

	@Autowired
	StudyDocumentsDAO ethicsDAO;

	@Autowired
	TrailSiteDAO trailSiteDAO;

	@Autowired
	StudyPatientsDAO studyPatientsDAO;

	@Autowired
	SectionDAO sectionDAO;

	@Autowired
	VisitDAO visitDAO;

	@Autowired
	QuestionDAO questionDAO;

	@Autowired
	UserDAO userDAO;

	@Autowired
	UserSecurityDAO userSecDAO;

	@Autowired
	CRFQuestionDAO crfQuestionDAO;

	@Autowired
	CRFSectionDAO crfSectionDAO;

	@Autowired
	PatientVisitDAO patientVisitDAO;

	@Autowired
	SourceDocumentDAO sourceDocumentDAO;

	@Autowired
	QueryDAO queryDAO;

	@Autowired
	SectionService sectionService;

	@Autowired
	EmailService emailService;

	@Autowired
	SMSService smsService;

	@Autowired
	SiteUserDAO siteUserDAO;

	@Autowired
	DisplayPictureDAO displayPictureDAO;

	@Autowired
	MasterDataService masterDataService;

	@Autowired
	QueryDetailsDAO queryDetailDAO;

	@Autowired
	CRFQuestionMedicationDAO crfMedicationDAO;

	@Autowired
	MyServiceBack myService;
	String language = "English";
	SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat dateYearFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	boolean vst24 = false;

	public List<StudyMobilePatientModel> findBySite(Integer trialSiteId) {
		List<StudyMobilePatientModel> patientsList = new ArrayList<StudyMobilePatientModel>();
		try {
			List<StudyPatientsEntity> entities = studyPatientsDAO.findBySite(trialSiteId);
			if (entities != null)
				for (StudyPatientsEntity e : entities) {
					StudyMobilePatientModel model = new StudyMobilePatientModel();
					model.setStatus(e.getStatus());
					model.setPatientId(e.getPatientId());
					model.setSystemPatId(e.getSystemPatId());
					model.setLanguage(e.getLanguage());
					model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));
					model.setInitials(e.getInitials());
					model.setCrfUrl(e.getFileUrl());
					if (e.getCompletedDate() != null)
						model.setCompletedDate(dateYearFormat.format(e.getCompletedDate()));
					if (e.getMedicationDate() != null)
						model.setMedicationDate(dateYearFormat.format(e.getMedicationDate()));
					patientsList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return patientsList;
	}

	public List<StudyMobilePatientModel> findByAll() {
		List<StudyMobilePatientModel> patientsList = new ArrayList<StudyMobilePatientModel>();
		try {
			List<StudyPatientsEntity> entities = studyPatientsDAO.findAll();
			if (entities != null)
				for (StudyPatientsEntity e : entities) {
					StudyMobilePatientModel model = new StudyMobilePatientModel();
					model.setInitials(e.getInitials());
					model.setSerialNumber(e.getSerialNumber());
					model.setSiteId(e.getTrailSiteId());
					model.setStatus(e.getStatus());
					model.setPatientId(e.getPatientId());
					model.setSystemPatId(e.getSystemPatId());
					model.setLanguage(e.getLanguage());
					model.setCrfUrl(e.getFileUrl());
					if (e.getRegisteredDate() != null)
						model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));
					if (e.getMedicationDate() != null)
						model.setMedicationDate(dateYearFormat.format(e.getMedicationDate()));
					TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(e.getTrailSiteId());
					model.setSiteId(siteEnt.getId());
					model.setSiteName(siteEnt.getSiteName() + " (" + siteEnt.getSiteCode() + ")");
					model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));

					if (e.getCompletedDate() != null)
						model.setCompletedDate(dateYearFormat.format(e.getCompletedDate()));

//					List<SourceDocumentsEntity> sourceDocumentsEntities = sourceDocumentDAO
//							.findByCategorypatient(e.getPatientId(), "History,");
//					if (sourceDocumentsEntities.size() > 0) {
//						model.setPresChecked("checked");
//					} else {
//						model.setPresChecked("unchecked");
//					}
//					List<SourceDocumentsEntity> sourceDocumentsEntitiesInv = sourceDocumentDAO
//							.findByCategorypatient(e.getPatientId(), "Investigation");
//					if (sourceDocumentsEntitiesInv.size() > 0) {
//						model.setInvChecked("checked");
//					} else {
//						model.setInvChecked("unchecked");
//					}
					patientsList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return patientsList;
	}

	public List<StudyMobilePatientModel> findBySite(Integer siteId, String status) {
		List<StudyMobilePatientModel> patientsList = new ArrayList<StudyMobilePatientModel>();
		try {
			List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
			if (status.equals("ALL")) {
				entities = studyPatientsDAO.findBySiteAndStatusWeb(siteId);
			} else {
				entities = studyPatientsDAO.findByStatusAndSiteId(status, siteId);
			}
			if (entities != null) {
				for (StudyPatientsEntity e : entities) {
					StudyMobilePatientModel model = new StudyMobilePatientModel();
					model.setSiteId(e.getTrailSiteId());
					model.setSystemPatId(e.getSystemPatId());
					model.setStatus(e.getStatus());
					model.setMobile(e.getMobile());
					model.setEmail(e.getEmail());
					model.setInitials(e.getInitials());
					model.setPatientId(e.getPatientId());
					model.setLanguage(e.getLanguage());
					model.setSerialNumber(e.getSerialNumber());
					model.setScrNumber(e.getScrNumber());
					model.setRandomNumber(e.getRandNumber());
					model.setCrfUrl(e.getFileUrl());
					model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));
					if (e.getCompletedDate() != null)
						model.setCompletedDate(dateYearFormat.format(e.getCompletedDate()));
					if (e.getMedicationDate() != null)
						model.setMedicationDate(dateYearFormat.format(e.getMedicationDate()));

					model.setLockStatus(e.getLockStatus());
					if (e.getCompletedDate() != null)
						model.setLockDate(dateYearFormat.format(e.getLockDate()));

					TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(e.getTrailSiteId());
					model.setSiteId(siteEnt.getId());
					model.setSiteName(siteEnt.getSiteName() + " (" + siteEnt.getSiteCode() + ")");
					patientsList.add(model);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return patientsList;
	}

	public List<StudyMobilePatientModel> findBySiteAndUser(Integer siteId, String status, Integer userId) {
		List<StudyMobilePatientModel> patientsList = new ArrayList<StudyMobilePatientModel>();
		try {
			List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
			if (status.equals("ALL")) {
				List<SiteUsersEntity> siteUsersEntities = siteUserDAO.findByUserId(userId);
				for (SiteUsersEntity siteUse : siteUsersEntities) {
					entities.addAll(studyPatientsDAO.findBySiteAndStatusWeb(siteUse.getSiteId()));
				}
			} else {
				entities = studyPatientsDAO.findByStatusAndSiteIdAndUserId(status, siteId, userId);
			}
			if (entities != null) {
				for (StudyPatientsEntity e : entities) {
					StudyMobilePatientModel model = new StudyMobilePatientModel();
					model.setInitials(e.getInitials());
					model.setSystemPatId(e.getSystemPatId());
					model.setSerialNumber(e.getSerialNumber());
					model.setSiteId(e.getTrailSiteId());
					model.setStatus(e.getStatus());
					model.setPatientId(e.getPatientId());
					model.setLanguage(e.getLanguage());
					model.setCrfUrl(e.getFileUrl());
					model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));
					if (e.getCompletedDate() != null)
						model.setCompletedDate(dateYearFormat.format(e.getCompletedDate()));
					if (e.getMedicationDate() != null)
						model.setMedicationDate(dateYearFormat.format(e.getMedicationDate()));
					model.setLockStatus(e.getLockStatus());
					if (e.getCompletedDate() != null)
						model.setLockDate(dateYearFormat.format(e.getLockDate()));

					model.setLockStatus(e.getLockStatus());
					if (e.getCompletedDate() != null)
						model.setLockDate(dateYearFormat.format(e.getLockDate()));

					TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(e.getTrailSiteId());
					model.setSiteId(siteEnt.getId());
					model.setSiteName(siteEnt.getSiteName() + " (" + siteEnt.getSiteCode() + ")");
					patientsList.add(model);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return patientsList;
	}

	public List<StudyPatientModel> findByStatus(String status) {
		List<StudyPatientModel> patientsList = new ArrayList<StudyPatientModel>();
		try {
			List<StudyPatientsEntity> entities = studyPatientsDAO.findByStatus(status);
			if (entities != null)
				for (StudyPatientsEntity e : entities) {
					StudyPatientModel model = new StudyPatientModel();
					model.setPatientId(e.getPatientId());
					model.setSystemPatId(e.getSystemPatId());
					model.setInitials(e.getInitials());
					model.setSerialNumber(e.getSerialNumber());
					model.setMobileNumber(e.getMobile());
					model.setEmail(e.getEmail());
					model.setTrailSiteId(e.getTrailSiteId());
					model.setLanguage(e.getLanguage());
					model.setStatus(e.getStatus());
					model.setCrfUrl(e.getFileUrl());
					model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));

					if (e.getCompletedDate() != null)
						model.setCompletedDate(dateYearFormat.format(e.getCompletedDate()));
					if (e.getMedicationDate() != null)
						model.setMedicationDate(dateYearFormat.format(e.getMedicationDate()));
					patientsList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return patientsList;
	}

	public StudyPatientModel findByPatientAndDoctor(StudyPatientModel studyPatientModel) {
		StudyPatientModel model = new StudyPatientModel();
		try {
			StudyPatientsEntity e = studyPatientsDAO.findByPatientAndSiteId(studyPatientModel.getTrailSiteId(),
					studyPatientModel.getMobileNumber());
			if (e.getEnrolledUserId() != null) {
				model.setPatientId(e.getPatientId());
				model.setSystemPatId(e.getSystemPatId());
				model.setInitials(e.getInitials());
				model.setSerialNumber(e.getSerialNumber());
				model.setTrailSiteId(e.getTrailSiteId());
				model.setStatus(e.getStatus());
				model.setEnrolledUserId(e.getEnrolledUserId());
				model.setMobileNumber(e.getMobile());
				model.setEmail(e.getEmail());
				model.setLanguage(e.getLanguage());
				model.setCrfUrl(e.getFileUrl());
				model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));

				if (e.getCompletedDate() != null)
					model.setCompletedDate(dateYearFormat.format(e.getCompletedDate()));
				if (e.getMedicationDate() != null)
					model.setMedicationDate(dateYearFormat.format(e.getMedicationDate()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public PatientProfileModel findByPatientId(String patientId) {
		PatientProfileModel model = new PatientProfileModel();
		try {
			StudyPatientsEntity e = studyPatientsDAO.findByPatientId(patientId);
			if (e.getEnrolledUserId() != null)
				model.setPatientId(e.getPatientId());
			model.setPatientId(e.getPatientId());
			model.setSystemPatId(e.getSystemPatId());
			model.setInitials(e.getInitials());
			model.setSerialNumber(e.getSerialNumber());
			model.setStatus(e.getStatus());
			model.setMobileNumber(e.getMobile());
			model.setEmail(e.getEmail());
			model.setLanguage(e.getLanguage());
			model.setCrfUrl(e.getFileUrl());
			model.setJoinedDate(dateFormat.format(e.getRegisteredDate()));
			if (e.getMedicationDate() != null)
				model.setMedicationDate(dateYearFormat.format(e.getMedicationDate()));
			if (e.getRandDate() != null)
				model.setRandDate(dateYearFormat.format(e.getRandDate()));
			model.setEnrolledUserId(e.getEnrolledUserId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public void createConsolidated() {
		masterDataService.createNewLog("Consolidated", 2, "", "", "", "", "");
		LogReportModel logModel = new LogReportModel();
		logModel.setActivity("NEW DOWNLOAD LOG - SYSTEM");
		logModel.setCreatedDate(Calendar.getInstance().getTime());
		logModel.setUserId(2);
		logModel.setDescription("Created New Download Log (Consolidated) By System");
		masterDataService.createLogReport(logModel);
	}

	public void sendVisitFollowup() {
		createConsolidated();
		try {
			List<StudyPatientsEntity> patients = studyPatientsDAO.findByStatus("ENROLLED");
			for (StudyPatientsEntity studyPatientsEntity : patients) {
				int difference = getDifferenceDays(studyPatientsEntity.getRegisteredDate(),
						Calendar.getInstance().getTime());
				System.out.print("P:" + studyPatientsEntity.getPatientId() + ": " + difference);
				if (difference < 116) {
					Calendar cal = Calendar.getInstance();
					cal.add(Calendar.DATE, -1);
					String fromDate = dateFormat.format(cal.getTime()) + " 00:00:01";
					String toDate = dateFormat.format(cal.getTime()) + " 11:59:59";

					List<CRFSectionsEntity> secEnt = crfSectionDAO.findBySectionAndPatientDate(21,
							studyPatientsEntity.getPatientId(), dateYearFormat.parse(fromDate),
							dateYearFormat.parse(toDate));
					System.out.print("Pat" + studyPatientsEntity.getPatientId() + ":" + secEnt.size() + "\n");
					if (secEnt.size() == 0) {
						Map<String, String> valueMap = new HashMap<String, String>();
						TrailSiteEntity site = trailSiteDAO.findBySiteId(studyPatientsEntity.getTrailSiteId());
						// UserEntity user =
						// userDAO.findByUserId(studyPatientsEntity.getEnrolledUserId());
						valueMap.put("SITE", String.valueOf(site.getSiteName()));
						valueMap.put("PATIENT", studyPatientsEntity.getSystemPatId());
						valueMap.put("SCREENING", studyPatientsEntity.getScrNumber());
						valueMap.put("RANDOM", studyPatientsEntity.getRandNumber());
						valueMap.put("REGDATE", dateYearFormat.format(studyPatientsEntity.getRegisteredDate()));
						valueMap.put("MISSED", dateFormat.format(cal.getTime()));
						sendVisitEmailFollowup(valueMap);
					}
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void sendVisitEmailFollowup(Map<String, String> valueMap) {
		Mail mail = new Mail();
		mail.setTemplateName("VISIT_ALERT");
		mail.setSubject("Cliniv - Dev Study - Missed Patient e-PRO Alert!!");
//		mail.setMailTo("deepali.r@vediclifesciences.com");
		mail.setMailTo("venkat@cliniv.in");
		mail.setMailCc("");
		mail.setMailBcc("info@cliniv.in");
		mail.setValueMap(valueMap);
		emailService.sendMailWithFile(mail);
	}

	public int getDifferenceDays(Date d1, Date d2) {
		int daysdiff = 0;
		long diff = d2.getTime() - d1.getTime();
		long diffDays = diff / (24 * 60 * 60 * 1000) + 1;
		daysdiff = (int) diffDays;
		return daysdiff;
	}

	public void getShortUrl(String linkNew, String alphaNumeric, String urlStr) {

		try {
			String encodedLongUrl = URLEncoder.encode(linkNew, "UTF-8");

			String requestBody = "url=" + encodedLongUrl + "&alias=" + alphaNumeric;
			URL obj = new URL(urlStr);
			HttpsURLConnection con = (HttpsURLConnection) obj.openConnection();
			con.setRequestMethod("POST");
			con.setRequestProperty("Accept", "application/json");
			con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
			con.setDoOutput(true);
			DataOutputStream wr = new DataOutputStream(con.getOutputStream());
			wr.writeBytes(requestBody);
			wr.flush();
			wr.close();

			BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
			String inputLine;
			StringBuffer response = new StringBuffer();

			while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			}
			in.close();

			System.out.println(response.toString());
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ProtocolException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public String enrollNewPatient(StudyPatientModel patientModel) throws IOException {
		String patId = "";
		String screenNumber = "";
		int patcount = studyPatientsDAO.findAll().size() + 1;
		TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(patientModel.getTrailSiteId());
		if (patcount < 10) {
			patId = siteEnt.getSiteCode() + "-00" + patcount;
			screenNumber = patientModel.getPatientId() + "-0" + patcount;
		} else if (patcount < 100 && patcount > 9) {
			patId = siteEnt.getSiteCode() + "-0" + patcount;
			screenNumber = patientModel.getPatientId() + "-" + patcount;
		} else if (patcount > 99) {
			patId = siteEnt.getSiteCode() + "-" + patcount;
			screenNumber = patientModel.getPatientId() + "-" + patcount;
		}
		try {
			StudyPatientsEntity patientEntity = new StudyPatientsEntity();
			patientEntity.setSystemPatId(patientModel.getPatientId() + "-" + patientModel.getSerialNumber());
			patientEntity.setRegisteredDate(Calendar.getInstance().getTime());
			patientEntity.setSerialNumber(patientModel.getSerialNumber());
			patientEntity.setStatus("ENROLLED");
			patientEntity.setInitials(patientModel.getInitials());
			patientEntity.setMobile(patientModel.getMobileNumber());
			patientEntity.setEmail(patientModel.getEmail());
			patientEntity.setPatientId(patId);
			patientEntity.setTrailSiteId(patientModel.getTrailSiteId());
			patientEntity.setEnrolledUserId(patientModel.getEnrolledUserId());
			patientEntity.setScrDate(Calendar.getInstance().getTime());
			patientEntity.setScrNumber(screenNumber);
			patientEntity.setRandNumber("None");
			patientModel.setPatientId(patientEntity.getPatientId());
			patientEntity.setLanguage(patientModel.getLanguage());
			studyPatientsDAO.persist(patientEntity);
			System.out.print("PatientId:" + patientEntity.getPatientId());

			List<VisitEntity> visitEntities = visitDAO.findAll();
			if (visitEntities != null) {
				for (VisitEntity e : visitEntities) {
					PatientVisitEntity visit = new PatientVisitEntity();
					visit.setStatus("OPEN");
					visit.setUserId(patientModel.getEnrolledUserId());
					visit.setPatientId(patientModel.getPatientId());
					visit.setApprovalStatus("OPEN");
					visit.setVisitId(e.getVisitId());
					visit.setCreatedDate(Calendar.getInstance().getTime());
					patientVisitDAO.persist(visit);
				}
			}
			if (!sectionService.submitQuestions(patientModel.getCrfQuestionModel(), patId).equals("Success")) {
				patId = "Was the subject enrolled for the study after providing informed consent? must be yes!";
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return patId;
	}

	public void createNewPatientCredentials(StudyPatientModel userModel, String password) {

		UserSecurityEntity securityEntity = new UserSecurityEntity();
		securityEntity.setStatus("Active");
		securityEntity.setLoginId(userModel.getMobileNumber());
		securityEntity.setPassword(PasswordProtector.encrypt(password));
		securityEntity.setCreatedDate(Calendar.getInstance().getTime());
		securityEntity.setType("PATIENT");
		securityEntity.setDevice("");
		UserEntity userEntity = new UserEntity();
		userEntity.setRole(12);
		userEntity.setSecurity(securityEntity);
		userEntity.setFullName(userModel.getInitials());
		userEntity.setEmailId(userModel.getEmail());
		userEntity.setMobileNo(userModel.getMobileNumber());
		DisplayPictureEntity displayPictureEntity = displayPictureDAO.findDPImage(1);
		userEntity.setDisplayPicture(displayPictureEntity);
		userEntity.setStatus("Active");
		userDAO.persist(userEntity);
	}

	public String updatePatient(StudyPatientModel patientModel) throws IOException {
		String patId = "";
		try {
			StudyPatientsEntity patientEntity = studyPatientsDAO.findByPatientId(patientModel.getPatientId());
			patientEntity.setStatus(patientModel.getStatus());
			patientEntity.setInitials(patientModel.getInitials());
			patientEntity.setMobile(patientModel.getMobileNumber());
			patientEntity.setEmail(patientModel.getEmail());
			patientEntity.setRemarks(patientModel.getRemarks());
//			patientEntity.setLanguage(pat);
			// patientEntity.setCompletedDate(Calendar.getInstance().getTime());
			studyPatientsDAO.merge(patientEntity);

			if (!patientEntity.getMobile().equals(patientModel.getMobileNumber())) {
				UserEntity userEntity = userDAO.findByMobileNoAndRole(patientModel.getMobileNumber(), 12);
				userEntity.setMobileNo(patientModel.getMobileNumber());
				userDAO.merge(userEntity);

				UserSecurityEntity security = userSecDAO.findByLoginId(patientModel.getMobileNumber());
				security.setLoginId(patientModel.getMobileNumber());
				userSecDAO.merge(security);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return patId;
	}

	public boolean updatePatientPhysicalExam(StudyPatientModel patModel) {
		boolean status = false;
		try {
			StudyPatientsEntity entity = studyPatientsDAO.findByPatientId(patModel.getPatientId());
			if (entity.getEnrolledUserId() != null) {
				status = approvePatientData(patModel);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public boolean approvePatientVisit(PatientStudyVisitModel patModel) {
		boolean status = false;
		try {
			PatientVisitEntity visitEnt = patientVisitDAO.findByPatientAndVisitId(patModel.getPatientId(),
					patModel.getVisitId());
			visitEnt.setApprovalStatus("APPROVED");
			patientVisitDAO.merge(visitEnt);
			status = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public boolean approvePatientData(StudyPatientModel patModel) {
		boolean status = false;
		try {
			StudyPatientsEntity entity = studyPatientsDAO.findByPatientId(patModel.getPatientId());
			if (entity.getEnrolledUserId() != null) {
				entity.setStatus(patModel.getStatus());
				studyPatientsDAO.merge(entity);
				status = true;
				List<PatientVisitEntity> visitEntities = patientVisitDAO.findByPatientId(patModel.getPatientId());
				if (visitEntities != null) {
					for (PatientVisitEntity e : visitEntities) {
						e.setStatus("APPROVED");
						patientVisitDAO.merge(e);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public List<PatientStudyVisitModel> findVisitDataByPatient(String patientId) {
		List<PatientStudyVisitModel> models = new ArrayList<PatientStudyVisitModel>();
		try {
			List<PatientVisitEntity> crfEntity = patientVisitDAO.findByPatientId(patientId);
			for (PatientVisitEntity e : crfEntity) {
				PatientStudyVisitModel model = new PatientStudyVisitModel();
				StudyPatientsEntity studyPat = studyPatientsDAO.findByPatientId(patientId);
				model.setSystemPatId(studyPat.getSystemPatId());
				model.setPatientId(e.getPatientId());
				model.setUserStatus(e.getStatus());
				model.setDoctorStatus(e.getApprovalStatus());
				model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
				model.setCategoryId(e.getCrfId());
				if (e.getVisitId() < 1000) {
					VisitEntity visitEntity = visitDAO.findByVisitId(e.getVisitId());
					model.setVisitName(visitEntity.getTitle());
					model.setVisitType(visitEntity.getDescription());
					model.setVisitId(e.getVisitId());
					model.setFromDay(visitEntity.getFromDay());
					model.setToDay(visitEntity.getToDay());
					if (visitEntity.getVisitId() == 1) {
						Date date1N = studyPat.getRegisteredDate();
						Calendar fromCalendar = Calendar.getInstance();
						fromCalendar.setTime(date1N);
						fromCalendar.add(Calendar.DATE, 0);
						String fromDateStr = dateFormat.format(fromCalendar.getTime());
						Calendar toCalendar = Calendar.getInstance();
						toCalendar.setTime(date1N);
						toCalendar.add(Calendar.DATE, 0);
						String toDateStr = dateFormat.format(toCalendar.getTime());
						model.setFromDateStr(fromDateStr);
						model.setToDateStr(toDateStr);

					} else {
						Integer vstId = visitEntity.getVisitId() - 1;
						if (visitEntity.getVisitId() < 29) {
							Integer fromDays = (vstId * 7) - 3;
							Integer toDays = (vstId * 7) + 3;
							Date date1N = studyPat.getRegisteredDate();
							Calendar fromCalendar = Calendar.getInstance();
							fromCalendar.setTime(date1N);
							fromCalendar.add(Calendar.DATE, fromDays);
							String fromDateStr = dateFormat.format(fromCalendar.getTime());
							Calendar toCalendar = Calendar.getInstance();
							toCalendar.setTime(date1N);
							toCalendar.add(Calendar.DATE, toDays);
							String toDateStr = dateFormat.format(toCalendar.getTime());
							model.setFromDateStr(fromDateStr);
							model.setToDateStr(toDateStr);
						}
					}
				} else {
					model.setVisitName("Unscheduled Visit (" + dateFormat.format(e.getCreatedDate()) + ")");
					model.setVisitType("Unscheduled Visit");
					model.setFromDay(0);
					model.setToDay(0);
					model.setVisitId(e.getVisitId());
					Date date1N = studyPat.getRegisteredDate();
					Calendar fromCalendar = Calendar.getInstance();
					fromCalendar.setTime(date1N);
					fromCalendar.add(Calendar.DATE, 0);
					String fromDateStr = dateFormat.format(fromCalendar.getTime());
					Calendar toCalendar = Calendar.getInstance();
					toCalendar.setTime(date1N);
					toCalendar.add(Calendar.DATE, 280);
					String toDateStr = dateFormat.format(toCalendar.getTime());
					model.setFromDateStr(fromDateStr);
					model.setToDateStr(toDateStr);
				}
				models.add(model);
//				updateVisitStatus(models, model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<PatientStudyVisitModel> updateVisitStatus(List<PatientStudyVisitModel> models,
			PatientStudyVisitModel sinModel) {
		if (sinModel.getVisitId() == 1 || sinModel.getVisitId() == 2) {
			models.add(sinModel);
		}
		if (sinModel.getVisitId() == 3 || sinModel.getVisitId() == 4) {
			Integer preVisitId = sinModel.getVisitId() - 1;
			List<CRFSectionsEntity> crfSect = crfSectionDAO.findByVisitSectionAndPatient(preVisitId, 5,
					sinModel.getPatientId());
			if (crfSect.size() > 0) {
				List<CRFQuestionsEntity> crfQuestionsEntities = crfQuestionDAO
						.findByCategoryId(crfSect.get(0).getSectionId());
				if (crfQuestionsEntities.size() > 0) {
					if (crfQuestionsEntities.get(0).getAnswer().equals("Yes")) {
						models.add(sinModel);
					}
				}
			}
			List<CRFSectionsEntity> crfSectN = crfSectionDAO.findByVisitSectionAndPatient(sinModel.getVisitId(), 51,
					sinModel.getPatientId());
			if (crfSectN.size() > 0) {
//				System.out.print("DataV:" + vst24 + ":" + sinModel.getVisitId() + "\n");
				List<CRFQuestionsEntity> crfQuestionsEntities = crfQuestionDAO
						.findByCategoryId(crfSectN.get(0).getSectionId());
				if (crfQuestionsEntities.size() > 0) {
					if (crfQuestionsEntities.get(3).getAnswer().equals("Yes")
							&& crfQuestionsEntities.get(4).getAnswer().equals("Yes")) {
						vst24 = true;
					}
				}
			}
		}
		if (sinModel.getVisitId() > 4 && sinModel.getVisitId() < 25) {
			Integer preVisitId = sinModel.getVisitId() - 1;
			List<CRFSectionsEntity> crfSect = crfSectionDAO.findByVisitSectionAndPatient(preVisitId, 51,
					sinModel.getPatientId());
			if (crfSect.size() > 0) {
//				System.out.print("DataVC:" + vst24 + ":" + sinModel.getVisitId() + "\n");
				List<CRFQuestionsEntity> crfQuestionsEntities = crfQuestionDAO
						.findByCategoryId(crfSect.get(0).getSectionId());
				if (crfQuestionsEntities.size() > 0) {
					if (crfQuestionsEntities.get(3).getAnswer().equals("No")
							|| crfQuestionsEntities.get(4).getAnswer().equals("No")) {
						models.add(sinModel);
					} else if (crfQuestionsEntities.get(3).getAnswer().equals("Yes")
							&& crfQuestionsEntities.get(4).getAnswer().equals("Yes")) {
						vst24 = true;
					}
				}
			}
		}
//		System.out.print("Data:" + vst24 + ":" + sinModel.getVisitId() + "\n");
		if (vst24 == true && sinModel.getVisitId() == 25) {
			models.add(sinModel);
		}
		if (sinModel.getVisitId() == 26) {
			models.add(sinModel);
		}
		if (sinModel.getVisitId() == 27 || sinModel.getVisitId() == 28) {
			models.add(sinModel);
		}
		if (sinModel.getVisitId() > 4 && sinModel.getVisitId() < 25) {
			models.add(sinModel);
		}
		return models;
	}

	public VisitSectionModel findVisitsByPatientAndSection(Integer sectionId, String patientId, Integer visitId) {
		VisitSectionModel model = new VisitSectionModel();
		try {
			String answer444 = "";
			String answer154 = "";
			String answer155 = "";
			CRFSectionsEntity sectionEntity = new CRFSectionsEntity();
			if (visitId == 0) {
				sectionEntity = crfSectionDAO.findBySectionAndPatient(sectionId, patientId).get(0);
			} else {
				sectionEntity = crfSectionDAO.findByVisitSectionAndPatient(visitId, sectionId, patientId).get(0);
			}
			model.setUserId(sectionEntity.getUserId());
			model.setSectionId(sectionEntity.getSectionId());
			System.out.print("Data:" + model.getSectionId());
			model.setLockStatus(sectionEntity.getDataLock());
			List<VisitQuestionModel> questionmodels = new ArrayList<VisitQuestionModel>();
			List<QuestionsEntity> questions = questionDAO.findBySectionId(sectionEntity.getStudySectionId());
			if (questions != null) {
				for (QuestionsEntity question : questions) {
					VisitQuestionModel questionModel = new VisitQuestionModel();
					questionModel.setQuestionId(question.getQuestionId());
					questionModel.setQuestionTitle(question.getQuestionTitle());
					questionModel.setQuestionType(question.getQuestionType());
					questionModel.setOptions(question.getOptions());
					questionModel.setRequired(question.getRequired());
					questionModel.setLength(question.getLength());
					questionModel.setQuestionComments(question.getQuestionComments());
					questionModel.setSectionId(question.getSectionId());
					BeanUtils.copyProperties(question, model);
					CRFQuestionsEntity crfQuestionsEntity = crfQuestionDAO.findBySectionQuestionAndCategory(patientId,
							question.getQuestionId(), sectionEntity.getSectionId());
					questionModel.setAnswer(crfQuestionsEntity.getAnswer());
					questionModel.setRemarks(crfQuestionsEntity.getRemarks());
					questionModel.setVisibleOptions(question.getVisibleOptions());
					questionModel.setHeaderTitle(question.getHeaderTitle());
					questionModel.setHeaderTitleMarathi(questionModel.getHeaderTitleMarathi());
					questionModel.setHeader(question.getHeader());
					questionModel.setVisibility(question.getVisibility());
					questionModel.setRequiredOptions(question.getReqOptions());
					questionModel.setPosition(question.getPosition());
					questionModel.setNoteText(question.getNoteText());
					List<QueriesEntity> queryEnts = queryDAO.findByPatientVisitQuestionId(sectionEntity.getSectionId(),
							question.getQuestionId(), patientId, "CLOSED");
					if (queryEnts.size() > 0) {
						questionModel.setQueryId(queryEnts.get(0).getId());
						List<QueryDetailsEntity> queryDetails = queryDetailDAO.findByQueryId(queryEnts.get(0).getId());
						questionModel.setQuery(queryDetails.get(0).getComments());
						questionModel.setQueryStatus(queryEnts.get(0).getStatus());
					} else {
						questionModel.setQueryId(0);
						questionModel.setQuery("");
						questionModel.setQueryStatus("");
					}
					if (question.getSectionId() == 7) {
						if (question.getQuestionId() == 61 && crfQuestionsEntity.getAnswer().equals("Yes")) {
							List<CRFQuestionsMedicationEntity> crfQuestions = crfMedicationDAO.findByCategoryAndPatient(
									"MED7", crfQuestionsEntity.getPatientId(), crfQuestionsEntity.getCategoryId());
							List<CRFQuestionMedicationModel> medModels = new ArrayList<>();
							for (CRFQuestionsMedicationEntity medicationEnt : crfQuestions) {
								CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
								medModel.setId(medicationEnt.getId());
								medModel.setPatientId(medicationEnt.getPatientId());
								medModel.setUserId(medicationEnt.getUserId());
								medModel.setCategory("MED7");
								medModel.setMedical(medicationEnt.getMedical());
								medModel.setDisease(medicationEnt.getDisease());
								medModel.setHisStatus(medicationEnt.getHisStatus());
								medModel.setCategoryId(medicationEnt.getCategoryId());
								if (medicationEnt.getStartDate() != null) {
									medModel.setStartDate(medicationEnt.getStartDate());
								}
								if (medicationEnt.getStopDate() != null) {
									medModel.setStopDate(medicationEnt.getStopDate());
								}
								medModels.add(medModel);
							}
							questionModel.setMedication(medModels);
						}
					}
					if (question.getSectionId() == 8) {
						if (question.getQuestionId() == 310 && "Yes".equals(crfQuestionsEntity.getAnswer())) {
							List<CRFQuestionsMedicationEntity> crfQuestions = crfMedicationDAO.findByCategoryAndPatient(
									"TAB1", crfQuestionsEntity.getPatientId(), crfQuestionsEntity.getCategoryId());
							List<CRFQuestionMedicationModel> medModels = new ArrayList<>();
							for (CRFQuestionsMedicationEntity medicationEnt : crfQuestions) {
								CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
								medModel.setId(medicationEnt.getId());
								medModel.setPatientId(medicationEnt.getPatientId());
								medModel.setUserId(medicationEnt.getUserId());
								medModel.setCategory("TAB1");
								medModel.setLocation(medicationEnt.getLocationDFU());
								medModel.setWagner(medicationEnt.getWagner());
								medModel.setLevel(medicationEnt.getLevel());
								medModel.setFoot(medicationEnt.getFoot());
								medModel.setCategoryId(medicationEnt.getCategoryId());
								medModels.add(medModel);
							}
							questionModel.setMedication(medModels);
						}
						if (question.getQuestionId() == 72 && "Yes".equals(crfQuestionsEntity.getAnswer())) {
							List<CRFQuestionsMedicationEntity> crfQuestions = crfMedicationDAO.findByCategoryAndPatient(
									"TAB2", crfQuestionsEntity.getPatientId(), crfQuestionsEntity.getCategoryId());
							List<CRFQuestionMedicationModel> medModels = new ArrayList<>();
							for (CRFQuestionsMedicationEntity medicationEnt : crfQuestions) {
								CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
								medModel.setId(medicationEnt.getId());
								medModel.setPatientId(medicationEnt.getPatientId());
								medModel.setUserId(medicationEnt.getUserId());
								medModel.setCategory("TAB2");
								medModel.setCategoryId(medicationEnt.getCategoryId());
								medModel.setFoot(medicationEnt.getFoot());
								if (medicationEnt.getStartDate() != null) {
									medModel.setStartDate(medicationEnt.getStartDate());
								}
								if (medicationEnt.getStopDate() != null) {
									medModel.setStopDate(medicationEnt.getStopDate());
								}
								medModels.add(medModel);
							}
							questionModel.setMedication(medModels);
						}

						if (question.getQuestionId() == 74 && "Yes".equals(crfQuestionsEntity.getAnswer())) {
							List<CRFQuestionsMedicationEntity> crfQuestions = crfMedicationDAO.findByCategoryAndPatient(
									"TAB4", crfQuestionsEntity.getPatientId(), crfQuestionsEntity.getCategoryId());
							List<CRFQuestionMedicationModel> medModels = new ArrayList<>();
							for (CRFQuestionsMedicationEntity medicationEnt : crfQuestions) {
								CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
								medModel.setId(medicationEnt.getId());
								medModel.setPatientId(medicationEnt.getPatientId());
								medModel.setUserId(medicationEnt.getUserId());
								medModel.setCategory("TAB4");
								medModel.setCategoryId(medicationEnt.getCategoryId());
								medModel.setFoot(medicationEnt.getFoot());
								medModel.setLevel(medicationEnt.getLevel());
								medModels.add(medModel);
							}
							questionModel.setMedication(medModels);
						}
					}
					if (question.getSectionId() == 10) {
						if (question.getQuestionId() == 413 && "Confirmed".equals(crfQuestionsEntity.getAnswer())) {
							List<CRFQuestionsMedicationEntity> crfQuestions = crfMedicationDAO.findByCategoryAndPatient(
									"TAB9", crfQuestionsEntity.getPatientId(), crfQuestionsEntity.getCategoryId());
							List<CRFQuestionMedicationModel> medModels = new ArrayList<>();
							for (CRFQuestionsMedicationEntity medicationEnt : crfQuestions) {
								CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
								medModel.setId(medicationEnt.getId());
								medModel.setPatientId(medicationEnt.getPatientId());
								medModel.setUserId(medicationEnt.getUserId());
								medModel.setCategory("TAB9");
								medModel.setTest(medicationEnt.getTestName());
								medModel.setResult(medicationEnt.getResult());
								medModel.setUnit(medicationEnt.getUnit());
								medModel.setCategoryId(medicationEnt.getCategoryId());
								medModels.add(medModel);
							}
							questionModel.setMedication(medModels);
						}
					}
//					if (question.getSectionId() == 18) {
//						if (question.getQuestionId() == 125 && crfQuestionsEntity.getAnswer().equals("Yes")) {
//							List<CRFQuestionsMedicationEntity> crfQuestions = crfMedicationDAO.findByCategoryAndPatient(
//									"TAB5", crfQuestionsEntity.getPatientId(), crfQuestionsEntity.getCategoryId());
//							List<CRFQuestionMedicationModel> medModels = new ArrayList<>();
//							for (CRFQuestionsMedicationEntity medicationEnt : crfQuestions) {
//								CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
//								medModel.setId(medicationEnt.getId());
//								medModel.setPatientId(medicationEnt.getPatientId());
//								medModel.setUserId(medicationEnt.getUserId());
//								medModel.setCategory("TAB5");
//								medModel.setTest(medicationEnt.getTestName());
//								medModel.setResult(medicationEnt.getResult());
//								medModel.setUnit(medicationEnt.getUnit());
//								medModel.setRange(medicationEnt.getNormal());
//								medModel.setClinical(medicationEnt.getClinical());
//								medModel.setCategoryId(medicationEnt.getCategoryId());
//								medModels.add(medModel);
//							}
//							questionModel.setMedication(medModels);
//
//							List<CRFQuestionsMedicationEntity> crfQuestions6 = crfMedicationDAO
//									.findByCategoryAndPatient("TAB6", crfQuestionsEntity.getPatientId(),
//											crfQuestionsEntity.getCategoryId());
//							List<CRFQuestionMedicationModel> medModels6 = new ArrayList<>();
//							for (CRFQuestionsMedicationEntity medicationEnt : crfQuestions6) {
//								CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
//								medModel.setId(medicationEnt.getId());
//								medModel.setPatientId(medicationEnt.getPatientId());
//								medModel.setUserId(medicationEnt.getUserId());
//								medModel.setCategory("TAB6");
//								medModel.setTest(medicationEnt.getTestName());
//								medModel.setResult(medicationEnt.getResult());
//								medModel.setUnit(medicationEnt.getUnit());
//								medModel.setRange(medicationEnt.getNormal());
//								medModel.setClinical(medicationEnt.getClinical());
//								medModel.setCategoryId(medicationEnt.getCategoryId());
//								medModels6.add(medModel);
//							}
//							questionModel.setMedication2(medModels6);
//
//							List<CRFQuestionsMedicationEntity> crfQuestions7 = crfMedicationDAO
//									.findByCategoryAndPatient("TAB7", crfQuestionsEntity.getPatientId(),
//											crfQuestionsEntity.getCategoryId());
//							List<CRFQuestionMedicationModel> medModels7 = new ArrayList<>();
//							for (CRFQuestionsMedicationEntity medicationEnt : crfQuestions7) {
//								CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
//								medModel.setId(medicationEnt.getId());
//								medModel.setPatientId(medicationEnt.getPatientId());
//								medModel.setUserId(medicationEnt.getUserId());
//								medModel.setCategory("TAB7");
//								medModel.setTest(medicationEnt.getTestName());
//								medModel.setResult(medicationEnt.getResult());
//								medModel.setUnit(medicationEnt.getUnit());
//								medModel.setRange(medicationEnt.getNormal());
//								medModel.setClinical(medicationEnt.getClinical());
//								medModel.setCategoryId(medicationEnt.getCategoryId());
//								medModels7.add(medModel);
//							}
//							questionModel.setMedication3(medModels7);
//						}
//					}

					if (question.getQuestionId() == 153) {
						questionModel.setAnswer(answer444);
					}
					if (question.getQuestionId() == 154) {
						questionModel.setAnswer(answer154);
					}
					if (question.getQuestionId() == 155) {
						questionModel.setAnswer(answer155);
					}
					if (question.getSectionId() == 41) {
						List<CRFQuestionsEntity> crfQuests = crfQuestionDAO.findByQuestionAndPatient(444, patientId);
						if (crfQuests.size() > 0) {
							if (crfQuests.get(0).getAnswer() != null) {
								answer444 = crfQuests.get(0).getAnswer();
							}
						}
						if (question.getQuestionId() == 186) {
							questionModel.setSupportAns(answer444);
						}
					}
					questionmodels.add(questionModel);
				}
				updateVisibility(questionmodels);
			}
			model.setQuestions(questionmodels);
			model.setSectionId(sectionEntity.getSectionId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public List<VisitQuestionModel> updateVisibility(List<VisitQuestionModel> questionmodels) {
		if (questionmodels.get(0).getSectionId() == 1) {
			if (questionmodels.get(0).getAnswer().equals("Yes")) {
				questionmodels.get(1).setVisibility("VISIBLE");
				questionmodels.get(3).setVisibility("VISIBLE");
				questionmodels.get(4).setVisibility("VISIBLE");
			} else {
				questionmodels.get(2).setVisibility("VISIBLE");
			}
		}
		if (questionmodels.get(0).getSectionId() == 2) {
			if (questionmodels.get(0).getAnswer().equals("Confirmed")) {
				questionmodels.get(1).setVisibility("VISIBLE");
				if (questionmodels.get(1).getAnswer().equals("Yes")) {
					String[] dataArr = questionmodels.get(1).getVisibleOptions().split(",");
					for (int i = 0; i < dataArr.length; i++) {
						questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
					}
				}
			}
		}
//		if (questionmodels.get(0).getSectionId() == 3) {
//			if (questionmodels.get(37).getAnswer().equals("Yes")) {
//				questionmodels.get(38).setVisibility("VISIBLE");
//			}
//			if (questionmodels.get(37).getAnswer().equals("No")) {
//				questionmodels.get(39).setVisibility("VISIBLE");
//			}
//		}
		if (questionmodels.get(0).getSectionId() == 4) {
			if (questionmodels.get(0).getAnswer().equals("Yes")) {
				questionmodels.get(1).setVisibility("VISIBLE");
				questionmodels.get(2).setVisibility("VISIBLE");
				questionmodels.get(4).setVisibility("VISIBLE");
				questionmodels.get(5).setVisibility("VISIBLE");
				if (questionmodels.get(2).getAnswer().equals("Yes")) {
					questionmodels.get(3).setVisibility("VISIBLE");
				}
			}

		}
//		if (questionmodels.get(0).getSectionId() == 5) {
//			if (questionmodels.get(0).getAnswer().contains("No")) {
//				questionmodels.get(1).setVisibility("VISIBLE");
//			}
//		}
		if (questionmodels.get(0).getSectionId() == 6) {
			if (questionmodels.get(3).getAnswer().contains("Other")) {
				questionmodels.get(4).setVisibility("VISIBLE");
			}
			if (questionmodels.get(7).getAnswer().contains("Yes")) {
				questionmodels.get(8).setVisibility("VISIBLE");
				questionmodels.get(9).setVisibility("VISIBLE");
			}
		}
		if (questionmodels.get(0).getSectionId() == 8) {
			if (questionmodels.get(0).getAnswer() != null 
			        && !questionmodels.get(0).getAnswer().trim().isEmpty()) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if (questionmodels.get(5).getAnswer().length() > 0) {
					questionmodels.get(6).setVisibility("VISIBLE");
				}
			}
		}

		if (questionmodels.get(0).getSectionId() == 10) {
			if (questionmodels.get(0).getAnswer().contains("Confirmed")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if (questionmodels.get(2).getAnswer().contains("Confirmed")) {
					questionmodels.get(3).setVisibility("VISIBLE");
					if (questionmodels.get(3).getAnswer().contains("Abnormal")) {
						questionmodels.get(4).setVisibility("VISIBLE");
					}
				}
				if (questionmodels.get(5).getAnswer().contains("Confirmed")) {
					questionmodels.get(6).setVisibility("VISIBLE");
					if (questionmodels.get(6).getAnswer().contains("Abnormal")) {
						questionmodels.get(7).setVisibility("VISIBLE");
					}
				}
				if (questionmodels.get(8).getAnswer().contains("Confirmed")) {
					questionmodels.get(9).setVisibility("VISIBLE");
					if (questionmodels.get(9).getAnswer().contains("Abnormal")) {
						questionmodels.get(10).setVisibility("VISIBLE");
					}
				}
				if (questionmodels.get(11).getAnswer().contains("Confirmed")) {
					questionmodels.get(12).setVisibility("VISIBLE");
					if (questionmodels.get(12).getAnswer().contains("Abnormal")) {
						questionmodels.get(13).setVisibility("VISIBLE");
					}
				}
				if (questionmodels.get(14).getAnswer().contains("Confirmed")) {
					questionmodels.get(15).setVisibility("VISIBLE");
					if (questionmodels.get(15).getAnswer().contains("Abnormal")) {
						questionmodels.get(16).setVisibility("VISIBLE");
					}
				}
				if (questionmodels.get(17).getAnswer().contains("Confirmed")) {
					questionmodels.get(18).setVisibility("VISIBLE");
					if (questionmodels.get(18).getAnswer().contains("Abnormal")) {
						questionmodels.get(19).setVisibility("VISIBLE");
					}
				}
				if (questionmodels.get(20).getAnswer().contains("Confirmed")) {
					questionmodels.get(21).setVisibility("VISIBLE");
					if (questionmodels.get(21).getAnswer().contains("Abnormal")) {
						questionmodels.get(22).setVisibility("VISIBLE");
					}
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 11 || questionmodels.get(0).getSectionId() == 18) {
			if (questionmodels.get(0).getAnswer().contains("Yes")
					|| questionmodels.get(0).getAnswer().contains("Confirmed")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
			}
		}

//		if (questionmodels.get(0).getSectionId() == 18) {
//			if (questionmodels.get(0).getAnswer().contains("Yes")) {
//				questionmodels.get(1).setVisibility("VISIBLE");
//				questionmodels.get(2).setVisibility("VISIBLE");
//			}
//			if (questionmodels.get(0).getAnswer().contains("No")) {
//				questionmodels.get(3).setVisibility("VISIBLE");
//			}
//		}

		if (questionmodels.get(0).getSectionId() == 12 || questionmodels.get(0).getSectionId() == 13 || questionmodels.get(0).getSectionId() == 14
				|| questionmodels.get(0).getSectionId() == 15 || questionmodels.get(0).getSectionId() == 16
				|| questionmodels.get(0).getSectionId() == 17 || questionmodels.get(0).getSectionId() == 19
				|| questionmodels.get(0).getSectionId() == 25
				|| questionmodels.get(0).getSectionId() == 43 || questionmodels.get(0).getSectionId() == 51
				|| questionmodels.get(0).getSectionId() == 34 || questionmodels.get(0).getSectionId() == 24
				|| questionmodels.get(0).getSectionId() == 32 || questionmodels.get(0).getSectionId() == 41
				|| questionmodels.get(0).getSectionId() == 55) {
			if (questionmodels.get(0).getAnswer().contains("Confirmed")) {
				if (questionmodels.get(0).getVisibleOptions().contains(",")) {
					String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
					for (int i = 0; i < dataArr.length; i++) {
						questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
					}
				} else {
					questionmodels.get(Integer.parseInt(questionmodels.get(0).getVisibleOptions()))
							.setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 20
				|| questionmodels.get(0).getSectionId() == 31 
				|| questionmodels.get(0).getSectionId() == 30) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				if (questionmodels.get(0).getVisibleOptions().contains(",")) {
					String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
					for (int i = 0; i < dataArr.length; i++) {
						questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
					}
				} else {
					questionmodels.get(Integer.parseInt(questionmodels.get(0).getVisibleOptions()))
							.setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 25) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				if (questionmodels.get(0).getVisibleOptions().contains(",")) {
					String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
					for (int i = 0; i < dataArr.length; i++) {
						questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
					}
				} else {
					questionmodels.get(Integer.parseInt(questionmodels.get(0).getVisibleOptions()))
							.setVisibility("VISIBLE");
				}
				if (questionmodels.get(5).getAnswer().contains("No Exudate")) {
					questionmodels.get(6).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 56) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if (questionmodels.get(2).getAnswer().contains("Yes")) {
					questionmodels.get(3).setVisibility("VISIBLE");
				}
			}
		}

		if (questionmodels.get(0).getSectionId() == 21) {
			if (questionmodels.get(0).getAnswer().contains("Confirmed")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				
			}
			if (questionmodels.get(0).getAnswer().contains("No")) {
				questionmodels.get(2).setVisibility("VISIBLE");
			}
		}
		if (questionmodels.get(0).getSectionId() == 22) {
			if (questionmodels.get(0).getAnswer().contains("Confirmed")) {
				questionmodels.get(1).setVisibility("VISIBLE");
				questionmodels.get(2).setVisibility("VISIBLE");
				questionmodels.get(3).setVisibility("VISIBLE");
				if (questionmodels.get(3).getAnswer().contains("Other")) {
					questionmodels.get(4).setVisibility("VISIBLE");
				}
			}
			if (questionmodels.get(5).getAnswer().contains("Confirmed")) {
				questionmodels.get(6).setVisibility("VISIBLE");
				questionmodels.get(7).setVisibility("VISIBLE");
				questionmodels.get(8).setVisibility("VISIBLE");
				if (questionmodels.get(8).getAnswer().contains("Other")) {
					questionmodels.get(9).setVisibility("VISIBLE");
				}
			}
		}

		if (questionmodels.get(0).getSectionId() == 27) {
			if (questionmodels.get(0).getAnswer().contains("Completed")) {
				questionmodels.get(2).setVisibility("VISIBLE");
				questionmodels.get(3).setVisibility("VISIBLE");
				questionmodels.get(4).setVisibility("VISIBLE");
				questionmodels.get(5).setVisibility("VISIBLE");
			}
			if (!questionmodels.get(0).getAnswer().contains("Completed")) {
				questionmodels.get(1).setVisibility("VISIBLE");
			}
		}

//		if (questionmodels.get(0).getSectionId() == 5) {
//			if (questionmodels.get(0).getAnswer().contains("No")) {
//				questionmodels.get(1).setVisibility("VISIBLE");
//			}
//		}
//		if (questionmodels.get(0).getSectionId() == 29) {
//			if (questionmodels.get(0).getAnswer().contains("Yes")) {
//				questionmodels.get(1).setVisibility("VISIBLE");
//				questionmodels.get(2).setVisibility("VISIBLE");
//			}
//			if (questionmodels.get(2).getAnswer().contains("No")) {
//				questionmodels.get(3).setVisibility("VISIBLE");
//			}
//		}

		if (questionmodels.get(0).getSectionId() == 35) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
			}
			
			if (questionmodels.get(4).getAnswer() != null
					&& questionmodels.get(4).getAnswer().contains("Recovered or resolved")) {
				questionmodels.get(6).setVisibility("VISIBLE");
			}
			if (questionmodels.get(4).getAnswer() != null
					&& questionmodels.get(4).getAnswer().contains("Recovered or resolved with sequelae")) {
				questionmodels.get(5).setVisibility("VISIBLE");
				questionmodels.get(6).setVisibility("VISIBLE");
			}
			
		}
		if (questionmodels.get(0).getSectionId() == 36) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				questionmodels.get(1).setVisibility("VISIBLE");
				questionmodels.get(2).setVisibility("VISIBLE");
				questionmodels.get(3).setVisibility("VISIBLE");
				questionmodels.get(5).setVisibility("VISIBLE");
			}
			if (questionmodels.get(3).getAnswer() != null && questionmodels.get(3).getAnswer().contains("No")) {
				questionmodels.get(4).setVisibility("VISIBLE");
			}
			if (questionmodels.get(5).getAnswer() != null
					&& questionmodels.get(5).getAnswer().contains("Adverse Event (AE)")) {
				questionmodels.get(6).setVisibility("VISIBLE");
			}
			if (questionmodels.get(5).getAnswer() != null
					&& questionmodels.get(5).getAnswer().contains("Medical History")) {
				questionmodels.get(7).setVisibility("VISIBLE");
			}			
		}
		if (questionmodels.get(0).getSectionId() == 37) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				questionmodels.get(1).setVisibility("VISIBLE");
				questionmodels.get(2).setVisibility("VISIBLE");
				questionmodels.get(3).setVisibility("VISIBLE");
				questionmodels.get(5).setVisibility("VISIBLE");
				questionmodels.get(6).setVisibility("VISIBLE");
				questionmodels.get(8).setVisibility("VISIBLE");
				questionmodels.get(10).setVisibility("VISIBLE");
				questionmodels.get(12).setVisibility("VISIBLE");
				questionmodels.get(14).setVisibility("VISIBLE");
			}
			if (questionmodels.get(3).getAnswer() != null && questionmodels.get(3).getAnswer().contains("No")) {
				questionmodels.get(4).setVisibility("VISIBLE");
			}
			if (questionmodels.get(6).getAnswer() != null && questionmodels.get(6).getAnswer().contains("Other")) {
				questionmodels.get(7).setVisibility("VISIBLE");
			}
			if (questionmodels.get(8).getAnswer() != null && questionmodels.get(8).getAnswer().contains("Other")) {
				questionmodels.get(9).setVisibility("VISIBLE");
			}
			if (questionmodels.get(10).getAnswer() != null && questionmodels.get(10).getAnswer().contains("Other")) {
				questionmodels.get(11).setVisibility("VISIBLE");
			}
			if (questionmodels.get(12).getAnswer() != null && questionmodels.get(12).getAnswer().contains("Other")) {
				questionmodels.get(13).setVisibility("VISIBLE");
			}
			if (questionmodels.get(14).getAnswer() != null
					&& questionmodels.get(14).getAnswer().contains("Adverse Event (AE)")) {
				questionmodels.get(15).setVisibility("VISIBLE");
			}
			if (questionmodels.get(14).getAnswer() != null
					&& questionmodels.get(14).getAnswer().contains("Medical History")) {
				questionmodels.get(16).setVisibility("VISIBLE");
			}
		}
		if (questionmodels.get(0).getSectionId() == 53) {
			if (questionmodels.get(0).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(1).setVisibility("VISIBLE");
			}
			if (questionmodels.get(2).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(3).setVisibility("VISIBLE");
			}
			if (questionmodels.get(4).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(5).setVisibility("VISIBLE");
			}
			if (questionmodels.get(6).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(7).setVisibility("VISIBLE");
			}
			if (questionmodels.get(8).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(9).setVisibility("VISIBLE");
			}
			if (questionmodels.get(10).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(11).setVisibility("VISIBLE");
			}
			if (questionmodels.get(12).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(13).setVisibility("VISIBLE");
			}
			if (questionmodels.get(14).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(15).setVisibility("VISIBLE");
			}
			if (questionmodels.get(16).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(17).setVisibility("VISIBLE");
			}
			if (questionmodels.get(18).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(19).setVisibility("VISIBLE");
			}
			if (questionmodels.get(20).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(21).setVisibility("VISIBLE");
			}
			if (questionmodels.get(22).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(23).setVisibility("VISIBLE");
			}
			if (questionmodels.get(24).getAnswer().contains("Washout NOT Met")) {
				questionmodels.get(25).setVisibility("VISIBLE");
			}
		}

		if (questionmodels.get(0).getSectionId() == 59) {
			if (questionmodels.get(0).getAnswer().equals("Female")) {
				questionmodels.get(1).setVisibility("VISIBLE");
				questionmodels.get(2).setVisibility("VISIBLE");
				if (questionmodels.get(2).getAnswer().equals("Childbearing Potential")) {
					questionmodels.get(5).setVisibility("VISIBLE");
					questionmodels.get(6).setVisibility("VISIBLE");
					if (questionmodels.get(6).getAnswer().equals("Yes")) {
						questionmodels.get(7).setVisibility("VISIBLE");
					}
				}
				if (questionmodels.get(2).getAnswer().equals("Not of Childbearing Potential")) {
					questionmodels.get(3).setVisibility("VISIBLE");
					if (questionmodels.get(3).getAnswer().equals("Surgically Sterilized")) {
						questionmodels.get(4).setVisibility("VISIBLE");
					}
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 60) {
			if (questionmodels.get(0).getAnswer().contains("Confirmed")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 61) {
			if (questionmodels.get(0).getAnswer().contains("Completed")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if (questionmodels.get(2).getAnswer().equals("Abnormal CS")) {
					questionmodels.get(3).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 62) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 63) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if (questionmodels.get(7).getAnswer().equals("No")) {
					questionmodels.get(9).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 64) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if (questionmodels.get(2).getAnswer().equals("Yes")) {
					questionmodels.get(3).setVisibility("VISIBLE");
				}
				if (questionmodels.get(4).getAnswer().equals("Yes")) {
					questionmodels.get(5).setVisibility("VISIBLE");
					questionmodels.get(6).setVisibility("VISIBLE");
					questionmodels.get(7).setVisibility("VISIBLE");
					questionmodels.get(8).setVisibility("VISIBLE");
					questionmodels.get(9).setVisibility("VISIBLE");
					questionmodels.get(10).setVisibility("VISIBLE");
				}
				if (questionmodels.get(10).getAnswer().equals("No")) {
					questionmodels.get(11).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 65) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if (questionmodels.get(3).getAnswer().equals("No")) {
					questionmodels.get(4).setVisibility("VISIBLE");
				}
				if (questionmodels.get(5).getAnswer().equals("No")) {
					questionmodels.get(6).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 66) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if (questionmodels.get(10).getAnswer().equals("No")) {
					questionmodels.get(11).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 67) {
			if (questionmodels.get(0).getAnswer().contains("Yes")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if (questionmodels.get(3).getAnswer().equals("Yes")) {
					questionmodels.get(4).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 68
				|| questionmodels.get(0).getSectionId() == 69 || questionmodels.get(0).getSectionId() == 70) {
			if (questionmodels.get(0).getAnswer().equals("Yes") || questionmodels.get(0).getAnswer().equals("Completed")
					|| questionmodels.get(0).getAnswer().equals("Confirmed")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 72) {
			if (questionmodels.get(0).getAnswer().equals("Confirmed")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if ("Other".equals(questionmodels.get(3).getAnswer())) {
					questionmodels.get(4).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 73) {
			if (questionmodels.get(0).getAnswer().equals("Yes")) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if ("Results in death".equals(questionmodels.get(6).getAnswer())) {
					questionmodels.get(13).setVisibility("VISIBLE");
					questionmodels.get(14).setVisibility("VISIBLE");
					questionmodels.get(15).setVisibility("VISIBLE");
					questionmodels.get(16).setVisibility("VISIBLE");
				}
				if ("Requires subject hospitalization or prolongs existing hospitalization".equals(questionmodels.get(6).getAnswer())) {
					questionmodels.get(7).setVisibility("VISIBLE");
					questionmodels.get(8).setVisibility("VISIBLE");
				}
			}
		}
		if (questionmodels.get(0).getSectionId() == 74) {
			if (questionmodels.get(0).getAnswer().length() > 0) {
				String[] dataArr = questionmodels.get(0).getVisibleOptions().split(",");
				for (int i = 0; i < dataArr.length; i++) {
					questionmodels.get(Integer.parseInt(dataArr[i])).setVisibility("VISIBLE");
				}
				if ("Other".equals(questionmodels.get(1).getAnswer())) {
					questionmodels.get(2).setVisibility("VISIBLE");
				}
			}
		}
		
		return questionmodels;
	}

	public VisitSectionModel findVisitsByPatientAndCategoryQuery(Integer categoryId, String patientId) {
		VisitSectionModel model = new VisitSectionModel();
		try {
			CRFSectionsEntity sectionEntity = crfSectionDAO.findByCategoryPatient(categoryId, patientId);
			model.setUserId(sectionEntity.getUserId());
			model.setSectionId(sectionEntity.getSectionId());
			model.setLockStatus(sectionEntity.getDataLock());
			model.setTitle(sectionEntity.getTitle());
			model.setDataLock(sectionEntity.getDataLock());
			model.setSdvCheck(sectionEntity.getSdvCheck());
			model.setVisitId(sectionEntity.getVisitId());
			StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(patientId);
			model.setPatientName(patEnt.getInitials());
			model.setPatientStatus(patEnt.getStatus());
			model.setSystemPatId(patEnt.getSystemPatId());
			model.setPatientNumber(patEnt.getSerialNumber());
			List<VisitQuestionModel> questionmodels = new ArrayList<VisitQuestionModel>();
			List<QuestionsEntity> questions = questionDAO.findBySectionId(sectionEntity.getStudySectionId());
			if (questions != null) {
				for (QuestionsEntity question : questions) {
					VisitQuestionModel questionModel = new VisitQuestionModel();
					questionModel.setQuestionId(question.getQuestionId());
					questionModel.setQuestionTitle(question.getQuestionTitle());
					questionModel.setQuestionType(question.getQuestionType());
					questionModel.setOptions(question.getOptions());
					questionModel.setRequired(question.getRequired());
					questionModel.setLength(question.getLength());
					questionModel.setQuestionComments(question.getQuestionComments());
					questionModel.setSectionId(question.getSectionId());
					questionModel.setNoteText(question.getNoteText());
					CRFQuestionsEntity crfQuestionsEntity = crfQuestionDAO.findBySectionQuestionAndCategory(patientId,
							question.getQuestionId(), categoryId);
					questionModel.setAnswer(crfQuestionsEntity.getAnswer());
					questionModel.setRemarks(crfQuestionsEntity.getRemarks());

					questionModel.setVisibility(question.getVisibility());
					questionModel.setVisibleOptions(question.getVisibleOptions());
					questionModel.setHeaderTitle(question.getHeaderTitle());
					questionModel.setHeaderTitleMarathi(questionModel.getHeaderTitleMarathi());
					questionModel.setHeader(question.getHeader());
					questionModel.setRequiredOptions(question.getReqOptions());
					questionModel.setPosition(question.getPosition());
					BeanUtils.copyProperties(question, questionModel);
					List<QueriesEntity> queryEnts = queryDAO.findByPatientVisitQuestionId(sectionEntity.getSectionId(),
							question.getQuestionId(), patientId, "CLOSED");
					if (queryEnts.size() > 0) {
						questionModel.setQueryId(queryEnts.get(0).getId());
						List<QueryDetailsEntity> queryDetails = queryDetailDAO.findByQueryId(queryEnts.get(0).getId());
						questionModel.setQuery(queryDetails.get(0).getComments());
						questionModel.setQueryStatus(queryEnts.get(0).getStatus());
					} else {
						questionModel.setQueryId(0);
						questionModel.setQuery("");
						questionModel.setQueryStatus("");
					}
					questionmodels.add(questionModel);
				}
				updateVisibility(questionmodels);
			}
			model.setSectionId(sectionEntity.getSectionId());
			model.setQuestions(questionmodels);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public VisitSectionModel findVisitsByPatientAndCategory(Integer categoryId, String patientId) {
		VisitSectionModel model = new VisitSectionModel();
		try {
			CRFSectionsEntity sectionEntity = crfSectionDAO.findByCategoryPatient(categoryId, patientId);
			model.setUserId(sectionEntity.getUserId());
			model.setSectionId(sectionEntity.getSectionId());
			model.setLockStatus(sectionEntity.getDataLock());
			model.setTitle(sectionEntity.getTitle());
			model.setDataLock(sectionEntity.getDataLock());
			model.setSdvCheck(sectionEntity.getSdvCheck());
			model.setVisitId(sectionEntity.getVisitId());
			StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(patientId);
			model.setPatientName(patEnt.getInitials());
			model.setPatientStatus(patEnt.getStatus());
			model.setSystemPatId(patEnt.getSystemPatId());
			model.setPatientNumber(patEnt.getSerialNumber());
			List<VisitQuestionModel> questionmodels = new ArrayList<VisitQuestionModel>();
			List<QuestionsEntity> questions = questionDAO.findBySectionId(sectionEntity.getStudySectionId());
			if (questions != null) {
				for (QuestionsEntity question : questions) {
					VisitQuestionModel questionModel = new VisitQuestionModel();
					questionModel.setQuestionId(question.getQuestionId());
					questionModel.setQuestionTitle(question.getQuestionTitle());
					questionModel.setQuestionType(question.getQuestionType());
					questionModel.setOptions(question.getOptions());
					questionModel.setRequired(question.getRequired());
					questionModel.setLength(question.getLength());
					questionModel.setQuestionComments(question.getQuestionComments());
					questionModel.setSectionId(question.getSectionId());

					CRFQuestionsEntity crfQuestionsEntity = crfQuestionDAO.findBySectionQuestionAndCategory(patientId,
							question.getQuestionId(), categoryId);
					questionModel.setAnswer(crfQuestionsEntity.getAnswer());
					questionModel.setRemarks(crfQuestionsEntity.getRemarks());

					questionModel.setVisibility(question.getVisibility());
					questionModel.setVisibleOptions(question.getVisibleOptions());
					questionModel.setHeaderTitle(question.getHeaderTitle());
					questionModel.setHeaderTitleMarathi(questionModel.getHeaderTitleMarathi());
					questionModel.setHeader(question.getHeader());
					questionModel.setRequiredOptions(question.getReqOptions());
					questionModel.setPosition(question.getPosition());
					BeanUtils.copyProperties(question, questionModel);
					if (crfQuestionsEntity.getSdvCheck().equals("Open")) {
						questionModel.setSdvCheck("unchecked");
					} else {
						questionModel.setSdvCheck("checked");
						questionModel.setSdvDate(dateYearFormat.format(crfQuestionsEntity.getSdvDate()));
					}
					if (crfQuestionsEntity.getReviewStatus().equals("Open")) {
						questionModel.setReviewStatus("unchecked");
					} else {
						questionModel.setReviewStatus("checked");
						questionModel.setReviewDate(dateYearFormat.format(crfQuestionsEntity.getReviewDate()));
					}
					if (crfQuestionsEntity.getReviewStatusDM().equals("Open")) {
						questionModel.setReviewStatusDM("unchecked");
					} else {
						questionModel.setReviewStatusDM("checked");
						questionModel.setReviewDateDM(dateYearFormat.format(crfQuestionsEntity.getReviewDateDM()));
					}
//					List<QueriesEntity> queryEnt = queryDAO.findByPatientVisitQuestionId(categoryId,
//							question.getQuestionId(), patientId, "CLOSED");
//					if (queryEnt.size() > 0) {
//						questionModel.setQuery("Query Raised");
//					} else {
//						questionModel.setQuery("No Queries");
//					}
					questionModel.setCategoryId(categoryId);
					List<QueriesEntity> queryEnt = queryDAO.findByPatientVisitQuestionId(categoryId,
							question.getQuestionId(), patientId, "CLOSED");
					if (queryEnt.size() > 0) {
//						questionModel.setOptions("Query Raised");
						if (queryEnt.get(0).getStatus().equals("OPEN")) {
							questionModel.setOptions("Open Query");
							questionModel.setQueryText(
									queryDetailDAO.findByQueryId(queryEnt.get(0).getId()).get(0).getComments());
						} else if (queryEnt.get(0).getStatus().equals("ANSWERED")) {
							questionModel.setOptions("Answered Query");
							questionModel.setQueryText(
									queryDetailDAO.findByQueryId(queryEnt.get(0).getId()).get(0).getComments());
						} else if (queryEnt.get(0).getStatus().equals("CANCELLED")) {
							questionModel.setOptions("No Queries");
							questionModel.setQueryText("");
						} else {
							questionModel.setQueryText("");
						}
						questionModel.setQueryId(queryEnt.get(0).getId());
						questionModel.setQueryStatus(queryEnt.get(0).getStatus());
					} else {
						questionModel.setOptions("No Queries");
						questionModel.setQueryText("");
					}
					System.out.print("Quest:" + question.getQuestionTitle());
					questionmodels.add(questionModel);
				}
				updateVisibility(questionmodels);
			}
			model.setSectionId(sectionEntity.getSectionId());
			model.setQuestions(questionmodels);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public void createSourceDocument(SourceDocumentModel documentModel) throws IOException {
		try {
			SourceDocumentsEntity siteDocEntity = new SourceDocumentsEntity();
			siteDocEntity.setStatus("OPEN");
			siteDocEntity.setTitle(documentModel.getTitle());
			siteDocEntity.setSectionId(documentModel.getSectionId());
			siteDocEntity.setPatientId(documentModel.getPatientId());
			siteDocEntity.setUserId(documentModel.getUserId());
			siteDocEntity.setVisitId(documentModel.getVisitId());
			siteDocEntity.setCreatedDate(Calendar.getInstance().getTime());

			if (documentModel.getFileUrl().length() > 40) {
				siteDocEntity = uploadSourceFileDoc(siteDocEntity, documentModel);
			}
			if (documentModel.getOrgFileUrl().length() > 40) {
				siteDocEntity = uploadSourceOrgFileDoc(siteDocEntity, documentModel);
			}
			sourceDocumentDAO.persist(siteDocEntity);

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public SourceDocumentsEntity uploadSourceFileDoc(SourceDocumentsEntity siteDocEntity,
			SourceDocumentModel documentModel) {
		try {
			if (documentModel.getFileType().contains("Image")) {
				String _displayPic = ClinIVProperty.getInstance().getProperties("cliniv.home")
						+ "/images/orcimed/elu42/";
				_displayPic += FileUtil.copyBinaryData(documentModel.getFileUrl().getBytes(),
						ClinIVProperty.getInstance().getProperties("images.loc"), "sourcedoc.jpg");
				siteDocEntity.setFileUrl(_displayPic);
				siteDocEntity.setFileType("Image");
			} else {
				String pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
				pdfFile += FileUtil.copyBinaryData(documentModel.getFileUrl().getBytes(),
						ClinIVProperty.getInstance().getProperties("files.loc"), "sourcedoc.pdf");
				siteDocEntity.setFileUrl(pdfFile);
				siteDocEntity.setFileType("PDF");
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return siteDocEntity;
	}

	public SourceDocumentsEntity uploadSourceOrgFileDoc(SourceDocumentsEntity siteDocEntity,
			SourceDocumentModel documentModel) {
		try {
			if (documentModel.getOrgFileType().contains("Image")) {
				String _displayPic = ClinIVProperty.getInstance().getProperties("cliniv.home")
						+ "/images/orcimed/elu42/";
				_displayPic += FileUtil.copyBinaryData(documentModel.getOrgFileUrl().getBytes(),
						ClinIVProperty.getInstance().getProperties("images.loc"), "sourcedoc_org.jpg");
				siteDocEntity.setOrgFileUrl(_displayPic);
			} else {
				String pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
				pdfFile += FileUtil.copyBinaryData(documentModel.getOrgFileUrl().getBytes(),
						ClinIVProperty.getInstance().getProperties("files.loc"), "sourcedoc_org.pdf");
				siteDocEntity.setOrgFileUrl(pdfFile);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return siteDocEntity;
	}

	public void updateSourceDocument(SourceDocumentModel documentModel) throws IOException {
		try {
			SourceDocumentsEntity siteDocEntity = sourceDocumentDAO.findByDocId(documentModel.getDocId());
			if (siteDocEntity != null) {
				siteDocEntity.setStatus(documentModel.getStatus());
				siteDocEntity.setTitle(documentModel.getTitle());
				siteDocEntity.setSectionId(documentModel.getSectionId());
				siteDocEntity.setPatientId(documentModel.getPatientId());
				siteDocEntity.setUserId(documentModel.getUserId());
				if (documentModel.getFileUrl().length() > 40) {
					siteDocEntity = uploadSourceFileDoc(siteDocEntity, documentModel);
				}
				if (documentModel.getOrgFileUrl().length() > 40) {
					siteDocEntity = uploadSourceOrgFileDoc(siteDocEntity, documentModel);
				}
				sourceDocumentDAO.merge(siteDocEntity);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void approveDocument(SourceDocumentModel documentModel) throws IOException {
		try {
			SourceDocumentsEntity siteDocEntity = sourceDocumentDAO.findByDocId(documentModel.getDocId());
			siteDocEntity.setStatus("ACTIVE");
			sourceDocumentDAO.merge(siteDocEntity);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public List<SourceDocumentModel> findSourceDocumentByCategoryVisit(String patientId, Integer sectionId,
			Integer visitId) {
		List<SourceDocumentModel> dataModels = new ArrayList<SourceDocumentModel>();
		try {
			List<SourceDocumentsEntity> documents = new ArrayList<SourceDocumentsEntity>();
			documents = sourceDocumentDAO.findBySectionPatientVisit(patientId, sectionId, visitId);
			if (documents != null) {
				for (SourceDocumentsEntity document : documents) {
					SourceDocumentModel docModel = new SourceDocumentModel();
					docModel.setSectionId(document.getSectionId());
					docModel.setCreatedDate(document.getCreatedDate().toString());
					docModel.setFileType(document.getFileType());
					docModel.setFileUrl(document.getFileUrl());
					docModel.setOrgFileUrl(document.getOrgFileUrl());
					docModel.setDocId(document.getDocId());
					docModel.setPatientId(document.getPatientId());
					docModel.setTitle(document.getTitle());
					docModel.setStatus(document.getStatus());
					docModel.setUserId(document.getUserId());
					dataModels.add(docModel);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dataModels;
	}

	public List<SourceDocumentModel> findSourceDocumentByVisit(String patientId, Integer visitId) {
		List<SourceDocumentModel> dataModels = new ArrayList<SourceDocumentModel>();
		try {
			List<SourceDocumentsEntity> documents = new ArrayList<SourceDocumentsEntity>();
			documents = sourceDocumentDAO.findByVisitpatient(patientId, visitId);
			if (documents != null) {
				for (SourceDocumentsEntity document : documents) {
					SourceDocumentModel docModel = new SourceDocumentModel();
					docModel.setSectionId(document.getSectionId());
					docModel.setCreatedDate(document.getCreatedDate().toString());
					docModel.setFileType(document.getFileType());
					docModel.setFileUrl(document.getFileUrl());
					docModel.setOrgFileUrl(document.getOrgFileUrl());
					docModel.setDocId(document.getDocId());
					docModel.setPatientId(document.getPatientId());
					docModel.setTitle(document.getTitle());
					docModel.setStatus(document.getStatus());
					docModel.setUserId(document.getUserId());
					if (document.getSectionId() != 0) {
						SectionEntity secEnt = sectionDAO.findBySectionId(document.getSectionId());
						docModel.setSectionName(secEnt.getTitle());
					} else {
						docModel.setSectionName("Others");
					}
					dataModels.add(docModel);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dataModels;
	}

	public List<SourceDocumentModel> findSourceDocumentByPatient(String patientId) {
		List<SourceDocumentModel> dataModels = new ArrayList<SourceDocumentModel>();
		try {
			List<SourceDocumentsEntity> documents = sourceDocumentDAO.findByPatient(patientId);
			if (documents != null) {
				for (SourceDocumentsEntity document : documents) {
					SourceDocumentModel docModel = new SourceDocumentModel();
					docModel.setSectionId(document.getSectionId());
					docModel.setCreatedDate(document.getCreatedDate().toString());
					docModel.setFileType(document.getFileType());
					docModel.setFileUrl(document.getFileUrl());
					docModel.setOrgFileUrl(document.getOrgFileUrl());
					docModel.setDocId(document.getDocId());
					docModel.setPatientId(document.getPatientId());
					docModel.setTitle(document.getTitle());
					docModel.setStatus(document.getStatus());
					docModel.setUserId(document.getUserId());
					dataModels.add(docModel);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dataModels;
	}

	public List<PatientStudyVisitModel> findByPatientVisit(String patientId) {
		List<PatientStudyVisitModel> models = new ArrayList<PatientStudyVisitModel>();
		try {
			List<PatientVisitEntity> visitEntities = patientVisitDAO.findByPatientId(patientId);
			for (PatientVisitEntity e : visitEntities) {
				PatientStudyVisitModel model = new PatientStudyVisitModel();
				StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(patientId);
				model.setSystemPatId(patEnt.getSystemPatId());
				model.setPatientId(patEnt.getPatientId());
				// model.setPatientName(patEnt.getInitials());
				model.setSerialNumber(patEnt.getSerialNumber());
				if (e.getVisitId() < 1000) {
					VisitEntity visitEntity = visitDAO.findByVisitId(e.getVisitId());
					model.setVisitName(visitEntity.getTitle());
					model.setVisitType(visitEntity.getDescription());
					model.setVisitId(e.getVisitId());
					model.setFromDay(visitEntity.getFromDay());
					model.setToDay(visitEntity.getToDay());
					if (visitEntity.getVisitId() == 1) {
						Date date1N = patEnt.getRegisteredDate();
						Calendar fromCalendar = Calendar.getInstance();
						fromCalendar.setTime(date1N);
						fromCalendar.add(Calendar.DATE, 0);
						String fromDateStr = dateFormat.format(fromCalendar.getTime());
						Calendar toCalendar = Calendar.getInstance();
						toCalendar.setTime(date1N);
						toCalendar.add(Calendar.DATE, 0);
						String toDateStr = dateFormat.format(toCalendar.getTime());
						model.setFromDateStr(fromDateStr);
						model.setToDateStr(toDateStr);

					} else {
						Integer vstId = visitEntity.getVisitId() - 1;
						if (visitEntity.getVisitId() < 29) {
							Integer fromDays = (vstId * 7) - 3;
							Integer toDays = (vstId * 7) + 3;
							Date date1N = patEnt.getRegisteredDate();
							Calendar fromCalendar = Calendar.getInstance();
							fromCalendar.setTime(date1N);
							fromCalendar.add(Calendar.DATE, fromDays);
							String fromDateStr = dateFormat.format(fromCalendar.getTime());
							Calendar toCalendar = Calendar.getInstance();
							toCalendar.setTime(date1N);
							toCalendar.add(Calendar.DATE, toDays);
							String toDateStr = dateFormat.format(toCalendar.getTime());
							model.setFromDateStr(fromDateStr);
							model.setToDateStr(toDateStr);
						}
					}
				} else {
					model.setVisitName("Unscheduled Visit (" + dateFormat.format(e.getCreatedDate()) + ")");
					model.setVisitType("Unscheduled Visit");
					model.setFromDay(0);
					model.setToDay(0);
					model.setVisitId(e.getVisitId());
					Date date1N = patEnt.getRegisteredDate();
					Calendar fromCalendar = Calendar.getInstance();
					fromCalendar.setTime(date1N);
					fromCalendar.add(Calendar.DATE, 0);
					String fromDateStr = dateFormat.format(fromCalendar.getTime());
					Calendar toCalendar = Calendar.getInstance();
					toCalendar.setTime(date1N);
					toCalendar.add(Calendar.DATE, 280);
					String toDateStr = dateFormat.format(toCalendar.getTime());
					model.setFromDateStr(fromDateStr);
					model.setToDateStr(toDateStr);
				}
				List<CRFSectionsEntity> secEnts = crfSectionDAO.findByVisitAndPatient(e.getVisitId(), patientId);
				String sdvStatusStr = "";
				String reviewStatusStr = "";
				String freezeStatusStr = "";
				String reviewStatusDMStr = "";
				if (secEnts.size() > 0) {
					for (CRFSectionsEntity secEnt : secEnts) {
						sdvStatusStr = sdvStatusStr + secEnt.getSdvCheck();
						reviewStatusStr = reviewStatusStr + secEnt.getReviewStatus();
						freezeStatusStr = freezeStatusStr + secEnt.getDataLock();
						reviewStatusDMStr = reviewStatusDMStr + secEnt.getReviewStatusDM();
					}
					if (!sdvStatusStr.contains("Open")) {
						model.setSdvCheck("checked");
					} else {
						model.setSdvCheck("unchecked");
					}
					if (!reviewStatusStr.contains("Open")) {
						model.setReviewStatus("checked");
					} else {
						model.setReviewStatus("unchecked");
					}
					if (!freezeStatusStr.contains("No")) {
						model.setDataLock("checked");
					} else {
						model.setDataLock("unchecked");
					}
					if (!reviewStatusDMStr.contains("Open")) {
						model.setReviewStatusDM("checked");
					} else {
						model.setReviewStatusDM("unchecked");
					}
				} else {
					model.setSdvCheck("unchecked");
					model.setReviewStatus("unchecked");
					model.setDataLock("unchecked");
				}
//				List<QueriesEntity> queryEnt = queryDAO.findByPatientVisitStatus(e.getVisitId(), patientId, "CLOSED");
//				if (queryEnt.size() > 0) {
//					model.setDoctorStatus("Query Raised");
//				} else {
//					model.setDoctorStatus("No Queries");
//				}
				List<QueriesEntity> queries = queryDAO.findByPatientVisitStatusN(e.getVisitId(), patientId, "OPEN");
				List<QueriesEntity> queriesC = queryDAO.findByPatientVisitStatusN(e.getVisitId(), patientId,
						"ANSWERED");
				if (queries.size() > 0 || queriesC.size() > 0) {
					model.setDoctorStatus("Query Raised");
				} else
					model.setDoctorStatus("No Queries");

				models.add(model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<PatientStudyVisitModel> findByPatient(String patientId) {
		List<PatientStudyVisitModel> models = new ArrayList<PatientStudyVisitModel>();
		try {
			List<CRFSectionsEntity> visitEntities = new ArrayList<>();
			List<Object[]> entitesNew = sectionDAO.findByVisitIdS(0);
			for (Object[] e : entitesNew) {
				Integer sectionId = Integer.parseInt(e[0].toString());
				visitEntities.addAll(crfSectionDAO.findBySectionAndPatient(sectionId, patientId));
			}
//			visitEntities.addAll(crfSectionDAO.findBySectionAndPatient(8, patientId));
			for (CRFSectionsEntity e : visitEntities) {
				PatientStudyVisitModel model = new PatientStudyVisitModel();
				model.setPatientId(e.getPatientId());
				model.setSystemPatId(studyPatientsDAO.findByPatientId(e.getPatientId()).getSystemPatId());
				model.setCategoryId(e.getSectionId());
				model.setSectionName(e.getTitle());
				model.setSectionId(e.getStudySectionId());
				if (e.getDataLock().equals("No")) {
					model.setDataLock("unchecked");
				} else {
					model.setDataLock("checked");
				}
				if (e.getSdvCheck().equals("Open")) {
					model.setSdvCheck("unchecked");
				} else {
					model.setSdvCheck("checked");
				}
				if (e.getReviewStatus().equals("Open")) {
					model.setReviewStatus("unchecked");
				} else {
					model.setReviewStatus("checked");
				}
				if (e.getReviewStatusDM().equals("Open")) {
					model.setReviewStatusDM("unchecked");
				} else {
					model.setReviewStatusDM("checked");
				}
				model.setCreatedDate(dateFormat.format(e.getCreatedDate()));
				List<QueriesEntity> queryEnt = queryDAO.findByPatientCategory(e.getSectionId(), patientId, "CLOSED");
				if (queryEnt.size() > 0) {
					model.setDoctorStatus("Query Raised");
				} else
					model.setDoctorStatus("No Queries");

				model.setBrowser(e.getBrowser());
				model.setIpaddress(e.getIpaddress());
				models.add(model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<PatientStudyVisitModel> findVisitSectionsMulti(String patientId, Integer visitId, Integer sectionId) {
		List<PatientStudyVisitModel> models = new ArrayList<PatientStudyVisitModel>();
		try {
			List<CRFSectionsEntity> crfSectionEnt = crfSectionDAO.findByVisitSectionAndPatient(visitId, sectionId,
					patientId);
			VisitEntity visitEnt = visitDAO.findByVisitId(visitId);
			if (crfSectionEnt != null)
				for (CRFSectionsEntity e : crfSectionEnt) {
					PatientStudyVisitModel model = new PatientStudyVisitModel();
					model.setCategoryId(e.getSectionId());
					model.setVisitId(visitId);
					model.setSectionId(e.getStudySectionId());
					StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(patientId);
					model.setPatientId(patEnt.getPatientId());
					model.setSystemPatId(patEnt.getSystemPatId());
					model.setPatientName(patEnt.getInitials());
					model.setSerialNumber(patEnt.getSerialNumber());
					model.setVisitName(e.getTitle());
					model.setSectionName(e.getTitle());
					model.setVisitName(visitEnt.getTitle());
					model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
					model.setDataLock(e.getDataLock());
					model.setSdvCheck(e.getSdvCheck());
					models.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<PatientStudyVisitModel> findWebPatientVisit(String patientId, Integer visitId) {
		List<PatientStudyVisitModel> models = new ArrayList<PatientStudyVisitModel>();
		try {
			List<Object[]> entitesNew = sectionDAO.findByVisitIdS(visitId);
			StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(patientId);
			VisitEntity visitEnt = visitDAO.findByVisitId(visitId);
			if (entitesNew != null)
				for (Object[] e : entitesNew) {
					Integer sectionId = Integer.parseInt(e[0].toString());
					VisitSectionModel modelS = new VisitSectionModel();
					modelS.setSectionId(sectionId);
					modelS.setTitle(e[3].toString());
					List<CRFSectionsEntity> crfSectionEntS = crfSectionDAO.findByVisitSectionAndPatient(visitId,
							sectionId, patientId);
					if (crfSectionEntS.size() > 0) {
						for (CRFSectionsEntity crfSecEnt : crfSectionEntS) {
							PatientStudyVisitModel model = new PatientStudyVisitModel();
							model.setCategoryId(crfSecEnt.getSectionId());
							model.setVisitId(visitId);
							model.setSectionId(sectionId);
							model.setPatientId(patEnt.getPatientId());
							model.setSystemPatId(patEnt.getSystemPatId());
							model.setPatientName(patEnt.getInitials());
							model.setSerialNumber(patEnt.getSerialNumber());

							model.setVisitName(visitEnt.getTitle());
							model.setCreatedDate(dateYearFormat.format(crfSecEnt.getCreatedDate()));
							model.setDoctorStatus("No Queries");
							if (e[5].toString().equals("SINGLE")) {
								model.setSectionName(modelS.getTitle());
							} else {
								model.setSectionName(modelS.getTitle() + " (" + model.getCreatedDate() + ")");
							}

							if (crfSecEnt.getDataLock().equals("No")) {
								model.setDataLock("unchecked");
							} else {
								model.setDataLock("checked");
								model.setLockDate(dateYearFormat.format(crfSecEnt.getLockDate()));
							}
							if (crfSecEnt.getSdvCheck().equals("Open")) {
								model.setSdvCheck("unchecked");
							} else {
								model.setSdvCheck("checked");
								model.setSdvDate(dateYearFormat.format(crfSecEnt.getSdvDate()));
							}
							if (crfSecEnt.getReviewStatus().equals("Open")) {
								model.setReviewStatus("unchecked");
							} else {
								model.setReviewStatus("checked");
								model.setReviewDate(dateYearFormat.format(crfSecEnt.getReviewDate()));
							}
							if (crfSecEnt.getReviewStatusDM().equals("Open")) {
								model.setReviewStatusDM("unchecked");
							} else {
								model.setReviewStatusDM("checked");
								model.setReviewDateDM(dateYearFormat.format(crfSecEnt.getReviewDateDM()));
							}
							model.setUserStatus("SUBMITTED");
							List<QueriesEntity> queries = queryDAO.findByPatientCategoryStatus(crfSecEnt.getSectionId(),
									patientId, "OPEN");
							List<QueriesEntity> queriesC = queryDAO
									.findByPatientCategoryStatus(crfSecEnt.getSectionId(), patientId, "ANSWERED");
							if (queries.size() > 0 || queriesC.size() > 0) {
								model.setDoctorStatus("Query Raised");
							} else
								model.setDoctorStatus("No Queries");

							models.add(model);
						}

					} else {
						PatientStudyVisitModel model = new PatientStudyVisitModel();
						model.setCategoryId(sectionId);
						model.setVisitId(visitId);
						model.setSectionId(sectionId);
						model.setPatientId(patEnt.getPatientId());
						model.setSystemPatId(patEnt.getSystemPatId());
						model.setPatientName(patEnt.getInitials());
						model.setSerialNumber(patEnt.getSerialNumber());
						model.setSectionName(modelS.getTitle());
						model.setVisitName(visitEnt.getTitle());
//						model.setCreatedDate(dateYearFormat.format(e[6].toString()));
						model.setDoctorStatus("No Queries");
						model.setUserStatus("OPEN");
						models.add(model);
					}
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public VisitSectionModel findWebVisitsSourceDocByPatient(String patientId, Integer sectionId, Integer categoryId,
			Integer visitId) {
		VisitSectionModel model = new VisitSectionModel();
		try {
			StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(patientId);
			model.setPatientName(patEnt.getInitials());
			model.setPatientStatus(patEnt.getStatus());
			model.setSystemPatId(patEnt.getSystemPatId());
			model.setPatientNumber(patEnt.getSerialNumber());
			SectionEntity secEntity = sectionDAO.findBySectionId(sectionId);
			model.setTitle(secEntity.getTitle());
//			if (sectionId != 30) {
//				CRFSectionsEntity crfSect = crfSectionDAO.findByCategoryId(categoryId);
//				model.setLockStatus(crfSect.getDataLock());
//			} else {
//				model.setLockStatus("No");
//			}
			CRFSectionsEntity crfSect = crfSectionDAO.findByCategoryId(categoryId);
			model.setLockStatus(crfSect.getDataLock());
			model.setDescription(secEntity.getDescription());
			if (secEntity != null) {
				List<VisitQuestionModel> questionmodels = new ArrayList<VisitQuestionModel>();
				List<QuestionsEntity> questions = questionDAO.findBySectionId(secEntity.getSectionId());
				if (questions != null) {
					for (QuestionsEntity question : questions) {
						VisitQuestionModel questionModel = new VisitQuestionModel();
						questionModel.setQuestionId(question.getQuestionId());
						questionModel.setQuestionTitle(question.getQuestionTitle());
						questionModel.setLength(question.getLength());
						questionModel.setQuestionType(question.getQuestionType());
						questionModel.setQuestionComments(question.getQuestionComments());
						questionModel.setSectionId(question.getSectionId());
						questionModel.setVisibility(question.getVisibility());
						CRFQuestionsEntity crfQuestionsEntity = new CRFQuestionsEntity();

						crfQuestionsEntity = crfQuestionDAO.findBySectionQuestionAndCategory(patientId,
								question.getQuestionId(), categoryId);
						if (crfQuestionsEntity != null) {
							questionModel.setAnswer(crfQuestionsEntity.getAnswer());
							questionModel.setRemarks(crfQuestionsEntity.getRemarks());
							questionModel.setCategoryId(crfQuestionsEntity.getCategoryId());
							if (crfQuestionsEntity.getSdvCheck().equals("Open")) {
								questionModel.setSdvCheck("unchecked");
							} else {
								questionModel.setSdvCheck("checked");
								questionModel.setSdvDate(dateYearFormat.format(crfQuestionsEntity.getSdvDate()));
							}
							if (crfQuestionsEntity.getReviewStatus().equals("Open")) {
								questionModel.setReviewStatus("unchecked");
							} else {
								questionModel.setReviewStatus("checked");
								questionModel.setReviewDate(dateYearFormat.format(crfQuestionsEntity.getReviewDate()));
							}
							if (crfQuestionsEntity.getReviewStatusDM().equals("Open")) {
								questionModel.setReviewStatusDM("unchecked");
							} else {
								questionModel.setReviewStatusDM("checked");
								questionModel
										.setReviewDateDM(dateYearFormat.format(crfQuestionsEntity.getReviewDateDM()));
							}
						} else {
							questionModel.setAnswer("");
							questionModel.setRemarks("");
						}
						List<QueriesEntity> queryEnt = queryDAO.findByPatientVisitQuestionId(categoryId,
								question.getQuestionId(), patientId, "CLOSED");
						if (queryEnt.size() > 0) {
//							questionModel.setOptions("Query Raised");
							if (queryEnt.get(0).getStatus().equals("OPEN")) {
								questionModel.setOptions("Open Query");
								questionModel.setQueryText(
										queryDetailDAO.findByQueryId(queryEnt.get(0).getId()).get(0).getComments());
							} else if (queryEnt.get(0).getStatus().equals("ANSWERED")) {
								questionModel.setOptions("Answered Query");
								questionModel.setQueryText(
										queryDetailDAO.findByQueryId(queryEnt.get(0).getId()).get(0).getComments());
							} else if (queryEnt.get(0).getStatus().equals("CANCELLED")) {
								questionModel.setOptions("No Queries");
							}
							questionModel.setQueryId(queryEnt.get(0).getId());
							questionModel.setQueryStatus(queryEnt.get(0).getStatus());
						} else {
							questionModel.setOptions("No Queries");
						}
						questionModel.setVisibleOptions(question.getVisibleOptions());
						System.out.print("Quest:" + question.getQuestionTitle() + ":" + question.getVisibleOptions()
								+ ":" + questionModel.getVisibleOptions() + "\n");
						questionmodels.add(questionModel);
					}
					updateVisibility(questionmodels);
				}
				if (sectionId == 7) {
					List<CRFQuestionMedicationModel> questMed = new ArrayList<>();
					List<CRFQuestionsMedicationEntity> crfQuestMed = crfMedicationDAO.findByCategoryAndPatient("MED7",
							patientId, categoryId);
					for (int i = 0; i < crfQuestMed.size(); i++) {
						CRFQuestionsMedicationEntity crfQuestMedO = crfQuestMed.get(i);
						CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
						medModel.setCategory("MED7");
						if (crfQuestMedO.getStartDate() != null) {
							medModel.setStartDate(dateFormat.format(crfQuestMedO.getStartDate()));
						}
						if (crfQuestMedO.getStopDate() != null) {
							medModel.setStopDate(dateFormat.format(crfQuestMedO.getStopDate()));
						}
						medModel.setMedical(crfQuestMedO.getMedical());
						medModel.setDisease(crfQuestMedO.getDisease());
						medModel.setHisStatus(crfQuestMedO.getHisStatus());
						questMed.add(medModel);
					}
					model.setTab1(questMed);
				}
				if (sectionId == 8) {
					List<CRFQuestionMedicationModel> questTab1 = new ArrayList<>();
					List<CRFQuestionsMedicationEntity> crfQuestMed1 = crfMedicationDAO.findByCategoryAndPatient("TAB1",
							patientId, categoryId);
					for (int i = 0; i < crfQuestMed1.size(); i++) {
						CRFQuestionsMedicationEntity crfQuestMedO = crfQuestMed1.get(i);
						CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
						medModel.setCategory("TAB1");
						medModel.setLocation(crfQuestMedO.getLocationDFU());
						medModel.setWagner(crfQuestMedO.getWagner());
						medModel.setLevel(crfQuestMedO.getLevel());
						medModel.setFoot(crfQuestMedO.getFoot());
						questTab1.add(medModel);
					}
					model.setTab2(questTab1);
					List<CRFQuestionMedicationModel> questTab2 = new ArrayList<>();
					List<CRFQuestionsMedicationEntity> crfQuestMed2 = crfMedicationDAO.findByCategoryAndPatient("TAB2",
							patientId, categoryId);
					for (int i = 0; i < crfQuestMed2.size(); i++) {
						CRFQuestionsMedicationEntity crfQuestMedO = crfQuestMed2.get(i);
						CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
						medModel.setCategory("TAB2");
						if (crfQuestMedO.getStartDate() != null) {
							medModel.setStartDate(dateFormat.format(crfQuestMedO.getStartDate()));
						}
						if (crfQuestMedO.getStopDate() != null) {
							medModel.setStopDate(dateFormat.format(crfQuestMedO.getStopDate()));
						}
						medModel.setFoot(crfQuestMedO.getFoot());
						questTab2.add(medModel);
					}
					model.setTab3(questTab2);
//					List<CRFQuestionMedicationModel> questTab3 = new ArrayList<>();
//					List<CRFQuestionsMedicationEntity> crfQuestMed3 = crfMedicationDAO.findByCategoryAndPatient("TAB3",
//							patientId, categoryId);
//					for (int i = 0; i < crfQuestMed3.size(); i++) {
//						CRFQuestionsMedicationEntity crfQuestMedO = crfQuestMed3.get(i);
//						CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
//						medModel.setCategory("TAB3");
//						medModel.setLevel(crfQuestMedO.getLevel());
//						medModel.setFoot(crfQuestMedO.getFoot());
//						questTab3.add(medModel);
//					}
//					model.setTab4(questTab3);
					List<CRFQuestionMedicationModel> questTab4 = new ArrayList<>();
					List<CRFQuestionsMedicationEntity> crfQuestMed4 = crfMedicationDAO.findByCategoryAndPatient("TAB4",
							patientId, categoryId);
					for (int i = 0; i < crfQuestMed4.size(); i++) {
						CRFQuestionsMedicationEntity crfQuestMedO = crfQuestMed4.get(i);
						CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
						medModel.setCategory("TAB4");
						medModel.setLevel(crfQuestMedO.getLevel());
						medModel.setFoot(crfQuestMedO.getFoot());
						questTab4.add(medModel);
					}
					model.setTab5(questTab4);
				}
				if (sectionId == 10) {
					List<CRFQuestionMedicationModel> questMed = new ArrayList<>();
					List<CRFQuestionsMedicationEntity> crfQuestMed = crfMedicationDAO.findByCategoryAndPatient("TAB9",
							patientId, categoryId);
					for (int i = 0; i < crfQuestMed.size(); i++) {
						CRFQuestionsMedicationEntity crfQuestMedO = crfQuestMed.get(i);
						CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
						medModel.setCategory("TAB9");
						medModel.setTest(crfQuestMedO.getTestName());
						medModel.setResult(crfQuestMedO.getResult());
						medModel.setUnit(crfQuestMedO.getUnit());
						questMed.add(medModel);
					}
					model.setTab1(questMed);
				}
//				if (sectionId == 18) {
//					List<CRFQuestionMedicationModel> questTab1 = new ArrayList<>();
//					List<CRFQuestionsMedicationEntity> crfQuestMed1 = crfMedicationDAO.findByCategoryAndPatient("TAB5",
//							patientId, categoryId);
//					for (int i = 0; i < crfQuestMed1.size(); i++) {
//						CRFQuestionsMedicationEntity crfQuestMedO = crfQuestMed1.get(i);
//						CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
//						medModel.setCategory("TAB5");
//						medModel.setTest(crfQuestMedO.getTestName());
//						medModel.setResult(crfQuestMedO.getResult());
//						medModel.setUnit(crfQuestMedO.getUnit());
//						medModel.setRange(crfQuestMedO.getNormal());
//						medModel.setClinical(crfQuestMedO.getClinical());
//						questTab1.add(medModel);
//					}
//					model.setTab6(questTab1);
//					List<CRFQuestionMedicationModel> questTab2 = new ArrayList<>();
//					List<CRFQuestionsMedicationEntity> crfQuestMed2 = crfMedicationDAO.findByCategoryAndPatient("TAB6",
//							patientId, categoryId);
//					for (int i = 0; i < crfQuestMed2.size(); i++) {
//						CRFQuestionsMedicationEntity crfQuestMedO = crfQuestMed2.get(i);
//						CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
//						medModel.setCategory("TAB6");
//						medModel.setTest(crfQuestMedO.getTestName());
//						medModel.setResult(crfQuestMedO.getResult());
//						medModel.setUnit(crfQuestMedO.getUnit());
//						medModel.setRange(crfQuestMedO.getNormal());
//						medModel.setClinical(crfQuestMedO.getClinical());
//						questTab2.add(medModel);
//					}
//					model.setTab7(questTab2);
//					List<CRFQuestionMedicationModel> questTab3 = new ArrayList<>();
//					List<CRFQuestionsMedicationEntity> crfQuestMed3 = crfMedicationDAO.findByCategoryAndPatient("TAB7",
//							patientId, categoryId);
//					for (int i = 0; i < crfQuestMed3.size(); i++) {
//						CRFQuestionsMedicationEntity crfQuestMedO = crfQuestMed3.get(i);
//						CRFQuestionMedicationModel medModel = new CRFQuestionMedicationModel();
//						medModel.setCategory("TAB7");
//						medModel.setTest(crfQuestMedO.getTestName());
//						medModel.setResult(crfQuestMedO.getResult());
//						medModel.setUnit(crfQuestMedO.getUnit());
//						medModel.setRange(crfQuestMedO.getNormal());
//						medModel.setClinical(crfQuestMedO.getClinical());
//						questTab3.add(medModel);
//					}
//					model.setTab8(questTab3);
//				}
				model.setQuestions(questionmodels);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public VisitSectionModel findWebVisitsByPatient(String patientId, Integer sectionId, Integer categoryId) {
		VisitSectionModel model = new VisitSectionModel();
		try {
			StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(patientId);
			model.setPatientName(patEnt.getInitials());
			model.setPatientStatus(patEnt.getStatus());
			model.setPatientNumber(patEnt.getSerialNumber());
			SectionEntity secEntity = sectionDAO.findBySectionId(sectionId);
			model.setTitle(secEntity.getTitle());
			model.setSystemPatId(patEnt.getSystemPatId());
			model.setDescription(secEntity.getDescription());
			if (secEntity != null) {
				List<VisitQuestionModel> questionmodels = new ArrayList<VisitQuestionModel>();
				List<QuestionsEntity> questions = questionDAO.findBySectionId(secEntity.getSectionId());
				if (questions != null) {
					for (QuestionsEntity question : questions) {
						VisitQuestionModel questionModel = new VisitQuestionModel();
						questionModel.setQuestionId(question.getQuestionId());
						questionModel.setQuestionTitle(question.getQuestionTitle());
						questionModel.setLength(question.getLength());
						questionModel.setQuestionType(question.getQuestionType());
						questionModel.setQuestionComments(question.getQuestionComments());
						questionModel.setSectionId(question.getSectionId());
						CRFQuestionsEntity crfQuestionsEntity = new CRFQuestionsEntity();

						crfQuestionsEntity = crfQuestionDAO.findBySectionQuestionAndCategory(patientId,
								question.getQuestionId(), categoryId);
						if (crfQuestionsEntity != null) {
							questionModel.setAnswer(crfQuestionsEntity.getAnswer());
							questionModel.setRemarks(crfQuestionsEntity.getRemarks());
						} else {
							questionModel.setAnswer("");
							questionModel.setRemarks("");
						}

						List<QueriesEntity> queryEnt = queryDAO.findByPatientVisitQuestionId(categoryId,
								question.getQuestionId(), patientId, "CLOSED");
						if (queryEnt.size() > 0) {
							questionModel.setOptions("Query Raised");
						} else
							questionModel.setOptions("No Queries");
						questionmodels.add(questionModel);
					}
				}

				model.setQuestions(questionmodels);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public ZoneReportModel findAllZoneReport() {
		ZoneReportModel model = new ZoneReportModel();
		try {
			int eastSiteCount = 0;
			int westSiteCount = 0;
			int northSiteCount = 0;
			int southSiteCount = 0;
			int eastPatientCount = 0;
			int westPatientCount = 0;
			int northPatientCount = 0;
			int southPatientCount = 0;

			List<TrailSiteEntity> siteEntities = trailSiteDAO.findAll();
			for (TrailSiteEntity siteEnt : siteEntities) {
				if (siteEnt.getZone().equals("East")) {
					eastSiteCount = eastSiteCount + 1;
					List<StudyPatientsEntity> patEntities = studyPatientsDAO.findBySiteAndStatusWeb(siteEnt.getId());
					if (patEntities != null)
						eastPatientCount = eastPatientCount + patEntities.size();
				} else if (siteEnt.getZone().equals("West")) {
					westSiteCount = westSiteCount + 1;
					List<StudyPatientsEntity> patEntities = studyPatientsDAO.findBySiteAndStatusWeb(siteEnt.getId());
					if (patEntities != null)
						westPatientCount = westPatientCount + patEntities.size();
				} else if (siteEnt.getZone().equals("North")) {
					northSiteCount = northSiteCount + 1;
					List<StudyPatientsEntity> patEntities = studyPatientsDAO.findBySiteAndStatusWeb(siteEnt.getId());
					if (patEntities != null)
						northPatientCount = northPatientCount + patEntities.size();
				} else if (siteEnt.getZone().equals("South")) {
					southSiteCount = southSiteCount + 1;
					List<StudyPatientsEntity> patEntities = studyPatientsDAO.findBySiteAndStatusWeb(siteEnt.getId());
					if (patEntities != null)
						southPatientCount = southPatientCount + patEntities.size();
				}
			}
			model.setEastSiteCount(eastSiteCount);
			model.setEastPatientCount(eastPatientCount);
			model.setNorthSiteCount(northSiteCount);
			model.setNorthPatientCount(northPatientCount);
			model.setSouthSiteCount(southSiteCount);
			model.setSouthPatientCount(southPatientCount);
			model.setWestSiteCount(westSiteCount);
			model.setWestPatientCount(westPatientCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public ZoneReportModel findAllSiteZoneReport() {
		ZoneReportModel model = new ZoneReportModel();
		try {
			int eastSiteCount = 0;
			int westSiteCount = 0;
			int northSiteCount = 0;
			int southSiteCount = 0;
			int eastPatientCount = 0;
			int westPatientCount = 0;
			int northPatientCount = 0;
			int southPatientCount = 0;

			List<TrailSiteEntity> siteEntities = trailSiteDAO.findAll();
			for (TrailSiteEntity siteEnt : siteEntities) {
				if (siteEnt.getZone().equals("East")) {
					eastSiteCount = eastSiteCount + 1;
				} else if (siteEnt.getZone().equals("West")) {
					westSiteCount = westSiteCount + 1;
				} else if (siteEnt.getZone().equals("North")) {
					northSiteCount = northSiteCount + 1;
				} else if (siteEnt.getZone().equals("South")) {
					southSiteCount = southSiteCount + 1;
				}
			}
			model.setEastSiteCount(eastSiteCount);
			model.setEastPatientCount(eastPatientCount);
			model.setNorthSiteCount(northSiteCount);
			model.setNorthPatientCount(northPatientCount);
			model.setSouthSiteCount(southSiteCount);
			model.setSouthPatientCount(southPatientCount);
			model.setWestSiteCount(westSiteCount);
			model.setWestPatientCount(westPatientCount);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public SiteReportModel findAllSiteReport() {
		SiteReportModel model = new SiteReportModel();
		try {
			int total = 0;
			int enrolled = 0;
			int completed = 0;
			int screenFailure = 0;
			int excluded = 0;
			int discontinued = 0;
			int randomFailure = 0;
			int randomized = 0;
			int other = 0;
			List<StudyPatientsEntity> patEnts = studyPatientsDAO.findAll();
			for (StudyPatientsEntity studyPatientsEntity : patEnts) {
				if (studyPatientsEntity.getStatus().toLowerCase().contains("screen")) {
					screenFailure = screenFailure + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("completed")) {
					completed = completed + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("enrolled")) {
					enrolled = enrolled + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("excluded")) {
					excluded = excluded + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("discontinued")) {
					discontinued = discontinued + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("randomization")) {
					randomFailure = randomFailure + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("other")) {
					other = other + 1;
				}
				if (!studyPatientsEntity.getRandNumber().toLowerCase().equals("none")) {
					randomized = randomized + 1;
				}
			}
			total = completed + enrolled + screenFailure + excluded + discontinued + randomFailure + other;
			model.setCompleted(completed);
			model.setDiscontinued(discontinued);
			model.setEnrolled(enrolled);
			model.setExcluded(excluded);
			model.setOther(other);
			model.setRandomFailure(randomFailure);
			model.setScreenFailure(screenFailure);
			model.setRadomized(randomized);
			model.setTotal(total);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public SiteReportModel findAllSiteReportBySite(Integer siteId) {
		SiteReportModel model = new SiteReportModel();
		try {
			int total = 0;
			int enrolled = 0;
			int completed = 0;
			int screenFailure = 0;
			int excluded = 0;
			int discontinued = 0;
			int randomFailure = 0;
			int other = 0;
			int randomized = 0;
			List<StudyPatientsEntity> patEnts = studyPatientsDAO.findBySite(siteId);
			for (StudyPatientsEntity studyPatientsEntity : patEnts) {
				if (studyPatientsEntity.getStatus().toLowerCase().contains("screen")) {
					screenFailure = screenFailure + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("completed")) {
					completed = completed + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("enrolled")) {
					enrolled = enrolled + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("excluded")) {
					excluded = excluded + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("discontinued")) {
					discontinued = discontinued + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("randomization")) {
					randomFailure = randomFailure + 1;
				}
				if (studyPatientsEntity.getStatus().toLowerCase().contains("other")) {
					other = other + 1;
				}
				if (!studyPatientsEntity.getRandNumber().toLowerCase().equals("none")) {
					randomized = randomized + 1;
				}
			}
			total = completed + enrolled + screenFailure + excluded + discontinued + randomFailure + other;
			model.setCompleted(completed);
			model.setDiscontinued(discontinued);
			model.setEnrolled(enrolled);
			model.setExcluded(excluded);
			model.setOther(other);
			model.setRandomFailure(randomFailure);
			model.setScreenFailure(screenFailure);
			model.setTotal(total);
			model.setRadomized(randomized);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public ZoneReportFilterModel findAllStatesReportBySite(String zone, String category) {
		ZoneReportFilterModel model = new ZoneReportFilterModel();
		try {
			List<TrailSiteEntity> stateListName = trailSiteDAO.findByZonename(zone);

			LinkedHashSet<String> UniqueList = new LinkedHashSet<String>();

			for (int i = 0; i < stateListName.size(); i++) {
				UniqueList.add(stateListName.get(i).getState());
			}

			// Converting LinkedHashSet to List
			List<String> finalList = new ArrayList<String>(UniqueList);

			// Printing list
			List<Integer> countListName = new ArrayList<Integer>();
			List<String> stateList = new ArrayList<String>();

			for (int i = 0; i < finalList.size(); i++) {
				String stateName = finalList.get(i).toString();
				stateList.add(stateName);
				if (category.equals("Site")) {
					Integer siteCount = trailSiteDAO.findByState(finalList.get(i));
					countListName.add(siteCount);
				} else {
					Integer patientCount = studyPatientsDAO.findByState(finalList.get(i));
					countListName.add(patientCount);
				}
			}

			System.out.print(stateList);
			System.out.print(countListName.toString());
			model.setStateList(stateList);
			model.setCountList(countListName);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public Integer findOutcomeReport(String hscrp, String urineAlb, String hba1c, String bmi) {
		Integer outcomeCount = 0;
		try {
			List<String> listOne = crfQuestionDAO.findByhbA1cValue(25, 7); // HbA1c
			List<String> listTwo = crfQuestionDAO.findByUrineAlbumValue(26); // Urine Album
			List<String> listThree = crfQuestionDAO.findByhbA1cValue(27, 2); // hsCRP
			List<String> listFour = studyPatientsDAO.findBMIData(); // BMI
			if (hscrp.equals("Yes") && urineAlb.equals("Yes") && bmi.equals("Yes") && hba1c.equals("Yes")) {
				listTwo.retainAll(listOne);
				listThree.retainAll(listTwo);
				listFour.retainAll(listThree);
				outcomeCount = listFour.size();
			} else if (hscrp.equals("Yes") && urineAlb.equals("Yes") && bmi.equals("Yes")) {
				listThree.retainAll(listTwo);
				listFour.retainAll(listThree);
				outcomeCount = listFour.size();
			} else if (hscrp.equals("Yes") && urineAlb.equals("Yes") && hba1c.equals("Yes")) {
				listThree.retainAll(listTwo);
				listOne.retainAll(listThree);
				outcomeCount = listOne.size();
			} else if (hscrp.equals("Yes") && bmi.equals("Yes") && hba1c.equals("Yes")) {
				listThree.retainAll(listOne);
				listFour.retainAll(listThree);
				outcomeCount = listFour.size();
			} else if (urineAlb.equals("Yes") && bmi.equals("Yes") && hba1c.equals("Yes")) {
				listTwo.retainAll(listOne);
				listFour.retainAll(listTwo);
				outcomeCount = listFour.size();
			} else if (hscrp.equals("Yes") && urineAlb.equals("Yes")) {
				listThree.retainAll(listTwo);
				outcomeCount = listThree.size();
			} else if (hscrp.equals("Yes") && bmi.equals("Yes")) {
				listThree.retainAll(listFour);
				outcomeCount = listThree.size();
			} else if (hscrp.equals("Yes") && hba1c.equals("Yes")) {
				listThree.retainAll(listOne);
				outcomeCount = listThree.size();
			} else if (hba1c.equals("Yes") && bmi.equals("Yes")) {
				listFour.retainAll(listOne);
				outcomeCount = listFour.size();
			} else if (hba1c.equals("Yes") && urineAlb.equals("Yes")) {
				listTwo.retainAll(listOne);
				outcomeCount = listTwo.size();
			} else if (urineAlb.equals("Yes") && bmi.equals("Yes")) {
				listTwo.retainAll(listFour);
				outcomeCount = listTwo.size();
			} else if (hscrp.equals("Yes")) {
				outcomeCount = listThree.size();
			} else if (urineAlb.equals("Yes")) {
				outcomeCount = listTwo.size();
			} else if (hba1c.equals("Yes")) {
				outcomeCount = listOne.size();
			} else if (bmi.equals("Yes")) {
				outcomeCount = listFour.size();
			}
			System.out.print("HBA1C" + listOne.size()); // hba1c
			System.out.print("Urine" + listTwo.size());
			System.out.print("hscrp" + listThree.size()); // hsCRP
			System.out.print("bmi" + listFour.size());
			System.out.print("outcome" + outcomeCount);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return outcomeCount;
	}

	public void updatePatientStatus(String patientId, String status) {
		StudyPatientsEntity patient = studyPatientsDAO.findByPatientId(patientId);
		patient.setStatus(status);
		if (status.equals("VERIFIED")) {
			patient.setCompletedDate(Calendar.getInstance().getTime());
		}
		studyPatientsDAO.merge(patient);

	}

	public List<StudyMobilePatientModel> findAllSubjectsByDate(String startDate, String endDate) {
		List<StudyMobilePatientModel> subjectsList = new ArrayList<StudyMobilePatientModel>();
		try {
			startDate = startDate + " 00:00:00";
			endDate = endDate + " 23:59:59";
			List<StudyPatientsEntity> entities = studyPatientsDAO.findByDate(dateYearFormat.parse(startDate),
					dateYearFormat.parse(endDate));
			if (entities != null) {
				for (StudyPatientsEntity e : entities) {
					StudyMobilePatientModel model = new StudyMobilePatientModel();
					model.setPatientId(e.getPatientId());
					model.setSystemPatId(e.getSystemPatId());
					model.setSerialNumber(e.getSerialNumber());
					model.setInitials(e.getInitials());
					model.setStatus(e.getStatus());
					model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));
					TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(e.getTrailSiteId());
					model.setSiteId(siteEnt.getId());
					model.setSiteName(siteEnt.getSiteName() + " (" + siteEnt.getSiteCode() + ")");
//					List<SourceDocumentsEntity> sourceDocumentsEntities = sourceDocumentDAO
//							.findByCategorypatient(e.getPatientId(), "History,");
//					if (sourceDocumentsEntities.size() > 0) {
//						model.setPresChecked("checked");
//					} else {
//						model.setPresChecked("unchecked");
//					}
//					List<SourceDocumentsEntity> sourceDocumentsEntitiesInv = sourceDocumentDAO
//							.findByCategorypatient(e.getPatientId(), "Lab Reports");
//					if (sourceDocumentsEntitiesInv.size() > 0) {
//						model.setInvChecked("checked");
//					} else {
//						model.setInvChecked("unchecked");
//					}
					subjectsList.add(model);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return subjectsList;
	}

	public List<StudyMobilePatientModel> findAllSubjectsById(String siteId) {
		List<StudyMobilePatientModel> subjectsList = new ArrayList<StudyMobilePatientModel>();
		try {
			List<StudyPatientsEntity> entities = new ArrayList<>();
			if (siteId.contains(",")) {
				String[] siteArr = siteId.split(",");
				for (String string : siteArr) {
					entities.addAll(studyPatientsDAO.findBySite(Integer.parseInt(string)));
				}
			} else {
				entities = studyPatientsDAO.findBySite(Integer.parseInt(siteId));
			}
			if (entities != null) {
				for (StudyPatientsEntity e : entities) {
					StudyMobilePatientModel model = new StudyMobilePatientModel();
					model.setPatientId(e.getPatientId());
					model.setSystemPatId(e.getSystemPatId());
					model.setSerialNumber(e.getSerialNumber());
					model.setStatus(e.getStatus());
					model.setInitials(e.getInitials());
					model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));
					TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(e.getTrailSiteId());
					model.setSiteId(siteEnt.getId());
					model.setSiteName(siteEnt.getSiteName() + " (" + siteEnt.getSiteCode() + ")");
					model.setCrfUrl(e.getFileUrl());
					if (!e.getRandNumber().equals("None")) {
						model.setRandomNumber(e.getRandNumber());
					} else {
						model.setRandomNumber("");
					}
//					List<SourceDocumentsEntity> sourceDocumentsEntities = sourceDocumentDAO
//							.findByPatient(e.getPatientId());
//					if (sourceDocumentsEntities.size() > 0) {
//						model.setPresChecked("checked");
//					} else {
//						model.setPresChecked("unchecked");
//					}
					subjectsList.add(model);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return subjectsList;
	}

	public List<StudyMobilePatientModel> findAllSubjects() {
		List<StudyMobilePatientModel> subjectsList = new ArrayList<StudyMobilePatientModel>();
		try {
			List<StudyPatientsEntity> entities = studyPatientsDAO.findAll();
			if (entities != null) {
				for (StudyPatientsEntity e : entities) {
					StudyMobilePatientModel model = new StudyMobilePatientModel();
					model.setPatientId(e.getPatientId());
					model.setSystemPatId(e.getSystemPatId());
					model.setSerialNumber(e.getSerialNumber());
					model.setStatus(e.getStatus());
					model.setInitials(e.getInitials());
					model.setRegisteredDate(dateYearFormat.format(e.getRegisteredDate()));
					TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(e.getTrailSiteId());
					model.setSiteId(siteEnt.getId());
					model.setSiteName(siteEnt.getSiteName() + " (" + siteEnt.getSiteCode() + ")");
					model.setCrfUrl(e.getFileUrl());
					if (!e.getRandNumber().equals("None")) {
						model.setRandomNumber(e.getRandNumber());
					} else {
						model.setRandomNumber("");
					}
//					List<SourceDocumentsEntity> sourceDocumentsEntities = sourceDocumentDAO
//							.findByPatient(e.getPatientId());
//					if (sourceDocumentsEntities.size() > 0) {
//						model.setPresChecked("checked");
//					} else {
//						model.setPresChecked("unchecked");
//					}
					subjectsList.add(model);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return subjectsList;
	}

	public List<CustomReportModel1> findCustomReport1() {
		List<CustomReportModel1> models = new ArrayList<>();
		try {
			int patCount = studyPatientsDAO.findAll().size();
			List<SectionEntity> sections = sectionDAO.findAll();

			// Cache visit titles so we don't call visitDAO repeatedly for same visitId
			Map<Integer, String> visitTitleCache = new HashMap<>();

			for (SectionEntity sectionEntity : sections) {
				String[] visitIds = sectionEntity.getVisitId().split(",");

				for (String visitIdStr : visitIds) {
					int visitId = Integer.parseInt(visitIdStr.trim());

					CustomReportModel1 model = buildReportModel(sectionEntity, visitId, patCount, visitTitleCache);
					models.add(model);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	private CustomReportModel1 buildReportModel(SectionEntity sectionEntity, int visitId, int patCount,
			Map<Integer, String> visitTitleCache) {
		CustomReportModel1 model = new CustomReportModel1();

		model.setFormName(sectionEntity.getTitle());

		// Reuse visit title if already fetched
		String visitTitle = visitTitleCache.computeIfAbsent(visitId, id -> visitDAO.findByVisitId(id).getTitle());
		model.setVisitName(visitTitle);

		// Data Entry
		int dataEntryComp = crfSectionDAO.findUniquePats(sectionEntity.getSectionId(), visitId).size();
		model.setDataEntryCompleted(dataEntryComp);
		model.setDataEntryPending(patCount - dataEntryComp);

		// SDV
		int sdvComp = crfSectionDAO.findUniquePatsSDV(sectionEntity.getSectionId(), visitId, "Closed").size();
		model.setSdvCompleted(sdvComp);
		model.setSdvPending(patCount - sdvComp);

		// DM Review
		int reviewComp = crfSectionDAO.findUniquePatsReview(sectionEntity.getSectionId(), visitId, "Closed").size();
		model.setDmReviewCompleted(reviewComp);
		model.setDmReviewPending(patCount - reviewComp);

		// Freeze
		int freezeComp = crfSectionDAO.findUniquePatsLock(sectionEntity.getSectionId(), visitId, "Yes").size();
		model.setFreezeCompleted(freezeComp);
		model.setFreezePending(patCount - freezeComp);

		model.setTotalPat(patCount);

		return model;
	}

	public List<CustomReportModel2> findCustomReport2(Integer visitId, Integer siteId) {
		List<CustomReportModel2> models = new ArrayList<>();
		try {
			// 1. Load patients (all or by site)
			List<StudyPatientsEntity> pats = (siteId == 0) ? studyPatientsDAO.findAll()
					: studyPatientsDAO.findBySite(siteId);

			// 2. Load sections for given visit
			List<SectionEntity> sections = sectionDAO.findByVisitId(visitId);

			// 3. Cache site names + visit titles + gender
			Map<Integer, String> siteNameCache = new HashMap<>();
			Map<Integer, String> visitTitleCache = new HashMap<>();
			Map<String, String> genderCache = new HashMap<>();

			for (SectionEntity sectionEntity : sections) {
				for (StudyPatientsEntity patEnt : pats) {
					CustomReportModel2 model = buildReportModel2(sectionEntity, patEnt, visitId, siteNameCache,
							visitTitleCache, genderCache);

					// Section 11 = only Female
					if (sectionEntity.getSectionId() == 13) {
						if ("Female".equalsIgnoreCase(model.getGender())) {
							models.add(model);
						}
					} else {
						models.add(model);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	private CustomReportModel2 buildReportModel2(SectionEntity sectionEntity, StudyPatientsEntity patEnt,
			Integer visitId, Map<Integer, String> siteNameCache, Map<Integer, String> visitTitleCache,
			Map<String, String> genderCache) {
		CustomReportModel2 model = new CustomReportModel2();

		// Patient ID
		model.setPatId(patEnt.getSystemPatId());

		// Investigator / Site name (cached)
		String siteName = siteNameCache.computeIfAbsent(patEnt.getTrailSiteId(),
				id -> trailSiteDAO.findBySiteId(id).getSiteName());
		model.setInvName(siteName);

		// Form + Visit name (cached)
		model.setFormName(sectionEntity.getTitle());
		String[] visitIds = sectionEntity.getVisitId().split(",");
		List<String> titles = new ArrayList<>();

		for (String vId : visitIds) {
			int secVisitId = Integer.parseInt(vId.trim());
			String visitTitle = visitTitleCache.computeIfAbsent(secVisitId,
					id -> visitDAO.findByVisitId(id).getTitle());
			titles.add(visitTitle);
		}

		model.setVisitName(String.join(", ", titles));

		// Gender (lazy cache per patient)
		String gender = genderCache.computeIfAbsent(patEnt.getPatientId(), pid -> {
			List<CRFQuestionsEntity> crfQuestion = crfQuestionDAO.findByQuestionAndPatient(55, pid);
			return crfQuestion.isEmpty() ? "" : crfQuestion.get(0).getAnswer();
		});
		model.setGender(gender);

		// Section Data
		List<CRFSectionsEntity> patCompEnts = (visitId == 0)
				? crfSectionDAO.findBySectionAndPatient(sectionEntity.getSectionId(), patEnt.getPatientId())
				: crfSectionDAO.findByVisitSectionAndPatient(visitId, sectionEntity.getSectionId(),
						patEnt.getPatientId());

		if (patCompEnts.isEmpty()) {
			model.setDataEntry("Incomplete");
			model.setSdv("Incomplete");
			model.setDmReview("Incomplete");
			model.setDmReviewDM("Incomplete");
			model.setFreeze("Incomplete");
		} else {
			CRFSectionsEntity crf = patCompEnts.get(0);

			model.setDataEntry("Completed");
			model.setSdv("Open".equalsIgnoreCase(crf.getSdvCheck()) ? "Incomplete" : "Completed");
			model.setDmReview(crf.getReviewDate() == null ? "Incomplete" : "Completed");
			model.setDmReviewDM(crf.getReviewDateDM() == null ? "Incomplete" : "Completed");
			model.setFreeze(crf.getLockDate() == null ? "Incomplete" : "Completed");
		}

		return model;
	}

	public void updatePatientCRFStatus(Integer categoryId, String status) {
		System.out.print("Test" + status);
		CRFSectionsEntity patient = crfSectionDAO.findByCategoryId(categoryId);
		if (status.equals("true")) {
			patient.setSdvCheck("Closed");
			patient.setSdvDate(Calendar.getInstance().getTime());
		} else {
			patient.setSdvCheck("Open");
		}
		crfSectionDAO.merge(patient);
		List<CRFQuestionsEntity> crfQuests = crfQuestionDAO.findByCategoryId(patient.getSectionId());
		for (CRFQuestionsEntity crfQuest : crfQuests) {
			if (status.equals("true")) {
				crfQuest.setSdvCheck("Closed");
				crfQuest.setSdvDate(Calendar.getInstance().getTime());
			} else {
				crfQuest.setSdvCheck("Open");
			}
			crfQuestionDAO.merge(crfQuest);
		}
	}

	public void updatePatientCRFStatusQuest(Integer categoryId, Integer questionId, String status) {
		System.out.print("Test" + status);
		List<CRFQuestionsEntity> crfQuests = crfQuestionDAO.findByCategoryQuestionId(categoryId, questionId);
		for (CRFQuestionsEntity crfQuest : crfQuests) {
			if (status.equals("true")) {
				crfQuest.setSdvCheck("Closed");
				crfQuest.setSdvDate(Calendar.getInstance().getTime());
			} else {
				crfQuest.setSdvCheck("Open");
			}
			crfQuestionDAO.merge(crfQuest);
		}
	}

	public void updatePatientSDVStatusByVisit(Integer visitId, String status, String patId) {
		List<CRFSectionsEntity> crfSectionsEntities = crfSectionDAO.findByVisitAndPatient(visitId, patId);
		for (CRFSectionsEntity crfSectionsEntity : crfSectionsEntities) {
			if (status.equals("true")) {
				crfSectionsEntity.setSdvCheck("Closed");
				crfSectionsEntity.setSdvDate(Calendar.getInstance().getTime());
			} else {
				crfSectionsEntity.setSdvCheck("Open");
			}
			crfSectionDAO.merge(crfSectionsEntity);
			List<CRFQuestionsEntity> crfQuests = crfQuestionDAO.findByCategoryId(crfSectionsEntity.getSectionId());
			for (CRFQuestionsEntity crfQuest : crfQuests) {
				if (status.equals("true")) {
					crfQuest.setSdvCheck("Closed");
					crfQuest.setSdvDate(Calendar.getInstance().getTime());
				} else {
					crfQuest.setSdvCheck("Open");
				}
				crfQuestionDAO.merge(crfQuest);
			}
		}
	}

	public void updatePatientCRFLockStatus(Integer categoryId, String status) {
		CRFSectionsEntity patient = crfSectionDAO.findByCategoryId(categoryId);
		System.out.print("Lock" + patient.getDataLock());
		if (status.equals("true")) {
			patient.setDataLock("Yes");
			patient.setLockDate(Calendar.getInstance().getTime());
		} else {
			patient.setDataLock("No");
		}
		crfSectionDAO.merge(patient);
	}

	public void updatePatientCRFLockStatusByVisit(Integer visitId, String status, String patId) {
		List<CRFSectionsEntity> crfSectionsEntities = crfSectionDAO.findByVisitAndPatient(visitId, patId);
		for (CRFSectionsEntity crfSectionsEntity : crfSectionsEntities) {
			if (status.equals("true")) {
				crfSectionsEntity.setDataLock("Yes");
				crfSectionsEntity.setLockDate(Calendar.getInstance().getTime());
			} else {
				crfSectionsEntity.setDataLock("No");
			}
			crfSectionDAO.merge(crfSectionsEntity);
		}
	}

	public void updatePatientCRFReviewStatusDM(Integer categoryId, String status) {
		CRFSectionsEntity patient = crfSectionDAO.findByCategoryId(categoryId);
		if (status.equals("true")) {
			patient.setReviewStatusDM("Closed");
			patient.setReviewDateDM(Calendar.getInstance().getTime());
		} else {
			patient.setReviewStatusDM("Open");
		}
		crfSectionDAO.merge(patient);
	}

	public void updatePatientCRFReviewByVisitDM(Integer visitId, String status, String patId) {
		List<CRFSectionsEntity> crfSectionsEntities = crfSectionDAO.findByVisitAndPatient(visitId, patId);
		for (CRFSectionsEntity crfSectionsEntity : crfSectionsEntities) {
			if (status.equals("true")) {
				crfSectionsEntity.setReviewStatusDM("Closed");
				crfSectionsEntity.setReviewDateDM(Calendar.getInstance().getTime());
			} else {
				crfSectionsEntity.setReviewStatusDM("Open");
			}
			crfSectionDAO.merge(crfSectionsEntity);
		}
	}

	public void updatePatientCRFReviewStatus(Integer categoryId, String status) {
		CRFSectionsEntity patient = crfSectionDAO.findByCategoryId(categoryId);
		if (status.equals("true")) {
			patient.setReviewStatus("Closed");
			patient.setReviewDate(Calendar.getInstance().getTime());
		} else {
			patient.setReviewStatus("Open");
		}
		crfSectionDAO.merge(patient);
	}

	public void updatePatientCRFReviewByVisit(Integer visitId, String status, String patId) {
		List<CRFSectionsEntity> crfSectionsEntities = crfSectionDAO.findByVisitAndPatient(visitId, patId);
		for (CRFSectionsEntity crfSectionsEntity : crfSectionsEntities) {
			if (status.equals("true")) {
				crfSectionsEntity.setReviewStatus("Closed");
				crfSectionsEntity.setReviewDate(Calendar.getInstance().getTime());
			} else {
				crfSectionsEntity.setReviewStatus("Open");
			}
			crfSectionDAO.merge(crfSectionsEntity);
		}
	}

	public List<SectionModel> getPatientDairyDataBydates(String patientId, String fromDate, String toDate) {
		List<SectionModel> patientDairyList = new ArrayList<SectionModel>();
		try {
			SimpleDateFormat dmyFormat = new SimpleDateFormat("yyyy-MM-dd");
			System.out.print("Date" + dmyFormat.parse(fromDate) + ":" + dmyFormat.parse(toDate));
			List<CRFSectionsEntity> entities = crfSectionDAO.findByPatientAndDate(patientId, dmyFormat.parse(fromDate),
					dmyFormat.parse(toDate));
			if (entities != null) {
				for (CRFSectionsEntity e : entities) {
					if (e.getStudySectionId() == 19 || e.getStudySectionId() == 20 || e.getStudySectionId() == 21
							|| e.getStudySectionId() == 32) {
						SectionModel model = new SectionModel();
						model.setCreatedDate(dmyFormat.format(e.getCreatedDate()));
						model.setSectionId(e.getSectionId());
						model.setTitle(e.getTitle());
						model.setFillStatus("SUBMITTED");
						model.setVisitId(e.getVisitId().toString());
						model.setStudySectionId(e.getStudySectionId());
						patientDairyList.add(model);
					}
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return patientDairyList;
	}

	public boolean generatePdf(String patId, Integer userId) {
		boolean status = false;
		List<QueriesEntity> queriList = queryDAO.findByPatientStatusNot(patId, "CLOSED");
		if (queriList.size() == 0) {
			myService.processQueryDownload(patId + "," + userId, "patientpdf", "", "", "", "", userId,
					new DownloadLogsEntity());
			status = true;
		}
		return status;
	}

	public String getImagePDF(String patId, Integer userId) {

		StudyPatientsEntity studyPat = studyPatientsDAO.findByPatientId(patId);
		language = studyPat.getLanguage();
		String icfUrl = "";
		String displayUrl = "https://edc.cliniv.ai/data/files/orcimed/elu42/PatientCRF.pdf";
		int xPosPi = 210;
		String patName = studyPat.getInitials();
		TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(studyPat.getTrailSiteId());
		String siteName = siteEnt.getSiteName() + " (" + siteEnt.getSiteCode() + ")";
		SiteUsersEntity siteUser = siteUserDAO.findBySiteIdAndQualification(siteEnt.getId(), "INV");
		String piName = userDAO.findByUserId(siteUser.getUserId()).getFullName();

		try {
			File file = File.createTempFile("temp", ".pdf");
			URI uri = new URI(displayUrl);
			URL url = uri.toURL();
			FileUtils.copyURLToFile(url, file);

			FileOutputStream outputStream = new FileOutputStream(file);
			BufferedInputStream in = new BufferedInputStream(url.openStream());

			Document document = new Document();
			PdfWriter writer = PdfWriter.getInstance(document, outputStream);
			document.open();
			PdfContentByte cb = writer.getDirectContent();

			// Load existing PDF
			PdfReader reader = new PdfReader(in);

			for (int i = 1; i <= reader.getNumberOfPages(); i++) {
				PdfImportedPage page = writer.getImportedPage(reader, i);
				document.newPage();
				if (i == 1) {
					FixText(siteName, xPosPi, 580, writer, 12);
					FixText(piName, xPosPi, 510, writer, 12);
					FixText(patName, xPosPi, 430, writer, 12);
					FixText(studyPat.getSystemPatId() + " (" + studyPat.getStatus() + ")", xPosPi, 360, writer, 12);
					FixText(dateYearFormat.format(studyPat.getRegisteredDate()), xPosPi, 290, writer, 12);
					if (studyPat.getCompletedDate() != null) {
						FixText(dateYearFormat.format(studyPat.getCompletedDate()), xPosPi, 220, writer, 12);
					}
				}
				cb.addTemplate(page, 0, 0);
			}

			PdfStamper stamper = new PdfStamper(reader, outputStream);
			stamper.insertPage(reader.getNumberOfPages() + 1, reader.getPageSize(reader.getNumberOfPages()));
			PdfImportedPage newPage = writer.getImportedPage(reader, reader.getNumberOfPages());
			System.out.print("Page" + newPage.getPageNumber());
			document.newPage();
			cb.addTemplate(newPage, 0, 0);

			document.addTitle(studyPat.getPatientId() + " CRF");
			document.addSubject("Source Document");
			document.addKeywords("Cliniv");
			document.addAuthor("Cliniv Health Tech");
			document.addCreator("Cliniv Health Tech");
			document.addHeader("Cliniv", "Consent Form");

			FixText("Patient Visit Status:", 50, 80, writer, 14);
			generateVisitPdf(patientVisitDAO.findByPatientId(patId), document, userId);

			byte[] byteArray = FileUtils.readFileToByteArray(file);
			System.out.println("PDF:" + file);
			String pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
					studyPat.getMobile() + ".pdf");
			icfUrl = pdfFile;
			if (file.delete()) {
				System.out.println("File deleted successfully");
			} else {
				System.out.println("Failed to delete the file");
			}
			studyPat.setFileUrl(pdfFile);
			studyPatientsDAO.merge(studyPat);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (DocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (URISyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return icfUrl;
	}

	public String getImagePDFEmpty() {
		String icfUrl = "";
		String displayUrl = "https://edc.cliniv.ai/data/files/orcimed/elu42/PatientCRF.pdf";
		int xPosPi = 210;
		try {
			File file = File.createTempFile("temp", ".pdf");
			URI uri = new URI(displayUrl);
			URL url = uri.toURL();
			FileUtils.copyURLToFile(url, file);

			FileOutputStream outputStream = new FileOutputStream(file);
			BufferedInputStream in = new BufferedInputStream(url.openStream());

			Document document = new Document();
			PdfWriter writer = PdfWriter.getInstance(document, outputStream);
			document.open();
			PdfContentByte cb = writer.getDirectContent();

			// Load existing PDF
			PdfReader reader = new PdfReader(in);

			for (int i = 1; i <= reader.getNumberOfPages(); i++) {
				PdfImportedPage page = writer.getImportedPage(reader, i);
				document.newPage();

				cb.addTemplate(page, 0, 0);
			}

			PdfStamper stamper = new PdfStamper(reader, outputStream);
			stamper.insertPage(reader.getNumberOfPages() + 1, reader.getPageSize(reader.getNumberOfPages()));
			PdfImportedPage newPage = writer.getImportedPage(reader, reader.getNumberOfPages());
			System.out.print("Page" + newPage.getPageNumber());
			document.newPage();
			cb.addTemplate(newPage, 0, 0);

			document.addTitle("ELU42 Study CRF");
			document.addSubject("Source Document");
			document.addKeywords("Cliniv");
			document.addAuthor("Cliniv Health Tech");
			document.addCreator("Cliniv Health Tech");
			document.addHeader("Cliniv", "Consent Form");

			FixText("Patient Visit Status:", 50, 80, writer, 14);
			generateVisitPdfEmpty(document);

			byte[] byteArray = FileUtils.readFileToByteArray(file);
			System.out.println("PDF:" + file);
			String pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
					"test.pdf");
			icfUrl = pdfFile;
			if (file.delete()) {
				System.out.println("File deleted successfully");
			} else {
				System.out.println("Failed to delete the file");
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (DocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (URISyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return icfUrl;
	}

	public void generateVisitPdfEmpty(Document document) {
		List<VisitEntity> visits = visitDAO.findAll();
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		try {
			PdfWriter writer = PdfWriter.getInstance(document, out);
			Font headerFont = new Font(Font.FontFamily.TIMES_ROMAN, 20, Font.BOLD);
			Font footerFont = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.ITALIC);

			// Set event for handling header and footer directly in this method
			writer.setPageEvent(new PdfPageEventHelper() {
				@Override
				public void onEndPage(PdfWriter writer, Document document) {
					PdfContentByte cb = writer.getDirectContent();

					// Add Header
					Phrase header = new Phrase("Patient Details", headerFont);
					ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, header,
							(document.right() - document.left()) / 2 + document.leftMargin(), document.top() + 10, 0);

					// Add Footer (Clinivi Health Tech)
					Phrase footer = new Phrase("Clinivi Health Tech", footerFont);
					ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, footer,
							(document.right() - document.left()) / 2 + document.leftMargin(), document.bottom() - 10,
							0);

					// Add page numbers
					ColumnText.showTextAligned(cb, Element.ALIGN_CENTER,
							new Phrase(String.format("Page %d", writer.getPageNumber()), footerFont),
							(document.right() - document.left()) / 2 + document.leftMargin(), document.bottom() - 25,
							0);

					cb.saveState();
					cb.restoreState();
				}
			});
			document.open();
			// User table

			Font headerFontStatus = new Font(Font.FontFamily.TIMES_ROMAN, 20.0f, Font.BOLD, new BaseColor(1, 50, 32));
			Chunk visitChunkStatus = new Chunk("Patient Visit Status:", headerFontStatus);
			Paragraph visitTitleStatus = new Paragraph(visitChunkStatus);
			visitTitleStatus.setAlignment(Element.ALIGN_LEFT);
			// tableTitle.setFont(headerFont);
			document.add(visitTitleStatus);

			document.add(new Paragraph(" "));

			PdfPTable userTable = createVisitTableEmpty(visits);
			userTable.setHeaderRows(1); // Ensure headers repeat on page breaks
			document.add(userTable);
			document.add(new Paragraph(" ")); // Space between tables

			for (VisitEntity visit : visits) {
				Font headerFontNew = new Font(Font.FontFamily.TIMES_ROMAN, 16.0f, Font.BOLD, BaseColor.BLACK);
				Chunk visitChunk = new Chunk(visit.getTitle() + " (" + visit.getDescription() + ")", headerFontNew);
				Paragraph visitTitle = new Paragraph(visitChunk);
				visitTitle.setAlignment(Element.ALIGN_LEFT);
				document.add(visitTitle);
				if (visit.getVisitId() != 0) {
					List<Object[]> entitesNew = sectionDAO.findByVisitIdS(visit.getVisitId());
					for (Object[] e : entitesNew) {
						Integer sectionId = Integer.parseInt(e[0].toString());
						VisitSectionModel modelS = new VisitSectionModel();
						modelS.setSectionId(sectionId);
						modelS.setTitle(e[3].toString());

						Font headerFontSec = new Font(Font.FontFamily.TIMES_ROMAN, 14.0f, Font.BOLD, BaseColor.BLACK);
						Chunk chunkSec = new Chunk(modelS.getTitle(), headerFontSec);
						Paragraph secTitleN = new Paragraph(chunkSec);
						secTitleN.setIndentationLeft(10);
						secTitleN.setAlignment(Element.ALIGN_LEFT);
						document.add(secTitleN);
						document.add(new Paragraph(" ")); // Space between tables
						List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
						List<VisitQuestionModel> questions = new ArrayList<VisitQuestionModel>();
						for (QuestionsEntity qEnt : qEntS) {
							VisitQuestionModel qModel = new VisitQuestionModel();
							qModel.setHeader(qEnt.getHeader());
							qModel.setHeaderTitle(qEnt.getHeaderTitle());
							qModel.setOptions(qEnt.getOptions());
							qModel.setSdtm(qEnt.getSdtm());
							qModel.setQuestionTitle(qEnt.getQuestionTitle());
							qModel.setQuestionType(qEnt.getQuestionType());
							questions.add(qModel);
						}
						modelS.setQuestions(questions);
						PdfPTable sectionTable = createSectionTableEmpty(modelS);
						sectionTable.setHeaderRows(1); // Ensure headers repeat on page breaks
						document.add(sectionTable);
						document.add(new Paragraph(" ")); // Space between tables
					}
				}
			}

			// Additional Forms
			Font headerFontNew = new Font(Font.FontFamily.TIMES_ROMAN, 16.0f, Font.BOLD, BaseColor.BLACK);
			Chunk visitChunk = new Chunk("Additional / Common Forms", headerFontNew);
			Paragraph visitTitle = new Paragraph(visitChunk);
			visitTitle.setAlignment(Element.ALIGN_LEFT);
			document.add(visitTitle);

			List<Object[]> entitesNew = sectionDAO.findByVisitIdS(0);
			for (Object[] e : entitesNew) {
				Integer sectionId = Integer.parseInt(e[0].toString());
				VisitSectionModel modelS = new VisitSectionModel();
				modelS.setSectionId(sectionId);
				modelS.setTitle(e[3].toString());

				Font headerFontSec = new Font(Font.FontFamily.TIMES_ROMAN, 14.0f, Font.BOLD, BaseColor.BLACK);
				Chunk chunkSec = new Chunk(modelS.getTitle(), headerFontSec);
				Paragraph secTitleN = new Paragraph(chunkSec);
				secTitleN.setIndentationLeft(10);
				secTitleN.setAlignment(Element.ALIGN_LEFT);
				document.add(secTitleN);
				document.add(new Paragraph(" ")); // Space between tables
				List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
				List<VisitQuestionModel> questions = new ArrayList<VisitQuestionModel>();
				for (QuestionsEntity qEnt : qEntS) {
					VisitQuestionModel qModel = new VisitQuestionModel();
					qModel.setHeader(qEnt.getHeader());
					qModel.setHeaderTitle(qEnt.getHeaderTitle());
					qModel.setOptions(qEnt.getOptions());
					qModel.setQuestionTitle(qEnt.getQuestionTitle());
					qModel.setQuestionType(qEnt.getQuestionType());
					qModel.setSdtm(qEnt.getSdtm());
					questions.add(qModel);
				}
				modelS.setQuestions(questions);
				PdfPTable sectionTable = createSectionTableEmpty(modelS);
				sectionTable.setHeaderRows(1); // Ensure headers repeat on page breaks
				document.add(sectionTable);
				document.add(new Paragraph(" ")); // Space between tables
			}

			document.close();
		} catch (DocumentException e) {
			e.printStackTrace();
		}
	}

	private PdfPTable createVisitTableEmpty(List<VisitEntity> visits) throws DocumentException {
		// Get the number of columns, excluding security and role fields
		int userTableColumns = 2;
		PdfPTable userTable = new PdfPTable(userTableColumns);
		userTable.setWidthPercentage(100);
		userTable.setWidths(getEqualColumnWidths(userTableColumns));
		Font boldFont = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.BOLD);
		Font smallFont = new Font(Font.FontFamily.TIMES_ROMAN, 10);

		addVisitTableHeadersEmpty(userTable, boldFont);
		userTable.setHeaderRows(1);

		for (VisitEntity visit : visits) {
			addVisitTableDataEmpty(userTable, visit, smallFont);
		}
		return userTable;
	}

	private void addVisitTableHeadersEmpty(PdfPTable table, Font boldFont) {
		addCellToTable(table, "Visit Name", boldFont);
		addCellToTable(table, "Visit Type", boldFont);
	}

	private void addVisitTableDataEmpty(PdfPTable table, VisitEntity visit, Font smallFont) {
		VisitEntity visitEnt = visitDAO.findByVisitId(visit.getVisitId());
		addCellToTable(table, visitEnt.getTitle() != null ? visitEnt.getTitle() : "N/A", smallFont);
		addCellToTable(table, visitEnt.getDescription() != null ? visitEnt.getDescription() : "N/A", smallFont);
	}

	private PdfPTable createSectionTableEmpty(VisitSectionModel sections) throws DocumentException {
		// Get the number of columns, excluding security and role fields
		int userTableColumns = 4;
		PdfPTable userTable = new PdfPTable(userTableColumns);
		userTable.setWidthPercentage(100);
		userTable.setWidths(getEqualColumnWidths(userTableColumns));
		Font boldFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
		Font smallFont = new Font(Font.FontFamily.TIMES_ROMAN, 10);

		addSectionTableHeadersEmpty(userTable, boldFont);
		userTable.setHeaderRows(1);

		for (VisitQuestionModel section : sections.getQuestions()) {
			addSectionTableDataEmpty(userTable, section, smallFont);
		}
		return userTable;
	}

	private void addSectionTableHeadersEmpty(PdfPTable table, Font boldFont) {
		addCellToTable(table, "Question / Field Name", boldFont);
		addCellToTable(table, "Question Type", boldFont);
		addCellToTable(table, "Options", boldFont);
		addCellToTable(table, "Annotation", boldFont);
	}

	private void addSectionTableDataEmpty(PdfPTable table, VisitQuestionModel questions, Font smallFont) {
		addCellToTable(table, questions.getQuestionTitle() != null ? questions.getQuestionTitle() : "N/A", smallFont);
		addCellToTable(table, questions.getQuestionType() != null ? questions.getQuestionType() : "N/A", smallFont);
		addCellToTable(table, questions.getOptions() != null ? questions.getOptions() : "", smallFont);
		addCellToTable(table, questions.getSdtm() != null ? questions.getSdtm() : "", smallFont);
	}

	private static void FixText(String text, int x, int y, PdfWriter writer, int size)
			throws DocumentException, IOException {
		PdfContentByte cb = writer.getDirectContent();
//		registerFont();
		Font font = FontFactory.getFont(BaseFont.TIMES_ROMAN, BaseFont.CP1252, true, 1, Font.BOLD, BaseColor.ORANGE);
		BaseFont bf = font.getBaseFont();
		cb.setFontAndSize(bf, size);
		cb.saveState();
		cb.beginText();
		cb.setTextMatrix(x, y);
		// cb.moveText(x, y);
		cb.showText(text);
		cb.endText();
		cb.restoreState();
	}

	private static void FixItalicText(String text, int x, int y, PdfWriter writer, int size)
			throws DocumentException, IOException {
		PdfContentByte cb = writer.getDirectContent();
//	registerFont();
		Font font = FontFactory.getFont(BaseFont.TIMES_ROMAN, BaseFont.CP1252, true, 1, Font.ITALIC, BaseColor.ORANGE);
		BaseFont bf = font.getBaseFont();
		cb.setFontAndSize(bf, size);
		cb.saveState();
		cb.beginText();
		cb.setTextMatrix(x, y);
		// cb.moveText(x, y);
		cb.showText(text);
		cb.endText();
		cb.restoreState();
	}

	public void generateVisitPdf(List<PatientVisitEntity> visits, Document document, Integer userId) {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		try {
			PdfWriter writer = PdfWriter.getInstance(document, out);
			Font headerFont = new Font(Font.FontFamily.TIMES_ROMAN, 20, Font.BOLD);
			Font footerFont = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.ITALIC);

			// Set event for handling header and footer directly in this method
			writer.setPageEvent(new PdfPageEventHelper() {
				@Override
				public void onEndPage(PdfWriter writer, Document document) {
					PdfContentByte cb = writer.getDirectContent();

					// Add Header
					Phrase header = new Phrase("Patient Details", headerFont);
					ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, header,
							(document.right() - document.left()) / 2 + document.leftMargin(), document.top() + 10, 0);

					// Add Footer (Clinivi Health Tech)
					Phrase footer = new Phrase("Clinivi Health Tech", footerFont);
					ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, footer,
							(document.right() - document.left()) / 2 + document.leftMargin(), document.bottom() - 10,
							0);

					// Add page numbers
					ColumnText.showTextAligned(cb, Element.ALIGN_CENTER,
							new Phrase(String.format("Page %d", writer.getPageNumber()), footerFont),
							(document.right() - document.left()) / 2 + document.leftMargin(), document.bottom() - 25,
							0);

					cb.saveState();
					cb.restoreState();
				}
			});
			document.open();
			// User table

			Font headerFontStatus = new Font(Font.FontFamily.TIMES_ROMAN, 20.0f, Font.BOLD, new BaseColor(1, 50, 32));
			Chunk visitChunkStatus = new Chunk("Patient Visit Status:", headerFontStatus);
			Paragraph visitTitleStatus = new Paragraph(visitChunkStatus);
			visitTitleStatus.setAlignment(Element.ALIGN_LEFT);
			// tableTitle.setFont(headerFont);
			document.add(visitTitleStatus);

			document.add(new Paragraph(" "));

			PdfPTable userTable = createVisitTable(visits);
			userTable.setHeaderRows(1); // Ensure headers repeat on page breaks
			document.add(userTable);
			document.add(new Paragraph(" ")); // Space between tables

			for (PatientVisitEntity visitEnt : visits) {
				if (visitEnt.getStatus().equals("SUBMITTED") || visitEnt.getStatus().equals("OPEN")) {
					VisitEntity visit = visitDAO.findByVisitId(visitEnt.getVisitId());
					Font headerFontNew = new Font(Font.FontFamily.TIMES_ROMAN, 16.0f, Font.BOLD, BaseColor.BLACK);
					Chunk visitChunk = new Chunk(visit.getTitle() + " (" + visit.getDescription() + ")", headerFontNew);
					Paragraph visitTitle = new Paragraph(visitChunk);
					visitTitle.setAlignment(Element.ALIGN_LEFT);
					document.add(visitTitle);
					List<Object[]> entitesNew = sectionDAO.findByVisitIdS(visitEnt.getVisitId());
					for (Object[] e : entitesNew) {
						Integer sectionId = Integer.parseInt(e[0].toString());
						List<CRFSectionsEntity> secEnts = crfSectionDAO.findByVisitSectionAndPatient(visit.getVisitId(),
								sectionId, visitEnt.getPatientId());
						if (secEnts.size() > 0) {
							for (CRFSectionsEntity secEnt : secEnts) {
								CRFSectionModelN modelS = new CRFSectionModelN();
								modelS.setSectionId(secEnt.getStudySectionId());
								modelS.setTitle(e[3].toString());

								Font headerFontSec = new Font(Font.FontFamily.TIMES_ROMAN, 14.0f, Font.BOLD,
										BaseColor.BLACK);
								Chunk chunkSec = new Chunk(modelS.getTitle() + " (Submitted Date: "
										+ dateFormat.format(secEnt.getCreatedDate()) + ")", headerFontSec);
								Paragraph secTitleN = new Paragraph(chunkSec);
								secTitleN.setIndentationLeft(10);
								secTitleN.setAlignment(Element.ALIGN_LEFT);
								document.add(secTitleN);
								document.add(new Paragraph(" ")); // Space between tables
								List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
								List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
								for (QuestionsEntity qEnt : qEntS) {
									CRFQuestionModel qModel = new CRFQuestionModel();
									List<CRFQuestionsEntity> qEntities = crfQuestionDAO
											.findByCategoryQuestionId(secEnt.getSectionId(), qEnt.getQuestionId());
									List<CRFQuestionModel> answers = new ArrayList<CRFQuestionModel>();
									for (CRFQuestionsEntity qEntN : qEntities) {
										CRFQuestionModel qModelN = new CRFQuestionModel();
										qModelN.setAnswer(qEntN.getAnswer());
										qModelN.setQuestionId(qEnt.getQuestionId());
										qModelN.setPatientId(qEntN.getPatientId());
										qModelN.setSectionId(qEnt.getSectionId());
										answers.add(qModelN);
									}
									qModel.setQuestionId(qEnt.getQuestionId());
									qModel.setTitle(qEnt.getQuestionTitle());
									qModel.setSdtm(qEnt.getSdtm());
									qModel.setSectionId(secEnt.getStudySectionId());
									qModel.setAnswers(answers);
									questions.add(qModel);
								}
								modelS.setQuestions(questions);
								PdfPTable sectionTable = createSectionTable(modelS);
								sectionTable.setHeaderRows(1); // Ensure headers repeat on page breaks
								document.add(sectionTable);
								document.add(new Paragraph(" ")); // Space between tables
							}
						}
					}
				}
			}

			// Additional Forms
			Font headerFontNew = new Font(Font.FontFamily.TIMES_ROMAN, 16.0f, Font.BOLD, BaseColor.BLACK);
			Chunk visitChunk = new Chunk("Additional / Common Forms", headerFontNew);
			Paragraph visitTitle = new Paragraph(visitChunk);
			visitTitle.setAlignment(Element.ALIGN_LEFT);
			document.add(visitTitle);

			List<Object[]> entitesNew = sectionDAO.findByVisitIdS(0);
			for (Object[] e : entitesNew) {

				Integer sectionId = Integer.parseInt(e[0].toString());
				// String visitType = e[5].toString();

				List<CRFSectionsEntity> secEnts = crfSectionDAO.findBySectionAndPatient(sectionId,
						visits.get(0).getPatientId());
				System.out.print("Addition:" + secEnts.size());
				if (secEnts.size() > 0) {
					for (CRFSectionsEntity secEnt : secEnts) {
						System.out.print("DataCheck:" + secEnt.getCreatedDate());
						CRFSectionModelN modelS = new CRFSectionModelN();
						modelS.setSectionId(secEnt.getStudySectionId());
						modelS.setTitle(e[3].toString());

						Font headerFontSec = new Font(Font.FontFamily.TIMES_ROMAN, 14.0f, Font.BOLD, BaseColor.BLACK);
						Chunk chunkSec = new Chunk(modelS.getTitle() + " (Submitted Date: "
								+ dateFormat.format(secEnt.getCreatedDate()) + ")", headerFontSec);
						Paragraph secTitleN = new Paragraph(chunkSec);
						secTitleN.setIndentationLeft(10);
						secTitleN.setAlignment(Element.ALIGN_LEFT);
						document.add(secTitleN);
						document.add(new Paragraph(" ")); // Space between tables
						List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
						List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
						for (QuestionsEntity qEnt : qEntS) {
							CRFQuestionModel qModel = new CRFQuestionModel();
							List<CRFQuestionsEntity> qEntities = crfQuestionDAO
									.findByCategoryQuestionId(secEnt.getSectionId(), qEnt.getQuestionId());
							List<CRFQuestionModel> answers = new ArrayList<CRFQuestionModel>();
							for (CRFQuestionsEntity qEntN : qEntities) {
								CRFQuestionModel qModelN = new CRFQuestionModel();
								qModelN.setAnswer(qEntN.getAnswer());
								qModelN.setQuestionId(qEnt.getQuestionId());
								qModelN.setPatientId(qEntN.getPatientId());
								answers.add(qModelN);
							}
							qModel.setQuestionId(qEnt.getQuestionId());
							qModel.setTitle(qEnt.getQuestionTitle());
							qModel.setSdtm(qEnt.getSdtm());
							qModel.setAnswers(answers);
							questions.add(qModel);
						}
						modelS.setQuestions(questions);
						PdfPTable sectionTable = createSectionTable(modelS);
						sectionTable.setHeaderRows(1); // Ensure headers repeat on page breaks
						document.add(sectionTable);
						document.add(new Paragraph(" ")); // Space between tables
					}
				}

			}
			UserEntity user = userDAO.findByUserId(userId);
			Font headerFontNew1 = new Font(Font.FontFamily.TIMES_ROMAN, 14.0f, Font.ITALIC, BaseColor.BLACK);
			Chunk visitChunk1 = new Chunk("Electonically Signed By " + user.getFullName() + " at "
					+ dateYearFormat.format(Calendar.getInstance().getTime()), headerFontNew1);
			Paragraph visitTitle1 = new Paragraph(visitChunk1);
			visitTitle1.setAlignment(Element.ALIGN_LEFT);
			document.add(visitTitle1);

			Font headerFontNote = new Font(Font.FontFamily.TIMES_ROMAN, 14.0f, Font.ITALIC, BaseColor.BLACK);
			Chunk visitChunkNote = new Chunk("Note: This is a system generated document. No signature is required.",
					headerFontNote);
			Paragraph visitTitleNote = new Paragraph(visitChunkNote);
			visitTitleNote.setAlignment(Element.ALIGN_LEFT);
			document.add(visitTitleNote);

			document.close();
		} catch (DocumentException e) {
			e.printStackTrace();
		}
	}

	private PdfPTable createVisitTable(List<PatientVisitEntity> visits) throws DocumentException {
		// Get the number of columns, excluding security and role fields
		int userTableColumns = 3;
		PdfPTable userTable = new PdfPTable(userTableColumns);
		userTable.setWidthPercentage(100);
		userTable.setWidths(getEqualColumnWidths(userTableColumns));
		Font boldFont = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.BOLD);
		Font smallFont = new Font(Font.FontFamily.TIMES_ROMAN, 10);

		addVisitTableHeaders(userTable, boldFont);
		userTable.setHeaderRows(1);

		for (PatientVisitEntity visit : visits) {
			addVisitTableData(userTable, visit, smallFont);
		}
		return userTable;
	}

	private void addVisitTableHeaders(PdfPTable table, Font boldFont) {
		addCellToTable(table, "Visit Name", boldFont);
		addCellToTable(table, "Visit Type", boldFont);
		addCellToTable(table, "Fill Status", boldFont);
	}

	private void addVisitTableData(PdfPTable table, PatientVisitEntity visit, Font smallFont) {
		VisitEntity visitEnt = visitDAO.findByVisitId(visit.getVisitId());
		addCellToTable(table, visitEnt.getTitle() != null ? visitEnt.getTitle() : "N/A", smallFont);
		addCellToTable(table, visitEnt.getDescription() != null ? visitEnt.getDescription() : "N/A", smallFont);
		addCellToTable(table, visit.getStatus() != null ? visit.getStatus() : "N/A", smallFont);
	}

	private PdfPTable createSectionTable(CRFSectionModelN sections) throws DocumentException {
		// Get the number of columns, excluding security and role fields
		int userTableColumns = 3;
		PdfPTable userTable = new PdfPTable(userTableColumns);
		userTable.setWidthPercentage(100);
		userTable.setWidths(getEqualColumnWidths(userTableColumns));
		Font boldFont = new Font(Font.FontFamily.TIMES_ROMAN, 10, Font.BOLD);
		Font smallFont = new Font(Font.FontFamily.TIMES_ROMAN, 10);

		addSectionTableHeaders(userTable, boldFont);
		userTable.setHeaderRows(1);

		for (CRFQuestionModel section : sections.getQuestions()) {
			addSectionTableData(userTable, section, smallFont);
		}
		return userTable;
	}

	private void addSectionTableHeaders(PdfPTable table, Font boldFont) {
		addCellToTable(table, "Question / Field Name", boldFont);
		addCellToTable(table, "User Input", boldFont);
		addCellToTable(table, "Annotation", boldFont);
	}

	private void addSectionTableData(PdfPTable table, CRFQuestionModel questions, Font smallFont) {
		for (CRFQuestionModel answers : questions.getAnswers()) {
			addCellToTable(table, questions.getTitle() != null ? questions.getTitle() : "N/A", smallFont);
			addCellToTable(table, answers.getAnswer() != null ? answers.getAnswer() : "N/A", smallFont);
			addCellToTable(table, questions.getSdtm() != null ? questions.getSdtm() : "N/A", smallFont);
		}
	}

	private void addCellToTable(PdfPTable table, String text, Font font) {
		// String filePath = "http://localhost:8080/ELU42/resources/fonts/marathi.ttf";
		// BaseFont unicode = BaseFont.createFont(filePath, BaseFont.IDENTITY_H,
		// BaseFont.EMBEDDED);
		FontSelector selector = new FontSelector();
		selector.addFont(FontFactory.getFont(FontFactory.TIMES_ROMAN, 10));
		// if (language.equals("English")) {
		// selector.addFont(FontFactory.getFont(FontFactory.TIMES_ROMAN, 10));
		// } else {
		// selector.addFont(new Font(unicode));
		// }
		Phrase ph = selector.process(text);
		PdfPCell cell = new PdfPCell(ph);
		cell.setPadding(5);
		table.addCell(cell);

	}

	public String getAbsolutePath(String fileName) throws IOException {
		return Thread.currentThread().getContextClassLoader().getResource(fileName).getFile();
	}

	private int[] getEqualColumnWidths(int columnCount) {
		int[] widths = new int[columnCount];
		for (int i = 0; i < columnCount; i++) {
			widths[i] = 1; // Set equal widths for all columns
		}
		return widths;
	}

	public List<SiteModelReportSummary> findAllSiteReportModel() {
		List<SiteModelReportSummary> model = new ArrayList<>();
		try {
			List<String> fromDateArr = new ArrayList<>();
			List<String> toDateArr = new ArrayList<>();
//			fromDateArr.add("2024-10-16");
//			toDateArr.add("2024-10-22");
			fromDateArr.add("2024-11-13");
			toDateArr.add("2024-11-19");
			for (int i = 0; i < toDateArr.size(); i++) {
				Date toDateP = dateFormat.parse(toDateArr.get(toDateArr.size() - 1));
//				Date fromDateP = dateFormat.parse(fromDateArr.get(fromDateArr.size()-1));
				Date curreDate = new Date();
				if (toDateP.before(curreDate)) {
					long ltime = toDateP.getTime() + 7 * 24 * 60 * 60 * 1000;
					Date today7 = new Date(ltime);
					toDateArr.add(dateFormat.format(today7));
					long ltimeF = toDateP.getTime() + 1 * 24 * 60 * 60 * 1000;
					Date today7F = new Date(ltimeF);
					fromDateArr.add(dateFormat.format(today7F));
				}
			}
			List<TrailSiteEntity> entities = trailSiteDAO.findAll();
//			List<TrailSiteEntity> entities = new ArrayList<>();
//			TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(1);
//			entities.add(siteEnt);
			for (TrailSiteEntity trailSiteEntity : entities) {
				SiteModelReportSummary modelReport = new SiteModelReportSummary();
				modelReport.setSiteCode(trailSiteEntity.getSiteCode());
				Integer totscreenFailureExp = 0;
				Integer totscreenExp = 0;
				Integer totscreenFailureAct = 0;
				Integer totrandomizationExp = 0;
				Integer totrandomizationAct = 0;
				Integer totrandomizationFail = 0;
				Integer totdiscontinuedScr = 0;
				Integer totdiscontinuedRan = 0;
				Integer totvisit3Count = 0;
				Integer totvisit4Count = 0;
				Integer totaeCount = 0;
				Integer totPatientCount = 0;
				List<StudyPatientsEntity> patEntsMaster = new ArrayList<>();
				List<SiteReportSummaryDetails> summaryList = new ArrayList<>();
				for (int i = 0; i < fromDateArr.size(); i++) {
					SiteReportSummaryDetails summary = new SiteReportSummaryDetails();
					Integer patientCount = 0;
					Integer enrolled = 0;
					Integer screenFailureExp = 0;
					Integer screenExp = 3;
					Integer screenFailureAct = 0;
					Integer randomizationExp = 0;
					Integer randomizationAct = 0;
					Integer randomizationFail = 0;
					Integer discontinuedScr = 0;
					Integer discontinuedRan = 0;
					Integer visit3Count = 0;
					Integer visit4Count = 0;
					Integer aeCount = 0;
					List<StudyPatientsEntity> patEnts = studyPatientsDAO.findBySiteDate(
							dateYearFormat.parse(fromDateArr.get(i) + " 00:00:00"),
							dateFormat.parse(toDateArr.get(i) + " 23:59:59"), trailSiteEntity.getId());
					patientCount = patEnts.size();
					patEntsMaster.addAll(patEnts);
					for (StudyPatientsEntity studyPatientsEntity : patEnts) {
						if (studyPatientsEntity.getStatus().toLowerCase().contains("screen")) {
							screenFailureAct = screenFailureAct + 1;
						}
						if (studyPatientsEntity.getStatus().toLowerCase().contains("enrolled")) {
							enrolled = enrolled + 1;
						}
						if (studyPatientsEntity.getStatus().toLowerCase().contains("randomization")) {
							randomizationFail = randomizationFail + 1;
						}
						if (studyPatientsEntity.getStatus().toLowerCase().contains("discontinued")) {
							List<CRFSectionsEntity> crfSec = crfSectionDAO.findByVisitSectionAndPatientDates(1, 12,
									studyPatientsEntity.getPatientId(),
									dateYearFormat.parse(fromDateArr.get(i) + " 00:00:00"),
									dateFormat.parse(toDateArr.get(i) + " 23:59:59"));
							if (crfSec.size() > 0) {
								discontinuedScr = discontinuedScr + 1;
							}
							List<CRFSectionsEntity> crfSecV2 = crfSectionDAO.findByVisitSectionAndPatientDates(2, 12,
									studyPatientsEntity.getPatientId(),
									dateYearFormat.parse(fromDateArr.get(i) + " 00:00:00"),
									dateFormat.parse(toDateArr.get(i) + " 23:59:59"));
							if (crfSecV2.size() > 0) {
								discontinuedRan = discontinuedRan + 1;
							}
						}

						PatientVisitEntity visitEnt3 = patientVisitDAO
								.findByPatientAndVisitId(studyPatientsEntity.getPatientId(), 3);
						if (visitEnt3.getStatus().equals("SUBMITTED")) {
							visit3Count = visit3Count + 1;
						}
						PatientVisitEntity visitEnt4 = patientVisitDAO
								.findByPatientAndVisitId(studyPatientsEntity.getPatientId(), 4);
						if (visitEnt4.getStatus().equals("SUBMITTED")) {
							visit4Count = visit4Count + 1;
						}
						List<CRFSectionsEntity> crfSecAE = crfSectionDAO.findBySectionAndPatient(23,
								studyPatientsEntity.getPatientId());
						if (crfSecAE.size() > 0) {
							aeCount = aeCount + 1;
						}
					}
					for (StudyPatientsEntity patEnt : patEntsMaster) {
						List<CRFSectionsEntity> crfSec = crfSectionDAO.findByVisitSectionAndPatientDates(2, 15,
								patEnt.getPatientId(), dateYearFormat.parse(fromDateArr.get(i) + " 00:00:00"),
								dateFormat.parse(toDateArr.get(i) + " 23:59:59"));
						if (crfSec.size() > 0) {
							randomizationAct = randomizationAct + 1;
						}
					}
//					System.out.print("Pat" + studyPatientsEntity.getPatientId() + fromDateArr.get(i));
					if (i == 0) {
						screenExp = 3;
						screenFailureExp = Integer.parseInt(String.format("%.0f", (screenExp * 0.2)));
						randomizationExp = 0;
					} else if (i == 1) {
						screenExp = 3 + (summaryList.get(i - 1).getScreenExp() - summaryList.get(i - 1).getEnrolled());
						screenFailureExp = Integer.parseInt(String.format("%.0f", (screenExp * 0.2)));
						randomizationExp = 0;
					} else if (i > 1) {
						screenExp = 3 + (summaryList.get(i - 1).getScreenExp() - summaryList.get(i - 1).getEnrolled());
						int scrExp = summaryList.get(i - 2).getScreenExp();
						screenFailureExp = Integer.parseInt(String.format("%.0f", (screenExp * 0.2)));
						randomizationExp = Integer.parseInt(String.format("%.0f", (scrExp * 0.8)));
					}
					summary.setScreenExp(screenExp);
					summary.setScreenFailureExp(screenFailureExp);
					summary.setPatientCount(patientCount);
					summary.setScreenFailureAct(screenFailureAct);
					summary.setAeCount(aeCount);
					summary.setDiscontinuedRan(discontinuedRan);
					summary.setDiscontinuedScr(discontinuedScr);
					summary.setRandomizationAct(randomizationAct);
					summary.setEnrolled(patientCount);
					summary.setVisit3Count(visit3Count);
					summary.setVisit4Count(visit4Count);
					summary.setRandomizationExp(randomizationExp);
					summary.setRandomizationFail(randomizationFail);
					summary.setFromDate(fromDateArr.get(i));
					summary.setToDate(toDateArr.get(i));
//					totscreenFailureExp = totscreenFailureExp + screenFailureExp;
					totscreenExp = totscreenExp + screenExp;
					totscreenFailureAct = totscreenFailureAct + screenFailureAct;
//					totrandomizationExp = totrandomizationExp + randomizationExp;
					totrandomizationAct = totrandomizationAct + randomizationAct;
					totrandomizationFail = totrandomizationFail + randomizationFail;
					totdiscontinuedScr = totdiscontinuedScr + discontinuedScr;
					totdiscontinuedRan = totdiscontinuedRan + discontinuedRan;
					totvisit3Count = totvisit3Count + visit3Count;
					totvisit4Count = totvisit4Count + visit4Count;
					totaeCount = totaeCount + aeCount;
					totPatientCount = totPatientCount + patientCount;
					summaryList.add(summary);
				}
				int waitingRand = totPatientCount - (totrandomizationAct + totscreenFailureAct + totdiscontinuedScr);
				modelReport.setScreenExp(fromDateArr.size() * 3);
				totscreenFailureExp = Integer.parseInt(String.format("%.0f", (modelReport.getScreenExp() * 0.2)));
				totrandomizationExp = Integer.parseInt(String.format("%.0f", (modelReport.getScreenExp() * 0.8)));
				modelReport.setScreenFailureExp(totscreenFailureExp);
				modelReport.setEnrolled(totPatientCount);
				modelReport.setScreenFailureAct(totscreenFailureAct);
				modelReport.setRandomizationExp(totrandomizationExp);
				modelReport.setRandomizationAct(totrandomizationAct);
				modelReport.setRandomizationFail(totrandomizationFail);
				modelReport.setDiscontinuedScr(totdiscontinuedScr);
				modelReport.setDiscontinuedRan(totdiscontinuedRan);
				modelReport.setVisit3Count(totvisit3Count);
				modelReport.setVisit4Count(totvisit4Count);
				modelReport.setAeCount(totaeCount);
				modelReport.setSummaryList(summaryList);
				modelReport.setWaitingRand(waitingRand);
				model.add(modelReport);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public List<SiteModelReportSummary> findAllDiaryReportModel() {
		List<SiteModelReportSummary> model = new ArrayList<>();
		try {
			List<StudyPatientsEntity> patEntS = studyPatientsDAO.findAll();
//			List<StudyPatientsEntity> patEntS = new ArrayList<>();
//			patEntS.add(studyPatientsDAO.findByPatientId("01051"));
			for (StudyPatientsEntity patEnt : patEntS) {
				SiteModelReportSummary modelReport = new SiteModelReportSummary();
				Integer submissions = 0;
				Integer cryingCount = 0;
				Integer fussingCount = 0;
				String totalDuration = "";
				long totalDurationH = 0;
				long totalDurationM = 0;
				long finalHours = 0;
				long finalMinutes = 0;
				Integer rmTaken = 0;
				Integer rmDrops = 0;
				List<CRFSectionsEntity> crfsecEnts = crfSectionDAO.findBySectionAndPatient(32, patEnt.getPatientId());
				submissions = crfsecEnts.size();
				List<SiteReportSummaryDetails> summaryList = new ArrayList<>();
				for (CRFSectionsEntity crfSecEnt : crfsecEnts) {
					SiteReportSummaryDetails summary = new SiteReportSummaryDetails();
					String startTime = "";
					List<CRFQuestionsEntity> crfQuestEnt = crfQuestionDAO.findByCategoryId(crfSecEnt.getSectionId());
					for (int i = 0; i < crfQuestEnt.size(); i++) {
						if (crfQuestEnt.get(i).getQuestionId() == 305) {
							if (crfQuestEnt.get(i).getAnswer().equals("crying")) {
								cryingCount = cryingCount + 1;
							} else {
								fussingCount = fussingCount + 1;
							}
							summary.setToDate(crfQuestEnt.get(i).getAnswer());
						}
						if (crfQuestEnt.get(i).getQuestionId() == 306) {
							summary.setFromDate(crfQuestEnt.get(i).getAnswer());
						} else if (crfQuestEnt.get(i).getQuestionId() == 309) {
							if (crfQuestEnt.get(i).getAnswer().equals("Yes")) {
								rmTaken = rmTaken + 1;
								summary.setAeCount(rmTaken);
							}
						} else if (crfQuestEnt.get(i).getQuestionId() == 310) {
							if (crfQuestEnt.get(i).getAnswer().length() > 0) {
								rmDrops = rmDrops + Integer.parseInt(crfQuestEnt.get(i).getAnswer());
								summary.setEnrolled(rmDrops);
							}
						} else if (crfQuestEnt.get(i).getQuestionId() == 307) {
							startTime = crfQuestEnt.get(i).getAnswer();
						} else if (crfQuestEnt.get(i).getQuestionId() == 308) {
							String endTime = crfQuestEnt.get(i).getAnswer();
							DateFormat dateFormatT = new SimpleDateFormat("hh:mm a");
							Date date1T = dateFormatT.parse(startTime);
							Date date2T = dateFormatT.parse(endTime);
							long diffT = date2T.getTime() - date1T.getTime();
							long diffHours = diffT / (60 * 60 * 1000);
							totalDurationH = totalDurationH + diffHours;
							long diffMinutes = diffT / (60 * 1000) % 60;
							totalDurationM = totalDurationM + diffMinutes;
							long hours = totalDurationM / 60;
							finalHours = totalDurationH + hours;
							finalMinutes = totalDurationM % 60;
							summary.setDurationTest(diffHours + "." + diffMinutes + " Hours");
						}
					}
					summaryList.add(summary);
				}
				System.out.print("Hours" + finalHours);
				System.out.print("Minutes" + finalMinutes);
				totalDuration = finalHours + "." + finalMinutes + " Hours";

				modelReport.setSiteCode(patEnt.getPatientId());
				modelReport.setPatientCount(submissions); // Total Submitted Count
				modelReport.setEnrolled(cryingCount); // Crying Count
				modelReport.setScreenExp(fussingCount); // Fussing Count
				modelReport.setRemarks(totalDuration); // Total Duration
				modelReport.setRandomizationFail(rmTaken);
				modelReport.setScreenFailureAct(rmDrops);
				modelReport.setSummaryList(summaryList);
				model.add(modelReport);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public boolean addNewVisit(String patientId, Integer userId) {
		boolean status = false;
		try {
			List<PatientVisitEntity> entities = patientVisitDAO.findByPatientId(patientId);
			PatientVisitEntity visitEnt = new PatientVisitEntity();
			Integer visitId = 1000 + entities.size() + 2;
			visitEnt.setVisitId(visitId);
			visitEnt.setCreatedDate(Calendar.getInstance().getTime());
			visitEnt.setPatientId(patientId);
			visitEnt.setStatus("OPEN");
			visitEnt.setApprovalStatus("OPEN");
			visitEnt.setUserId(userId);
			patientVisitDAO.persist(visitEnt);
			status = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}
}
