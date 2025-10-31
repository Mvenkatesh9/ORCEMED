package com.clinivapps.service;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.transaction.Transactional;
import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import com.clinivapps.dao.CRFQuestionDAO;
import com.clinivapps.dao.CRFSectionDAO;
import com.clinivapps.dao.DownloadLogsDAO;
import com.clinivapps.dao.LogReportDAO;
import com.clinivapps.dao.PatientVisitDAO;
import com.clinivapps.dao.QueryDAO;
import com.clinivapps.dao.QueryDetailsDAO;
import com.clinivapps.dao.QuestionDAO;
import com.clinivapps.dao.RoleDAO;
import com.clinivapps.dao.SectionDAO;
import com.clinivapps.dao.SiteUserDAO;
import com.clinivapps.dao.StudyPatientsDAO;
import com.clinivapps.dao.TrailSiteDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.dao.VisitDAO;
import com.clinivapps.entity.CRFQuestionsEntity;
import com.clinivapps.entity.CRFSectionsEntity;
import com.clinivapps.entity.DownloadLogsEntity;
import com.clinivapps.entity.LogReportEntity;
import com.clinivapps.entity.PatientVisitEntity;
import com.clinivapps.entity.QueriesEntity;
import com.clinivapps.entity.QueryDetailsEntity;
import com.clinivapps.entity.QuestionsEntity;
import com.clinivapps.entity.RoleEntity;
import com.clinivapps.entity.SectionEntity;
import com.clinivapps.entity.SiteUsersEntity;
import com.clinivapps.entity.StudyPatientsEntity;
import com.clinivapps.entity.TrailSiteEntity;
import com.clinivapps.entity.UserEntity;
import com.clinivapps.entity.VisitEntity;
import com.clinivapps.model.CRFQuestionModel;
import com.clinivapps.model.CRFSectionModelN;
import com.clinivapps.model.ConsolidatedReportModel;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.QueryDownloadModel;
import com.clinivapps.util.ClinIVProperty;
import com.clinivapps.util.FileUtil;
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
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfImportedPage;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class MyServiceBack {

	@Autowired
	UserDAO userDAO;

	@Autowired
	LogReportDAO logReportDAO;

	@Autowired
	StudyPatientsDAO studyPatientsDAO;

	@Autowired
	SiteUserDAO siteUserDAO;

	@Autowired
	QuestionDAO questionDAO;

	@Autowired
	CRFSectionDAO crfSectionDAO;

	@Autowired
	CRFQuestionDAO crfQuestionsDAO;

	@Autowired
	SectionDAO secDAO;

	@Autowired
	VisitDAO visitDAO;

	@Autowired
	QueryDetailsDAO queryDetailsDAO;

	@Autowired
	QueryDAO queryDAO;

	@Autowired
	DownloadLogsDAO downloadLogsDAO;

	@Autowired
	PatientVisitDAO patientVisitDAO;

	@Autowired
	TrailSiteDAO trailSiteDAO;

	@Autowired
	SectionService sectionService;

	@Autowired
	RoleDAO roleDAO;

	Integer role = 0;
	Integer userId = 0;
	
	SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
	SimpleDateFormat dmyFormat = new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat mdyFormat = new SimpleDateFormat("MMM-dd-yyyy");

//	@Async
//	@Transactional
//	public void processQueryDownload(String datetime, String category) {
//		if (category.equals("Query")) {
//			createQueryDownload(datetime);
//		} else if (category.equals("patientpdf")) {
//			downloadImagePdf(datetime);
//		} else if (category.equals("Questionnaire Score")) {
//			createConsolidatedDownloadQuest(datetime);
//		} else {
//			createConsolidatedDownload(datetime);
//		}
//	}
	@Async
	@Transactional
	public void processQueryDownload(String datetime, String category, String strDate, String endDate, String secId,
			String patientId, Integer user, DownloadLogsEntity logEnt) {
//		try {
		userId = user;
		if (category.equals("Query")) {
			createQueryDownload(datetime);
		} else if (category.contains("Audit")) {
			createLogDownload(datetime, strDate, endDate, logEnt);
		} else if (category.equals("patientpdf")) {
			downloadImagePdf(datetime);
		} else if (category.equals("Patient")) {
			createConsolidatedDownloadPatient(datetime, patientId, logEnt);
		}
		else if (category.contains("Form")) {
			createConsolidatedDownloadForm(datetime, secId, logEnt);
		}
		else {
			createConsolidatedDownload(datetime, logEnt);
		}
	}

	public void createConsolidatedDownloadPatient(String fileName, String patient,DownloadLogsEntity logEnt) {
		ConsolidatedReportModel model = getConsildatedDataDownloadPatient(patient);
		HSSFWorkbook workbook = new HSSFWorkbook();
		for (int i = 0; i < model.getSections().size(); i++) {
			CRFSectionModelN sheet = model.getSections().get(i);
			String sheetTitle = sheet.getTitle().replaceAll("/", " ");
			HSSFSheet excelSheet = workbook.createSheet(sheetTitle);
			setExcelHeaderAll(excelSheet, sheet, i);
			workbook.setSheetName(i, sheetTitle);
		}
		String pdfFile = "";
		try {
			File file = File.createTempFile("temp", ".xls");
			FileOutputStream outputStream = new FileOutputStream(file);
			workbook.write(outputStream);
			outputStream.close();
			byte[] byteArray = FileUtils.readFileToByteArray(file);
			System.out.println("PDF:" + file);
			pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
					fileName + ".xls");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logEnt.setStatus("Completed");
		logEnt.setFileUrl(pdfFile);
		downloadLogsDAO.merge(logEnt);
		downloadLogsDAO.flush();
		System.out.println("File:" + pdfFile);
	}
	public void createConsolidatedDownloadForm(String fileName, String form,DownloadLogsEntity logEnt) {
		ConsolidatedReportModel model = getConsildatedDataDownloadForm(form);
		HSSFWorkbook workbook = new HSSFWorkbook();
		for (int i = 0; i < model.getSections().size(); i++) {
			CRFSectionModelN sheet = model.getSections().get(i);
			String sheetTitle = sheet.getTitle().replaceAll("/", " ");
			HSSFSheet excelSheet = workbook.createSheet(sheetTitle);
			setExcelHeaderAll(excelSheet, sheet, i);
			workbook.setSheetName(i, sheetTitle);
		}
		String pdfFile = "";
		try {
			File file = File.createTempFile("temp", ".xls");
			FileOutputStream outputStream = new FileOutputStream(file);
			workbook.write(outputStream);
			outputStream.close();
			byte[] byteArray = FileUtils.readFileToByteArray(file);
			System.out.println("PDF:" + file);
			pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
					fileName + ".xls");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logEnt.setStatus("Completed");
		logEnt.setFileUrl(pdfFile);
		downloadLogsDAO.merge(logEnt);
		downloadLogsDAO.flush();
		System.out.println("File:" + pdfFile);
	}

	public void createLogDownload(String fileName, String strDate, String endDate, DownloadLogsEntity logEnt) {
		downloadLogsDAO.flush();
		List<LogReportModel> dataList = getAllLogReportsDownload(strDate, endDate);
		HSSFWorkbook workbook = new HSSFWorkbook();
		final HSSFSheet excelSheet = workbook.createSheet("AuditLog");
		setExcelHeaderAudit(excelSheet);
		workbook.setSheetName(0, "AuditLog");
		setExcelRowsAudit(excelSheet, dataList);
		String pdfFile = "";
		try {
			File file = File.createTempFile("temp", ".xls");
			FileOutputStream outputStream = new FileOutputStream(file);
			workbook.write(outputStream);
			outputStream.close();
			byte[] byteArray = FileUtils.readFileToByteArray(file);
			System.out.println("PDF:" + file);
			pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
					fileName + ".xls");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logEnt.setStatus("Completed");
		logEnt.setFileUrl(pdfFile);
		downloadLogsDAO.merge(logEnt);
		downloadLogsDAO.flush();
	}

	public List<LogReportModel> getAllLogReportsDownload(String startDate, String endDate) {
	    List<LogReportModel> logReports = new ArrayList<>();
	    try {
	        Date strDate = dateTimeFormat.parse(startDate + " 00:00:00");
	        Date endDateObj = dateTimeFormat.parse(endDate + " 23:59:59");

	        // Fetch logs for both activities
	        List<LogReportEntity> entities = new ArrayList<>();
//	        entities.addAll(logReportDAO.findByDateActivity(strDate, endDateObj, "CRF SUBMITTED"));
//	        entities.addAll(logReportDAO.findByDateActivity(strDate, endDateObj, "FIELD UPDATED"));
	        entities.addAll(logReportDAO.findByDate(strDate, endDateObj));

	        if (entities != null) {
	            for (LogReportEntity entity : entities) {
	                LogReportModel model = mapEntityToModel(entity);
	                logReports.add(model);
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return logReports;
	}

	private LogReportModel mapEntityToModel(LogReportEntity e) {
	    LogReportModel model = new LogReportModel();
	    model.setActivity(e.getActivity());

	    if (e.getDescription() != null && e.getDescription().contains("CRF Page Submitted:")) {
	        handleCRFSubmission(e, model);
	    } else {
	        handleFieldUpdate(e, model);
	    }

	    // Common fields
	    model.setOriginalAnswer(e.getOriginalAnswer());
	    model.setModifiedAnswer(e.getModifiedAnswer());
	    model.setTrailParticipant(e.getTrialParticipant());
	    model.setSiteId("1");

	    if (e.getUserId() != null) {
	        setUserAndRole(e.getUserId(), model);
	    }

	    // If createdDate is already Date, no need to parse again
	    model.setCreatedDate(e.getCreatedDate());
	    return model;
	}

	private void handleCRFSubmission(LogReportEntity e, LogReportModel model) {
	    try {
	        String[] strArr = e.getDescription().split(":");
	        SectionEntity secEnt = secDAO.findBySectionId(Integer.parseInt(strArr[1]));

	        if (secEnt != null) {
	            model.setDescription("CRF Page Submitted for " + secEnt.getTitle());
	            model.setFormName(secEnt.getTitle());

	            List<CRFQuestionsEntity> crfquest =
	                crfQuestionsDAO.findBySectAndDate(secEnt.getSectionId(), e.getCreatedDate());
	            model.setVisitName(resolveVisitName(crfquest));
	        } else {
	            model.setDescription(e.getDescription());
	            model.setFormName("");
	            model.setVisitName("");
	        }
	    } catch (Exception ex) {
	        model.setDescription(e.getDescription());
	        model.setFormName("");
	        model.setVisitName("");
	    }
	}

	private void handleFieldUpdate(LogReportEntity e, LogReportModel model) {
	    if (e.getQuestionId() != null) {
	        QuestionsEntity questEnt = questionDAO.findByQuestionId(e.getQuestionId());

	        SectionEntity section = secDAO.findBySectionId(questEnt.getSectionId());
	        model.setFormName(section != null ? section.getTitle() : "");
	        model.setFieldName(questEnt.getQuestionTitle());

	        List<CRFQuestionsEntity> crfquest =
	            crfQuestionsDAO.findBySectAndModifiedAnswer(questEnt.getSectionId(), e.getModifiedAnswer());
	        model.setVisitName(resolveVisitName(crfquest));
	    } else {
	        model.setFormName("");
	        model.setFieldName("");
	        model.setVisitName("");
	    }
	    model.setDescription(e.getDescription());
	}

	private String resolveVisitName(List<CRFQuestionsEntity> crfquest) {
	    if (crfquest != null && !crfquest.isEmpty()) {
	        CRFSectionsEntity crfSect = crfSectionDAO.findByCategoryId(crfquest.get(0).getCategoryId());
	        if (crfSect != null) {
	            if (crfSect.getVisitId() != 0) {
	                VisitEntity visitEnt = visitDAO.findByVisitId(crfSect.getVisitId());
	                return visitEnt != null ? visitEnt.getTitle() : "";
	            } else {
	                return "Additional/Common Forms";
	            }
	        }
	    }
	    return "";
	}

	private void setUserAndRole(Integer userId, LogReportModel model) {
	    UserEntity user = userDAO.findByUserId(userId);
	    if (user != null) {
	        model.setUserName(user.getFullName());
	        if (user.getRole() != null) {
	            RoleEntity role = roleDAO.findByRoleId(user.getRole());
	            if (role != null) {
	                model.setRoleName(role.getRoleName());
	                model.setSiteId("0");
	            }
	        } else {
	        	model.setRoleName("ROLE_SYSTEM");
	            model.setSiteId("0");
	        }
	    }
	}
	public void setExcelHeaderAudit(final HSSFSheet excelSheet) {
		final HSSFRow excelHeader = excelSheet.createRow(0);
		excelHeader.createCell(0).setCellValue("Role");
		excelHeader.createCell(1).setCellValue("Activity Name");
		excelHeader.createCell(2).setCellValue("Description");
		excelHeader.createCell(3).setCellValue("Patient Id");
		excelHeader.createCell(4).setCellValue("Form/Section Name");
		excelHeader.createCell(5).setCellValue("Visit Name");
		excelHeader.createCell(6).setCellValue("Field/Question Name");
		excelHeader.createCell(7).setCellValue("Original Value");
		excelHeader.createCell(8).setCellValue("Modified Value");
		excelHeader.createCell(9).setCellValue("User Name");
		excelHeader.createCell(10).setCellValue("Created Date Time");
	}

	public void setExcelRowsAudit(final HSSFSheet excelSheet, final List<LogReportModel> reportMap) {
		int rowNum = 1;
		for (final LogReportModel model : reportMap) {
			final HSSFRow row = excelSheet.createRow(rowNum++);
			row.createCell(0).setCellValue(model.getRoleName());
			row.createCell(1).setCellValue(model.getActivity());
			row.createCell(2).setCellValue(model.getDescription());
			if (model.getTrailParticipant() != null) {
				if (model.getTrailParticipant().length() > 0) {
					StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(model.getTrailParticipant());
					row.createCell(3).setCellValue(patEnt.getPatientId());
				} else {
					row.createCell(3).setCellValue("");
				}
			} else {
				row.createCell(3).setCellValue("");
			}
			row.createCell(4).setCellValue(model.getFormName());
			row.createCell(5).setCellValue(model.getVisitName());
			row.createCell(6).setCellValue(model.getFieldName());
			row.createCell(7).setCellValue(model.getOriginalAnswer());
			row.createCell(8).setCellValue(model.getModifiedAnswer());
			row.createCell(9).setCellValue(model.getUserName());
			row.createCell(10).setCellValue(dateTimeFormat.format(model.getCreatedDate()));
		}
	}

	public void createConsolidatedDownload(String fileName,DownloadLogsEntity logEnt) {
		ConsolidatedReportModel model = getConsildatedDataDownloadNew();
		downloadLogsDAO.flush();
		HSSFWorkbook workbook = new HSSFWorkbook();
		for (int i = 0; i < model.getSections().size(); i++) {
			CRFSectionModelN sheet = model.getSections().get(i);
			String sheetTitle = sheet.getTitle().replaceAll("/", " ");
			HSSFSheet excelSheet = workbook.createSheet(sheetTitle);
			setExcelHeaderAll(excelSheet, sheet, i);
			workbook.setSheetName(i, sheetTitle);
		}
		String pdfFile = "";
		try {
			File file = File.createTempFile("temp", ".xls");
			FileOutputStream outputStream = new FileOutputStream(file);
			workbook.write(outputStream);
			outputStream.close();
			byte[] byteArray = FileUtils.readFileToByteArray(file);
			System.out.println("PDF:" + file);
			pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
					fileName + ".xls");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logEnt.setStatus("Completed");
		logEnt.setFileUrl(pdfFile);
		downloadLogsDAO.merge(logEnt);
		downloadLogsDAO.flush();
		System.out.println("File:" + pdfFile);
	}

//	public void createConsolidatedDownloadVstId(String fileName, Integer visitId) {
//		ConsolidatedReportModel model = getConsildatedDataDownloadByVisit(visitId);
//		HSSFWorkbook workbook = new HSSFWorkbook();
//		for (int i = 0; i < model.getSections().size(); i++) {
//			CRFSectionModelN sheet = model.getSections().get(i);
//			String sheetTitle = sheet.getTitle().replaceAll("/", " ");
//			HSSFSheet excelSheet = workbook.createSheet(sheetTitle);
//			setExcelHeaderAll(excelSheet, sheet);
//			workbook.setSheetName(i, sheetTitle);
//		}
//		String pdfFile = "";
//		try {
//			File file = File.createTempFile("temp", ".xls");
//			FileOutputStream outputStream = new FileOutputStream(file);
//			workbook.write(outputStream);
//			outputStream.close();
//			byte[] byteArray = FileUtils.readFileToByteArray(file);
//			System.out.println("PDF:" + file);
//			pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/bpss/";
//			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
//					fileName + ".xls");
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		DownloadLogsEntity logEnt = downloadLogsDAO.findByFileCode(fileName);
//		logEnt.setStatus("Completed");
//		logEnt.setFileUrl(pdfFile);
//		downloadLogsDAO.merge(logEnt);
//		System.out.println("File:" + pdfFile);
//	}

	public void setExcelHeaderAll(HSSFSheet excelSheet, CRFSectionModelN reportMap, int secPosition) {
		HSSFRow excelHeader = excelSheet.createRow(0);
		excelHeader.createCell(0).setCellValue("Subject Id");
		excelHeader.createCell(1).setCellValue("Visit Name");
		if (reportMap.getQuestions() != null) {
			HSSFRow row = excelSheet.createRow(secPosition + 1);
			for (int i = 0; i < reportMap.getQuestions().size(); i++) {
				CRFQuestionModel question = reportMap.getQuestions().get(i);
				excelHeader.createCell(i + 2).setCellValue(question.getSdtm());
				System.out.print("Answer" + question.getAnswer() + ":" + question.getSdtm());
				this.setExcelRowsAll(excelSheet, question, i + 2);
			}
		}
	}

	public void setExcelRowsAll(HSSFSheet excelSheet, CRFQuestionModel reportMap, int position) {
		if (reportMap.getAnswers() != null) {
			for (int i = 0; i < reportMap.getAnswers().size(); i++) {
				HSSFRow row = null;
				CRFQuestionModel question = reportMap.getAnswers().get(i);
				if (position == 2) {
					row = excelSheet.createRow(i + 1);
					row.createCell(0).setCellValue(question.getSystemPatId());
					row.createCell(1).setCellValue(question.getVisitName());
					row.createCell(position).setCellValue(question.getAnswer());
				} else {
					row = excelSheet.getRow(i + 1);
					if (row != null) {
						row.createCell(position).setCellValue(question.getAnswer());
					}
				}
			}
		}
	}
	public ConsolidatedReportModel getConsildatedDataDownloadNew() {
	    ConsolidatedReportModel model = new ConsolidatedReportModel();
	    try {
	        List<SectionEntity> entitesNew = secDAO.findAll();

	        List<CRFSectionModelN> sections = entitesNew.stream()
	                .map(this::mapSection)
	                .collect(Collectors.toList());

	        model.setSections(sections);
	    } catch (Exception e) {
	        e.printStackTrace(); // better: log.error("Failed to fetch consolidated report", e);
	    }
	    return model;
	}
	
//	public ConsolidatedReportModel getConsildatedDataDownloadNew() {
//		ConsolidatedReportModel model = new ConsolidatedReportModel();
//		try {
//			List<SectionEntity> entitesNew = secDAO.findAll();
////			List<SectionEntity> entitesNew = new ArrayList<>();
////			entitesNew.add(secDAO.findBySectionId(1));
//			List<CRFSectionModelN> sections = new ArrayList<CRFSectionModelN>();
//			if (entitesNew != null) {
//				for (SectionEntity e : entitesNew) {
//						CRFSectionModelN modelS = new CRFSectionModelN();
//						modelS.setSectionId(e.getSectionId());
//						modelS.setTitle(e.getTitle());
//						List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
//						List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
//						for (QuestionsEntity qEnt : qEntS) {
//							CRFQuestionModel qModel = new CRFQuestionModel();
//							List<CRFQuestionsEntity> qEntities = crfQuestionsDAO.findByQuestionId(qEnt.getQuestionId());
//							List<CRFQuestionModel> answers = new ArrayList<CRFQuestionModel>();
//							for (CRFQuestionsEntity qEntN : qEntities) {
//								CRFQuestionModel qModelN = new CRFQuestionModel();
//								qModelN.setAnswer(qEntN.getAnswer());
//								qModelN.setQuestionId(qEnt.getQuestionId());
//								qModelN.setPatientId(qEntN.getPatientId());
//								StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(qEntN.getPatientId());
//								qModelN.setPatientName(patEnt.getInitials());
//								qModelN.setSystemPatId(patEnt.getSystemPatId());
//								qModelN.setRandomNumber(patEnt.getRandNumber());
//								CRFSectionsEntity crfSectionsEntity = crfSectionDAO
//										.findByCategoryId(qEntN.getCategoryId());
//								if (crfSectionsEntity.getVisitId() != null) {
//									if (crfSectionsEntity.getVisitId() > 999) {
//										qModelN.setVisitName("Unscheduled Visit");
//									}
//									else if (crfSectionsEntity.getVisitId() == 0) {
//										qModelN.setVisitName("Log Forms");
//									} else {
//										VisitEntity visitEnt = visitDAO.findByVisitId(crfSectionsEntity.getVisitId());
//										qModelN.setVisitName(visitEnt.getTitle());
//									}
//								} else {
//									qModelN.setVisitName("");
//								}
//								qModelN.setSdtm(qEnt.getSdtm());
//								answers.add(qModelN);
//							}
//							qModel.setQuestionId(qEnt.getQuestionId());
//							qModel.setTitle(qEnt.getQuestionTitle());
//							qModel.setSdtm(qEnt.getSdtm());
//							qModel.setAnswers(answers);
//							questions.add(qModel);
//						}
//						modelS.setQuestions(questions);
//						sections.add(modelS);
//					
//				}
//				model.setSections(sections);
//			}
//		} catch (Exception e2) {
//			e2.printStackTrace();
//		}
//		return model;
//	}

//	public ConsolidatedReportModel getConsildatedDataDownloadPatient(String patient) {
//		ConsolidatedReportModel model = new ConsolidatedReportModel();
//		try {
////			List<SectionEntity> entitesNew = new ArrayList<>();
////			entitesNew.add(secDAO.findBySectionId(19));
//			List<SectionEntity> entitesNew = secDAO.findAll();
//			List<CRFSectionModelN> sections = new ArrayList<CRFSectionModelN>();
//			if (entitesNew != null) {
//				for (SectionEntity e : entitesNew) {
//						CRFSectionModelN modelS = new CRFSectionModelN();
//						modelS.setSectionId(e.getSectionId());
//						modelS.setTitle(e.getOid());
//						List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
//						List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
//						for (QuestionsEntity qEnt : qEntS) {
//							if (patient.contains(",")) {
//								String[] patStr = patient.split(",");
//								CRFQuestionModel qModel = new CRFQuestionModel();
//								List<CRFQuestionsEntity> qEntities = new ArrayList<CRFQuestionsEntity>();
//								for (String pat : patStr) {
//									StudyPatientsEntity patEnt = studyPatientsDAO.findBySystemPatId(pat);
//									List<CRFQuestionsEntity> qEntitiesN = crfQuestionsDAO
//											.findByQuestionAndPatient(qEnt.getQuestionId(), patEnt.getPatientId());
//									qEntities.addAll(qEntitiesN);
//								}
//								List<CRFQuestionModel> answers = new ArrayList<CRFQuestionModel>();
//								for (CRFQuestionsEntity qEntN : qEntities) {
//									CRFQuestionModel qModelN = new CRFQuestionModel();
//									qModelN.setAnswer(qEntN.getAnswer());
//									qModelN.setQuestionId(qEnt.getQuestionId());
//									qModelN.setPatientId(qEntN.getPatientId());
//									StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(qEntN.getPatientId());
//									qModelN.setPatientName(patEnt.getInitials());
//									qModelN.setSystemPatId(patEnt.getSystemPatId());
//									qModelN.setRandomNumber(patEnt.getRandNumber());
//									CRFSectionsEntity crfSectionsEntity = crfSectionDAO
//											.findByCategoryId(qEntN.getCategoryId());
//									if (crfSectionsEntity.getVisitId() != null) {
//										if (crfSectionsEntity.getVisitId() > 999) {
//											qModelN.setVisitName("Unscheduled Visit");
//										}
//										else if (crfSectionsEntity.getVisitId() == 0) {
//											qModelN.setVisitName("Log Forms");
//										} else {
//											VisitEntity visitEnt = visitDAO
//													.findByVisitId(crfSectionsEntity.getVisitId());
//											qModelN.setVisitName(visitEnt.getTitle());
//										}
//									} else {
//										qModelN.setVisitName("");
//									}
//									qModelN.setSdtm(qEnt.getSdtm());
//									answers.add(qModelN);
//								}
//								qModel.setQuestionId(qEnt.getQuestionId());
//								qModel.setTitle(qEnt.getQuestionTitle());
//								qModel.setAnswers(answers);
//								qModel.setSdtm(qEnt.getSdtm());
//								questions.add(qModel);
//							} else {
//								CRFQuestionModel qModel = new CRFQuestionModel();
//								StudyPatientsEntity patEnt = studyPatientsDAO.findBySystemPatId(patient);
//								List<CRFQuestionsEntity> qEntities = crfQuestionsDAO
//										.findByQuestionAndPatient(qEnt.getQuestionId(), patEnt.getPatientId());
//								List<CRFQuestionModel> answers = new ArrayList<CRFQuestionModel>();
//								for (CRFQuestionsEntity qEntN : qEntities) {
//									CRFQuestionModel qModelN = new CRFQuestionModel();
//									qModelN.setAnswer(qEntN.getAnswer());
//									qModelN.setQuestionId(qEnt.getQuestionId());
//									qModelN.setPatientId(qEntN.getPatientId());
//									qModelN.setPatientName(patEnt.getInitials());
//									qModelN.setSystemPatId(patEnt.getSystemPatId());
//									qModelN.setSdtm(qEnt.getSdtm());
//									qModelN.setRandomNumber(patEnt.getRandNumber());
//									CRFSectionsEntity crfSectionsEntity = crfSectionDAO
//											.findByCategoryId(qEntN.getCategoryId());
//									if (crfSectionsEntity.getVisitId() != null) {
//										if (crfSectionsEntity.getVisitId() > 999) {
//											qModelN.setVisitName("Unscheduled Visit");
//										}
//										else if (crfSectionsEntity.getVisitId() == 0) {
//											qModelN.setVisitName("Log Forms");
//										} else {
//											VisitEntity visitEnt = visitDAO
//													.findByVisitId(crfSectionsEntity.getVisitId());
//											qModelN.setVisitName(visitEnt.getTitle());
//										}
//									} else {
//										qModelN.setVisitName("");
//									}
//									answers.add(qModelN);
//								}
//								qModel.setQuestionId(qEnt.getQuestionId());
//								qModel.setTitle(qEnt.getQuestionTitle());
//								qModel.setAnswers(answers);
//								qModel.setSdtm(qEnt.getSdtm());
//								questions.add(qModel);
//							}
//						}
//						modelS.setQuestions(questions);
//						sections.add(modelS);
//					}
////					else {
////						ConsolidatedReportModel modelN = getConsildatedDataDownload();
////						for (CRFSectionModelN crfSectionModelN : modelN.getSections()) {
////							sections.add(crfSectionModelN);
////						}
////					}
//				}
//				model.setSections(sections);
//			
//		} catch (Exception e2) {
//			e2.printStackTrace();
//		}
//		return model;
//	}
	private List<StudyPatientsEntity> getPatientsFromIds(String patientStr) {
	    if (patientStr == null || patientStr.isEmpty()) {
	        return Collections.emptyList();
	    }
	    return Arrays.stream(patientStr.split(","))
	            .map(String::trim)
	            .filter(s -> !s.isEmpty())
	            .map(pid -> studyPatientsDAO.findBySystemPatId(pid))
	            .filter(Objects::nonNull)
	            .collect(Collectors.toList());
	}
	private CRFSectionModelN mapSectionForPatients(SectionEntity section, List<StudyPatientsEntity> patients) {
	    CRFSectionModelN modelS = new CRFSectionModelN();
	    modelS.setSectionId(section.getSectionId());
	    modelS.setTitle(section.getOid());

	    List<QuestionsEntity> qEntS = questionDAO.findBySectionId(section.getSectionId());

	    List<CRFQuestionModel> questions = qEntS.stream()
	            .map(q -> mapQuestionForPatients(q, patients))
	            .collect(Collectors.toList());

	    modelS.setQuestions(questions);
	    return modelS;
	}
	private CRFQuestionModel mapQuestionForPatients(QuestionsEntity qEnt, List<StudyPatientsEntity> patients) {
	    CRFQuestionModel qModel = new CRFQuestionModel();
	    qModel.setQuestionId(qEnt.getQuestionId());
	    qModel.setTitle(qEnt.getQuestionTitle());
	    qModel.setSdtm(qEnt.getSdtm());

	    List<CRFQuestionsEntity> qEntities = new ArrayList<>();
	    for (StudyPatientsEntity pat : patients) {
	        qEntities.addAll(
	            crfQuestionsDAO.findByQuestionAndPatient(qEnt.getQuestionId(), pat.getPatientId())
	        );
	    }

	    List<CRFQuestionModel> answers = qEntities.stream()
	            .map(qEntN -> mapAnswer(qEnt, qEntN)) // same mapAnswer we wrote earlier
	            .collect(Collectors.toList());

	    qModel.setAnswers(answers);
	    return qModel;
	}
	public ConsolidatedReportModel getConsildatedDataDownloadPatient(String patient) {
	    ConsolidatedReportModel model = new ConsolidatedReportModel();
	    try {
	        List<StudyPatientsEntity> patients = getPatientsFromIds(patient);
	        if (patients.isEmpty()) {
	            return model; // no patients found
	        }

	        List<SectionEntity> entitesNew = secDAO.findAll();
	        List<CRFSectionModelN> sections = entitesNew.stream()
	                .map(e -> mapSectionForPatients(e, patients))
	                .collect(Collectors.toList());

	        model.setSections(sections);
	    } catch (Exception e) {
	        e.printStackTrace(); // replace with proper logging
	    }
	    return model;
	}

	private CRFSectionModelN mapSection(SectionEntity section) {
	    CRFSectionModelN modelS = new CRFSectionModelN();
	    modelS.setSectionId(section.getSectionId());
	    modelS.setTitle(section.getOid());

	    List<QuestionsEntity> qEntS = questionDAO.findBySectionId(section.getSectionId());
	    List<CRFQuestionModel> questions = qEntS.stream()
	            .map(this::mapQuestion)
	            .collect(Collectors.toList());

	    modelS.setQuestions(questions);
	    return modelS;
	}

	private CRFQuestionModel mapQuestion(QuestionsEntity qEnt) {
	    CRFQuestionModel qModel = new CRFQuestionModel();
	    qModel.setQuestionId(qEnt.getQuestionId());
	    qModel.setTitle(qEnt.getQuestionTitle());
	    qModel.setSdtm(qEnt.getSdtm());

	    List<CRFQuestionsEntity> qEntities = crfQuestionsDAO.findByQuestionId(qEnt.getQuestionId());
	    List<CRFQuestionModel> answers = qEntities.stream()
	            .map(qEntN -> mapAnswer(qEnt, qEntN))
	            .collect(Collectors.toList());

	    qModel.setAnswers(answers);
	    return qModel;
	}

	private CRFQuestionModel mapAnswer(QuestionsEntity qEnt, CRFQuestionsEntity qEntN) {
	    StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(qEntN.getPatientId());

	    CRFQuestionModel qModelN = new CRFQuestionModel();
	    qModelN.setAnswer(qEntN.getAnswer());
	    qModelN.setQuestionId(qEnt.getQuestionId());
	    qModelN.setPatientId(qEntN.getPatientId());
	    qModelN.setPatientName(patEnt != null ? patEnt.getInitials() : "");
	    qModelN.setSystemPatId(patEnt != null ? patEnt.getSystemPatId() : "");
	    qModelN.setSdtm(qEnt.getSdtm());
	    qModelN.setRandomNumber(patEnt != null ? patEnt.getRandNumber() : null);

	    // visit name resolution
	    CRFSectionsEntity crfSectionsEntity = crfSectionDAO.findByCategoryId(qEntN.getCategoryId());
	    qModelN.setVisitName(resolveVisitName(crfSectionsEntity));

	    return qModelN;
	}

	private String resolveVisitName(CRFSectionsEntity crfSectionsEntity) {
	    if (crfSectionsEntity == null || crfSectionsEntity.getVisitId() == null) {
	        return "";
	    }
	    Integer visitId = crfSectionsEntity.getVisitId();
	    if (visitId > 999) return "Unscheduled Visit";
	    if (visitId == 0) return "Log Forms";

	    VisitEntity visitEnt = visitDAO.findByVisitId(visitId);
	    return visitEnt != null ? visitEnt.getTitle() : "";
	}
	private List<SectionEntity> getSectionsFromIds(String formIds) {
	    if (formIds == null || formIds.isEmpty()) {
	        return Collections.emptyList();
	    }
	    List<Integer> ids = Arrays.stream(formIds.split(","))
	            .map(String::trim)
	            .filter(s -> !s.isEmpty())
	            .map(Integer::parseInt)
	            .collect(Collectors.toList());

	    return secDAO.findBySectionIds(ids);
	}
	public ConsolidatedReportModel getConsildatedDataDownloadForm(String formIds) {
	    ConsolidatedReportModel model = new ConsolidatedReportModel();
	    try {
	    	System.out.print("Form" + formIds + "\n");
	        List<SectionEntity> entitiesNew = getSectionsFromIds(formIds);
	        List<CRFSectionModelN> sections = entitiesNew.stream()
	                .map(this::mapSection)  // ✅ reuse mapping
	                .collect(Collectors.toList());
	        System.out.print("SizeForm:" + sections.size());
	        model.setSections(sections);
	    } catch (Exception e) {
	        e.printStackTrace(); // replace with logger in prod
	    }
	    return model;
	}

//	public ConsolidatedReportModel getConsildatedDataDownloadForm(String formIds) {
//		ConsolidatedReportModel model = new ConsolidatedReportModel();
//		try {
//			List<SectionEntity> entitesNew = new ArrayList<>();
//			if (formIds != null && !formIds.isEmpty()) {
//			    if (formIds.contains(",")) {
//			        String[] ids = formIds.split(",");
//			        for (String id : ids) {
//			            try {
//			            	entitesNew.add(secDAO.findBySectionId(Integer.parseInt(id.trim())));
//			            } catch (NumberFormatException e) {
//			                // Optional: log and skip invalid ids
//			                System.err.println("Invalid formId: " + id);
//			            }
//			        }
//			    } else {
//			    	entitesNew.add(secDAO.findBySectionId(Integer.parseInt(formIds.trim())));
//			    }
//			}
//			List<CRFSectionModelN> sections = new ArrayList<CRFSectionModelN>();
//			if (entitesNew != null) {
//				for (SectionEntity e : entitesNew) {
//						CRFSectionModelN modelS = new CRFSectionModelN();
//						modelS.setSectionId(e.getSectionId());
//						modelS.setTitle(e.getOid());
//						List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
//						List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
//						for (QuestionsEntity qEnt : qEntS) {
//								CRFQuestionModel qModel = new CRFQuestionModel();
//								List<CRFQuestionsEntity> qEntities = crfQuestionsDAO
//										.findByQuestionId(qEnt.getQuestionId());
//								List<CRFQuestionModel> answers = new ArrayList<CRFQuestionModel>();
//								for (CRFQuestionsEntity qEntN : qEntities) {
//									StudyPatientsEntity patEnt = studyPatientsDAO.findBySystemPatId(qEntN.getPatientId());
//									CRFQuestionModel qModelN = new CRFQuestionModel();
//									qModelN.setAnswer(qEntN.getAnswer());
//									qModelN.setQuestionId(qEnt.getQuestionId());
//									qModelN.setPatientId(qEntN.getPatientId());
//									qModelN.setPatientName(patEnt.getInitials());
//									qModelN.setSystemPatId(patEnt.getSystemPatId());
//									qModelN.setSdtm(qEnt.getSdtm());
//									qModelN.setRandomNumber(patEnt.getRandNumber());
//									CRFSectionsEntity crfSectionsEntity = crfSectionDAO
//											.findByCategoryId(qEntN.getCategoryId());
//									if (crfSectionsEntity.getVisitId() != null) {
//										if (crfSectionsEntity.getVisitId() > 999) {
//											qModelN.setVisitName("Unscheduled Visit");
//										}
//										else if (crfSectionsEntity.getVisitId() == 0) {
//											qModelN.setVisitName("Log Forms");
//										} else {
//											VisitEntity visitEnt = visitDAO
//													.findByVisitId(crfSectionsEntity.getVisitId());
//											qModelN.setVisitName(visitEnt.getTitle());
//										}
//									} else {
//										qModelN.setVisitName("");
//									}
//									answers.add(qModelN);
//								}
//								qModel.setQuestionId(qEnt.getQuestionId());
//								qModel.setTitle(qEnt.getQuestionTitle());
//								qModel.setAnswers(answers);
//								qModel.setSdtm(qEnt.getSdtm());
//								questions.add(qModel);
//							
//						}
//						modelS.setQuestions(questions);
//						sections.add(modelS);
//					}
//				}
//				model.setSections(sections);
//			
//		} catch (Exception e2) {
//			e2.printStackTrace();
//		}
//		return model;
//	}
	public void createQueryDownload(String fileName) {
		List<QueryDownloadModel> dataList = getAllQueryDownload();
		HSSFWorkbook workbook = new HSSFWorkbook();
		final HSSFSheet excelSheet = workbook.createSheet("Queries");
		setExcelHeaderQuery(excelSheet);
		workbook.setSheetName(0, "QueryReport");
		setExcelRowsQuery(excelSheet, dataList);

		String pdfFile = "";
		try {
			File file = File.createTempFile("temp", ".xls");
			FileOutputStream outputStream = new FileOutputStream(file);
			workbook.write(outputStream);
			outputStream.close();
			byte[] byteArray = FileUtils.readFileToByteArray(file);
			System.out.println("PDF:" + file);
			pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
					fileName + ".xls");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		DownloadLogsEntity logEnt = downloadLogsDAO.findByFileCode(fileName);
		logEnt.setStatus("Completed");
		logEnt.setFileUrl(pdfFile);
		downloadLogsDAO.merge(logEnt);
		System.out.println("File:" + pdfFile);
	}

	public List<QueryDownloadModel> getAllQueryDownload() {
//		List<QueryDetailsEntity> entitesNew = queryDetailsDAO.findAll();
		List<QueriesEntity> entitesNew = queryDAO.findAll();
		List<QueryDownloadModel> sectionsN = new ArrayList<QueryDownloadModel>();
		if (entitesNew != null) {
			for (QueriesEntity e : entitesNew) {
				QueryDownloadModel newModel = new QueryDownloadModel();
				newModel.setPatientId(e.getPatientId());
				StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(e.getPatientId());
				newModel.setSystemPatId(patEnt.getSystemPatId());
				newModel.setSiteCode(trailSiteDAO.findBySiteId(patEnt.getTrailSiteId()).getSiteCode());
				BeanUtils.copyProperties(e, newModel);
				newModel.setCreatedDate(dateTimeFormat.format(e.getCreatedDate()));
				if (e.getVisitId() > 999) {
					newModel.setVisitName("Unscheduled Visit");
				}
				else if (e.getVisitId() == 0) {
					newModel.setVisitName("Log Forms");
				} else {
					VisitEntity visit = visitDAO.findByVisitId(e.getVisitId());
					newModel.setVisitName(visit.getTitle());
				}
				SectionEntity secEnt = secDAO.findBySectionId(e.getSectionId());
				newModel.setSectionName(secEnt.getTitle());
				QuestionsEntity questEnt = questionDAO.findByQuestionId(e.getQuestionId());
				newModel.setQuestionName(questEnt.getQuestionTitle());
				newModel.setSdtmCode(questEnt.getSdtm());
				newModel.setQueryId(e.getId());
				try {
					Date date1 = dmyFormat.parse(e.getCreatedDate().toString());
					Date date2 = Calendar.getInstance().getTime();
					long diff = date2.getTime() - date1.getTime();
					float dvDays = (diff / (1000 * 60 * 60 * 24));

					if (!e.getStatus().equals("CLOSED")) {
						int roundVal = (int) Math.round(dvDays);
						newModel.setDuration(String.valueOf(roundVal));

					} else {
						newModel.setDuration("");
					}
					newModel.setStatus(e.getStatus());
					List<QueryDetailsEntity> queryDetails = queryDetailsDAO.findByQueryId(e.getId());
					newModel.setModifiedAnswer("");
					for (int i = 0; i < queryDetails.size(); i++) {
						if (i == 0) {
							newModel.setComments(queryDetails.get(0).getComments());
							newModel.setOriginalAnswer(queryDetails.get(0).getOriginalAnswer());
						} else {
							if (newModel.getModifiedAnswer().length() > 0) {
								if (queryDetails.get(i).getModifiedAnswer() != null) {
									newModel.setModifiedAnswer(newModel.getModifiedAnswer() + ","
											+ queryDetails.get(i).getModifiedAnswer());
								}
								newModel.setQuestionComments(
										newModel.getComments() + "," + queryDetails.get(i).getComments());
							} else {
								if (queryDetails.get(i).getModifiedAnswer() != null) {
									newModel.setModifiedAnswer(queryDetails.get(i).getModifiedAnswer());
								}
								newModel.setQuestionComments(queryDetails.get(i).getComments());
							}
						}
					}
				} catch (ParseException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				if (e.getRaiseduserId() != 0) {
					UserEntity fromUser = userDAO.findByUserId(e.getRaiseduserId());
					newModel.setFromUserName(fromUser.getFullName());
				} else {
					newModel.setFromUserName("System Generated");
				}
				TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(e.getAssigneduserId());
				newModel.setToUserName(siteEnt.getSiteName() + "(" + siteEnt.getSiteCode() + ")");
				sectionsN.add(newModel);
			}
		}
		return sectionsN;
	}
//	public List<QueryDownloadModel> getAllQueryDownload() {
//		List<QueryDetailsEntity> entitesNew = queryDetailsDAO.findAll();
//		List<QueryDownloadModel> sectionsN = new ArrayList<QueryDownloadModel>();
//		if (entitesNew != null) {
//			for (QueryDetailsEntity e : entitesNew) {
//				QueryDownloadModel newModel = new QueryDownloadModel();
//				newModel.setPatientId(e.getQueryEnt().getPatientId());
//				newModel.setSystemPatId(
//						studyPatientsDAO.findByPatientId(e.getQueryEnt().getPatientId()).getSystemPatId());
//				BeanUtils.copyProperties(e, newModel);
//				newModel.setCreatedDate(dateTimeFormat.format(e.getCreatedDate()));
//				if (e.getQueryEnt().getVisitId() > 10) {
//					newModel.setVisitName("Unscheduled Visit");
//				} else {
//					VisitEntity visit = visitDAO.findByVisitId(e.getQueryEnt().getVisitId());
//					newModel.setVisitName(visit.getTitle());
//				}
//				SectionEntity secEnt = secDAO.findBySectionId(e.getQueryEnt().getSectionId());
//				newModel.setSectionName(secEnt.getTitle());
//				newModel.setQuestionName(questionDAO.findByQuestionId(e.getQuestionId()).getQuestionTitle());
//				newModel.setQueryId(e.getQueryEnt().getId());
//				try {
//					Date date1 = dmyFormat.parse(e.getCreatedDate().toString());
//					Date date2 = Calendar.getInstance().getTime();
//					long diff = date2.getTime() - date1.getTime();
//					float dvDays = (diff / (1000 * 60 * 60 * 24));
//					System.out.print("Duration:" + dvDays);
//					if (!e.getStatus().equals("CLOSED")) {
//						int roundVal = (int) Math.round(dvDays);
//						newModel.setDuration(String.valueOf(roundVal));
//					} else {
//						newModel.setDuration("");
//					}
//				} catch (ParseException e1) {
//					// TODO Auto-generated catch block
//					e1.printStackTrace();
//				}
//
//				UserEntity fromUser = userDAO.findByUserId(e.getQueryEnt().getRaiseduserId());
//				newModel.setFromUserName(fromUser.getFullName());
//				UserEntity toUser = userDAO.findByUserId(e.getUpdatedUserId());
//				newModel.setToUserName(toUser.getFullName());
//				sectionsN.add(newModel);
//			}
//		}
//		return sectionsN;
//	}

	public void setExcelHeaderQuery(HSSFSheet excelSheet) {
		final HSSFRow excelHeader = excelSheet.createRow(0);
		excelHeader.createCell(0).setCellValue("Study Id");
		excelHeader.createCell(1).setCellValue("Site Id");
		excelHeader.createCell(2).setCellValue("Query Id");
		excelHeader.createCell(3).setCellValue("Subject Id");
		excelHeader.createCell(4).setCellValue("Visit Name");
		excelHeader.createCell(5).setCellValue("Form Name");
		excelHeader.createCell(6).setCellValue("Field Name");
		excelHeader.createCell(7).setCellValue("Original Answer");
		excelHeader.createCell(8).setCellValue("Query Text");
		excelHeader.createCell(9).setCellValue("Modified Answer");
		excelHeader.createCell(10).setCellValue("Query Reponse");
		excelHeader.createCell(11).setCellValue("User Role");
		excelHeader.createCell(12).setCellValue("Status");
		excelHeader.createCell(13).setCellValue("Created Date");
		excelHeader.createCell(14).setCellValue("Pending From (Days)");
		excelHeader.createCell(15).setCellValue("Raised (DM/CRA) User");
		excelHeader.createCell(16).setCellValue("Updated User");
		excelHeader.createCell(17).setCellValue("Annotation");
	}

	public void setExcelRowsQuery(HSSFSheet excelSheet, List<QueryDownloadModel> reportMap) {
		int rowNum = 1;
		for (final QueryDownloadModel model : reportMap) {
			final HSSFRow row = excelSheet.createRow(rowNum++);
			row.createCell(0).setCellValue("DEMO");
			row.createCell(1).setCellValue(model.getSiteCode());
			row.createCell(2).setCellValue(model.getQueryId());
			row.createCell(3).setCellValue(model.getSystemPatId());
			row.createCell(4).setCellValue(model.getVisitName());
			row.createCell(5).setCellValue(model.getSectionName());
			row.createCell(6).setCellValue(model.getQuestionName());
			row.createCell(7).setCellValue(model.getOriginalAnswer());
			row.createCell(8).setCellValue(model.getComments());
			row.createCell(9).setCellValue(model.getModifiedAnswer());
			row.createCell(10).setCellValue(model.getQuestionComments());
			row.createCell(11).setCellValue(model.getUpdatedFrom());
			row.createCell(12).setCellValue(model.getStatus());
			row.createCell(13).setCellValue(model.getCreatedDate());
			row.createCell(14).setCellValue(model.getDuration());
			row.createCell(15).setCellValue(model.getFromUserName());
			row.createCell(16).setCellValue(model.getToUserName());
			row.createCell(17).setCellValue(model.getSdtmCode());
		}
	}

	public void downloadImagePdf(String patienId) {
		String[] dataArr = patienId.split(",");
		String patId = dataArr[0];
		Integer userId = Integer.parseInt(dataArr[1]);
		StudyPatientsEntity studyPat = studyPatientsDAO.findByPatientId(patId);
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
					FixText(dateTimeFormat.format(studyPat.getRegisteredDate()), xPosPi, 290, writer, 12);
					if (studyPat.getCompletedDate() != null) {
						FixText(dateTimeFormat.format(studyPat.getCompletedDate()), xPosPi, 220, writer, 12);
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

			document.addTitle(studyPat.getSystemPatId() + " CRF");
			document.addSubject("Source Document");
			document.addKeywords("Cliniv");
			document.addAuthor("Cliniv Health Tech");
			document.addCreator("Cliniv Health Tech");
			document.addHeader("Cliniv", "Consent Form");

			FixText("Subject Visit Status:", 50, 80, writer, 14);
			generateVisitPdf(patientVisitDAO.findByPatientId(patId), document, userId);

			byte[] byteArray = FileUtils.readFileToByteArray(file);
			System.out.println("PDF:" + file);
			String pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/orcimed/elu42/";
			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
					String.valueOf(System.currentTimeMillis()) + ".pdf");
			icfUrl = pdfFile;
			studyPat.setFileUrl(icfUrl);
			// studyPat.setStatus("APPROVED");
			studyPatientsDAO.merge(studyPat);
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
					List<Object[]> entitesNew = secDAO.findByVisitIdS(visitEnt.getVisitId());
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
										+ mdyFormat.format(secEnt.getCreatedDate()) + ")", headerFontSec);
								Paragraph secTitleN = new Paragraph(chunkSec);
								secTitleN.setIndentationLeft(10);
								secTitleN.setAlignment(Element.ALIGN_LEFT);
								document.add(secTitleN);
								document.add(new Paragraph(" ")); // Space between tables
								List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
								List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
								for (QuestionsEntity qEnt : qEntS) {
									CRFQuestionModel qModel = new CRFQuestionModel();
									List<CRFQuestionsEntity> qEntities = crfQuestionsDAO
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
				}
			}

			// Additional Forms
			Font headerFontNew = new Font(Font.FontFamily.TIMES_ROMAN, 16.0f, Font.BOLD, BaseColor.BLACK);
			Chunk visitChunk = new Chunk("Additional / Common Forms", headerFontNew);
			Paragraph visitTitle = new Paragraph(visitChunk);
			visitTitle.setAlignment(Element.ALIGN_LEFT);
			document.add(visitTitle);
			List<Object[]> entitesNew = secDAO.findByVisitIdS(0);
			for (Object[] e : entitesNew) {

				Integer sectionId = Integer.parseInt(e[0].toString());
				// String visitType = e[5].toString();

				List<CRFSectionsEntity> secEnts = crfSectionDAO.findByVisitSectionAndPatient(0, sectionId,
						visits.get(0).getPatientId());
				if (secEnts.size() > 0) {
					for (CRFSectionsEntity secEnt : secEnts) {
						CRFSectionModelN modelS = new CRFSectionModelN();
						modelS.setSectionId(secEnt.getStudySectionId());
						modelS.setTitle(e[3].toString());

						Font headerFontSec = new Font(Font.FontFamily.TIMES_ROMAN, 14.0f, Font.BOLD, BaseColor.BLACK);
						Chunk chunkSec = new Chunk(modelS.getTitle() + " (Submitted Date: "
								+ mdyFormat.format(secEnt.getCreatedDate()) + ")", headerFontSec);
						Paragraph secTitleN = new Paragraph(chunkSec);
						secTitleN.setIndentationLeft(10);
						secTitleN.setAlignment(Element.ALIGN_LEFT);
						document.add(secTitleN);
						document.add(new Paragraph(" ")); // Space between tables
						List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
						List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
						for (QuestionsEntity qEnt : qEntS) {
							CRFQuestionModel qModel = new CRFQuestionModel();
							List<CRFQuestionsEntity> qEntities = crfQuestionsDAO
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

			Font headerFontPI = new Font(Font.FontFamily.TIMES_ROMAN, 16.0f, Font.BOLD, BaseColor.BLACK);
			Chunk visitChunkPI = new Chunk("PI Signature (Electronic): ", headerFontPI);
			Paragraph visitTitlePI = new Paragraph(visitChunkPI);
			visitTitlePI.setAlignment(Element.ALIGN_LEFT);
			document.add(visitTitlePI);

			UserEntity user = userDAO.findByUserId(userId);
			Font headerFontNew1 = new Font(Font.FontFamily.TIMES_ROMAN, 14.0f, Font.ITALIC, BaseColor.BLACK);
			Chunk visitChunk1 = new Chunk(
					"Electronically Signed By " + user.getFullName() + " at " + Calendar.getInstance().getTime(),
					headerFontNew1);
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
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setPadding(5);
		table.addCell(cell);
	}

	private int[] getEqualColumnWidths(int columnCount) {
		int[] widths = new int[columnCount];
		for (int i = 0; i < columnCount; i++) {
			widths[i] = 1; // Set equal widths for all columns
		}
		return widths;
	}

}
