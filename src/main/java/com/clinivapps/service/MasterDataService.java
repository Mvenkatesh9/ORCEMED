package com.clinivapps.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.io.FileUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.clinivapps.entity.CRFQuestionsEntity;
import com.clinivapps.entity.CRFSectionsEntity;
import com.clinivapps.entity.DownloadLogsEntity;
import com.clinivapps.entity.LogReportEntity;
import com.clinivapps.entity.QueryDetailsEntity;
import com.clinivapps.entity.QuestionsEntity;
import com.clinivapps.entity.RoleEntity;
import com.clinivapps.entity.SectionEntity;
import com.clinivapps.entity.SiteUsersEntity;
import com.clinivapps.entity.SourceDocumentsEntity;
import com.clinivapps.entity.StudyPatientsEntity;
import com.clinivapps.entity.SponsorTrailSiteEntity;
import com.clinivapps.entity.TrailSiteEntity;
import com.clinivapps.entity.UserEntity;
import com.clinivapps.entity.VisitEntity;
import com.clinivapps.model.BasicDataReportModel;
import com.clinivapps.model.CRFQuestionModel;
import com.clinivapps.model.CRFSectionModelN;
import com.clinivapps.model.ConsolidatedReportModel;
import com.clinivapps.model.DemographicReportModel;
import com.clinivapps.model.DownloadLogsModel;
import com.clinivapps.model.InvestigationsReportModel;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.PatientCountReportModel;
import com.clinivapps.model.QueryDetailsModel;
import com.clinivapps.model.QueryDownloadModel;
import com.clinivapps.dao.LogReportDAO;
import com.clinivapps.dao.QueryDAO;
import com.clinivapps.dao.QueryDetailsDAO;
import com.clinivapps.dao.QuestionDAO;
import com.clinivapps.dao.SiteUserDAO;
import com.clinivapps.dao.SourceDocumentDAO;
import com.clinivapps.dao.StudyPatientsDAO;
import com.clinivapps.dao.SponsorTrailSiteDAO;
import com.clinivapps.dao.TrailSiteDAO;
import com.clinivapps.dao.CRFQuestionDAO;
import com.clinivapps.dao.CRFSectionDAO;
import com.clinivapps.dao.DisplayPictureDAO;
import com.clinivapps.dao.DownloadLogsDAO;
import com.clinivapps.dao.RoleDAO;
import com.clinivapps.dao.SectionDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.dao.VisitDAO;
import com.clinivapps.model.Role;
import com.clinivapps.model.SectionModel;
import com.clinivapps.model.SiteCountReportModel;
import com.clinivapps.model.TreatmentReportModel;
import com.clinivapps.util.ClinIVProperty;
import com.clinivapps.util.FileUtil;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Image;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfImage;
import com.itextpdf.text.pdf.PdfIndirectObject;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.twilio.Twilio;
import com.twilio.rest.video.v1.Room;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

@Service("masterDataService")
@Transactional
public class MasterDataService {

	@Autowired
	RoleDAO roleDAO;

	@Autowired
	DisplayPictureDAO displayPictureDAO;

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
	SourceDocumentDAO sourceDocumentDAO;

	@Autowired
	TrailSiteDAO trailSiteDAO;

	@Autowired
	SectionDAO secDAO;
	
	@Autowired
	QueryDetailsDAO queryDetailsDAO;
	
	@Autowired
	QueryDAO queryDAO;
	
	@Autowired
	VisitDAO visitDAO;
	
	@Autowired
	SectionDAO sectionDAO;

	@Autowired
	DownloadLogsDAO downloadLogsDAO;
	
	@Autowired
	MyServiceBack myService;

	@Autowired
	SponsorTrailSiteDAO sunTrailSiteDAO;
	SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
	private static final Log log = LogFactory.getLog(MasterDataService.class);
	public static final String ACCOUNT_SID = "ACa972fb48bea9545d357d2ee6288049b3";
	public static final String AUTH_TOKEN = "e23967a54beb2eab116a028e9e2bf614";

	public List<Role> getAllRoles() {
		List<Role> roles = new ArrayList<Role>();
		try {
			for (com.clinivapps.entity.RoleEntity roleEntity : roleDAO.findAll()) {
				Role role = new Role();
				role.setRoleId(roleEntity.getRoleId());
				role.setName(roleEntity.getRoleName());
				role.setDescription(roleEntity.getRoleDesc());
				roles.add(role);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return roles;
	}

	public void createVideo() {
		Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
		Room room = Room.creator().setUniqueName("V202020").create();

		System.out.println(room.getSid());
	}

	public void getImagePDF() {
		try {

			final String SRC = "https://sunpharma.cliniv.in/data/files/mihsun/Protocol.pdf";

			File file = File.createTempFile("temp", ".pdf");

			URI uri = new URI(SRC);

			URL url = uri.toURL();
			FileUtils.copyURLToFile(url, file);

			FileOutputStream fileOutputStream = new FileOutputStream(file);

			PdfReader reader = new PdfReader(SRC);
			PdfStamper stamper = new PdfStamper(reader, fileOutputStream);
			int n = reader.getNumberOfPages();
			stamper.insertPage(reader.getNumberOfPages() + 1, reader.getPageSize(1));

			String imgUrl = "https://kodejava.org/wp-content/uploads/2017/01/kodejava.png";
			Image image = Image.getInstance(imgUrl);
			PdfImage stream = new PdfImage(image, "", null);
			// stream.put(new PdfName("ITXT_SpecialId"), new PdfName("123456789"));
			PdfIndirectObject ref = stamper.getWriter().addToBody(stream);
			image.setDirectReference(ref.getIndirectReference());
			image.setAbsolutePosition(10, 10);
			Rectangle psize = reader.getPageSize(1);
			System.out.print(psize.getWidth() + "-" + psize.getHeight() + "-" + image.getHeight());
			image.scaleAbsolute(psize.getWidth() - 20, image.getHeight());
			PdfContentByte over = stamper.getOverContent(n + 1);
			over.addImage(image);
			stamper.close();
			reader.close();
			System.out.println(file.getAbsolutePath());

			SourceDocumentsEntity siteDocEntity = new SourceDocumentsEntity();
			siteDocEntity.setStatus("OPEN");
			siteDocEntity.setTitle("Test");
			siteDocEntity.setFileType("PDF");
			// siteDocEntity.setCategory("Test");
			siteDocEntity.setPatientId("1234");
			siteDocEntity.setUserId(1);
			siteDocEntity.setCreatedDate(Calendar.getInstance().getTime());
			byte[] byteArray = FileUtils.readFileToByteArray(file);
			System.out.println(byteArray);

			String pdfFile = ClinIVProperty.getInstance().getProperties("cliniv.home") + "/files/mihsun/";
			pdfFile += FileUtil.copyBytesToFile(byteArray, ClinIVProperty.getInstance().getProperties("files.loc"),
					"Test" + ".pdf");
			siteDocEntity.setFileUrl(pdfFile);

			sourceDocumentDAO.persist(siteDocEntity);

			if (file.delete()) {
				System.out.println("File deleted successfully");
			} else {
				System.out.println("Failed to delete the file");
			}

		} catch (URISyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (DocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public Map<String, List<DemographicReportModel>> getDemographicDataDownload(Integer siteId) {
		Map<String, List<DemographicReportModel>> reportDataHMap = new HashMap<String, List<DemographicReportModel>>();
		try {
			List<DemographicReportModel> dataReports = new ArrayList<DemographicReportModel>();
			SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
			List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
			if (siteId == 0) {
				entities = studyPatientsDAO.findByStatusNotSemi("SEMI-SUBMITTED");
			} else {
				entities = studyPatientsDAO.findBySiteAndStatusWeb(siteId);
			}
			if (entities != null) {
				for (StudyPatientsEntity e : entities) {
					DemographicReportModel model = new DemographicReportModel();
					model.setIntials(e.getInitials());
					model.setPatientid(e.getPatientId());
					if (e.getRegisteredDate() != null) {
						model.setRegisteredDate(dateTimeFormat.parse(e.getRegisteredDate().toString()));
					}
					model.setSerialNumber(e.getSerialNumber());
					dataReports.add(model);
				}
				reportDataHMap.put("DemographicReport", dataReports);
			} else {
				reportDataHMap = null;
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}

	public Map<String, List<TreatmentReportModel>> getTreatmentDataDownload(Integer siteId) {
		Map<String, List<TreatmentReportModel>> reportDataHMap = new HashMap<String, List<TreatmentReportModel>>();
		try {
			List<TreatmentReportModel> dataReports = new ArrayList<TreatmentReportModel>();
			List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
			if (siteId == 0) {
				entities = crfSectionDAO.findBySectionId(1);
			} else {
				List<StudyPatientsEntity> patEnt = studyPatientsDAO.findBySiteAndStatusWeb(siteId);
				for (StudyPatientsEntity pe : patEnt) {
					List<CRFSectionsEntity> pEntities = crfSectionDAO.findBySectionAndPatient(1, pe.getPatientId());
					entities.addAll(pEntities);
				}
			}
			if (entities != null) {
				for (CRFSectionsEntity e : entities) {
					TreatmentReportModel model = new TreatmentReportModel();
					List<CRFQuestionsEntity> qEntities = crfQuestionsDAO.findByCategoryId(e.getSectionId());
					model.setPatientId(e.getPatientId());
					StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(e.getPatientId());
					model.setPatientNumber(patEnt.getSerialNumber());
					for (CRFQuestionsEntity qe : qEntities) {

						switch (qe.getQuestionId()) {
						case 1:
							model.setFamilyHistory(qe.getAnswer());
							break;
						case 2:
							model.setHypertension(qe.getAnswer());
							break;
						case 3:
							model.setHypertensionYes(qe.getAnswer());
							break;
						case 4:
							model.setDyslipidemia(qe.getAnswer());
							break;
						case 5:
							model.setDyslipidemiaYes(qe.getAnswer());
							break;
						case 6:
							model.setDyslipidemiaTreatmentDetails(qe.getAnswer());
							break;
						case 7:
							model.setDoseStatinTherapy(qe.getAnswer());
							break;
						case 8:
							model.setDoseStatinTherapyYes(qe.getAnswer());
							break;
						case 9:
							model.setDoseStatinTherapyValue(qe.getAnswer());
							break;
						case 10:
							model.setConfirmedTypediabetes(qe.getAnswer());
							break;
						case 11:
							model.setYearsDiagnosis(qe.getAnswer());
							break;
						case 12:
							model.setCurrentTreatmentDetails(qe.getAnswer());
							break;
						case 13:
							model.setHistoryofCoronaryArteryDisease(qe.getAnswer());
							break;
						case 14:
							model.setHistoryofMI(qe.getAnswer());
							break;
						case 15:
							model.setCoronaryInterventionDone(qe.getAnswer());
							break;
						case 16:
							model.setTypeofIntervention(qe.getAnswer());
							break;
						case 17:
							model.setHistoryofStroke(qe.getAnswer());
							break;
						case 18:
							model.setTypeofStroke(qe.getAnswer());
							break;
						case 19:
							model.setAntiplatelettherapy(qe.getAnswer());
							break;
						case 20:
							model.setAntiplatelettherapyYes(qe.getAnswer());
							break;
						case 21:
							model.setPriorHistoryCKD(qe.getAnswer());
							break;
						case 22:
							model.setStageofCKD(qe.getAnswer());
							break;
						default:
							break;
						}
					}
					dataReports.add(model);
				}
				reportDataHMap.put("TreatmentReport", dataReports);
			} else {
				reportDataHMap = null;
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}

	public Map<String, List<InvestigationsReportModel>> getInvestigationsDataDownload(Integer siteId) {
		Map<String, List<InvestigationsReportModel>> reportDataHMap = new HashMap<String, List<InvestigationsReportModel>>();
		try {
			List<InvestigationsReportModel> dataReports = new ArrayList<InvestigationsReportModel>();
			List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
			if (siteId == 0) {
				entities = crfSectionDAO.findBySectionId(2);
			} else {
				List<StudyPatientsEntity> patEnt = studyPatientsDAO.findBySiteAndStatusWeb(siteId);
				for (StudyPatientsEntity pe : patEnt) {
					List<CRFSectionsEntity> pEntities = crfSectionDAO.findBySectionAndPatient(2, pe.getPatientId());
					entities.addAll(pEntities);
				}
			}
			if (entities != null) {
				for (CRFSectionsEntity e : entities) {
					InvestigationsReportModel model = new InvestigationsReportModel();
					model.setPatientId(e.getPatientId());
					StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(e.getPatientId());
					model.setPatientNumber(patEnt.getSerialNumber());
					List<CRFQuestionsEntity> qEntities = crfQuestionsDAO.findByCategoryId(e.getSectionId());
					for (CRFQuestionsEntity qe : qEntities) {
						switch (qe.getQuestionId()) {
						case 23:
							model.setLipidProfile(qe.getAnswer());
							break;
						case 24:
							model.setTotalCholesterol(qe.getAnswer());
							break;
						case 25:
							model.setlDLC(qe.getAnswer());
							break;
						case 26:
							model.sethDLC(qe.getAnswer());
							break;
						case 27:
							model.setVldl(qe.getAnswer());
							break;
						case 28:
							model.setTg(qe.getAnswer());
							break;
						case 29:
							model.setDiabetesProfile(qe.getAnswer());
							break;
						case 30:
							model.setHba1c(qe.getAnswer());
							break;
						case 31:
							model.setFastingBg(qe.getAnswer());
							break;
						case 32:
							model.setpPBG(qe.getAnswer());
							break;
						case 33:
							model.setRenalProfile(qe.getAnswer());
							break;
						case 34:
							model.setSerumCreatinine(qe.getAnswer());
							break;
						case 35:
							model.setUrineAlbumin(qe.getAnswer());
							break;
						case 36:
							model.setHsCRP(qe.getAnswer());
							break;
						case 37:
							model.setHsCRPYes(qe.getAnswer());
							break;
						case 38:
							model.setcTAngiography(qe.getAnswer());
							break;
						case 39:
							model.setcAC(qe.getAnswer());
							break;
						default:
							break;
						}
					}
					dataReports.add(model);

				}
				reportDataHMap.put("InvestigationsReport", dataReports);
			} else {
				reportDataHMap = null;
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}

	public Map<String, ConsolidatedReportModel> getConsildatedDataDownload(String patientId, Integer visitId) {
		Map<String, ConsolidatedReportModel> reportDataHMap = new HashMap<String, ConsolidatedReportModel>();
		try {
			StudyPatientsEntity pe = studyPatientsDAO.findByPatientId(patientId);
			ConsolidatedReportModel model = new ConsolidatedReportModel();
			List<CRFSectionsEntity> sEntities = crfSectionDAO.findByVisitAndPatient(visitId, pe.getPatientId());
			if (sEntities.size() > 0) {
				System.out.print("ValueC" + sEntities.size());
				List<CRFSectionModelN> sections = new ArrayList<CRFSectionModelN>();
				for (CRFSectionsEntity sEnt : sEntities) {
					CRFSectionModelN newModel = new CRFSectionModelN();
					int qCount = 1;
					List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
					newModel.setSectionId(sEnt.getStudySectionId());
					if (sEnt.getTitle().contains(" / ")) {
						newModel.setTitle(sEnt.getTitle().replaceAll(" / ", ""));
					} else {
						newModel.setTitle(sEnt.getTitle());
					}
					newModel.setCreatedDate(dateTimeFormat.format(sEnt.getCreatedDate()));
					List<CRFQuestionsEntity> qEntities = crfQuestionsDAO.findByCategoryId(sEnt.getSectionId());
					for (CRFQuestionsEntity qEnt : qEntities) {
						CRFQuestionModel qModel = new CRFQuestionModel();
						qModel.setAnswer(qEnt.getAnswer());
						qModel.setQuestionId(qEnt.getQuestionId());
						qModel.setSectionId(sEnt.getStudySectionId());
						qModel.setTitle(questionDAO.findByQuestionId(qEnt.getQuestionId()).getQuestionTitle());
						qModel.setStudyId(0);
						questions.add(qModel);
					}

					newModel.setQuestions(questions);
					if (!lookupPerson(sections, sEnt.getStudySectionId())) {
						sections.add(newModel);
					} else {
						for (int i = 0; i < sections.size(); i++) {
							CRFSectionModelN crfSectionModelN = sections.get(i);
							if (sEnt.getStudySectionId() == crfSectionModelN.getSectionId()) {
								List<CRFQuestionModel> newQuestions = new ArrayList<CRFQuestionModel>();
								newQuestions.addAll(questions);
								newQuestions.addAll(crfSectionModelN.getQuestions());
								if (sEnt.getStudySectionId() == 9) {
									qCount = qCount + 1;
									System.out.print(sEnt.getStudySectionId());
									newQuestions.get(0).setStudyId(qCount);
								}
								crfSectionModelN.setQuestions(newQuestions);
							}
						}
					}
				}
				model.setSections(sections);
				model.setPatientid(pe.getPatientId());
				reportDataHMap.put("ConsildatedReport", model);
			} else {
				reportDataHMap = null;
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}

	public boolean lookupPerson(List<CRFSectionModelN> list, Integer secId) {
		return list.stream().anyMatch(p -> p.getSectionId().equals(secId));

//		boolean status = false;
//		String statusStr = "";
//		for (CRFSectionModelN crfSectionModelN : list) {
//			System.out.print("Sec:" + crfSectionModelN.getSectionId() + ":" + secId);
//			if (secId == crfSectionModelN.getSectionId()) {
//				statusStr = statusStr + "true";
//			}
//		}
//		System.out.print("F:" + statusStr);
//		if (statusStr.contains("true")) {
//			status = true;
//		}
//		return status;
	}

	public Map<String, List<LogReportModel>> getAllLogReportsDownload(String startDate, String endDate) {
		Map<String, List<LogReportModel>> reportDataHMap = new HashMap<String, List<LogReportModel>>();
		try {
			List<LogReportModel> logReports = new ArrayList<LogReportModel>();

			Date strDate = dateTimeFormat.parse(startDate + " 00:00:00");
			Date endate = dateTimeFormat.parse(endDate + " 23:59:59");
			List<LogReportEntity> entities = logReportDAO.findByDate(strDate, endate);
			if (entities != null) {
				for (LogReportEntity e : entities) {
					LogReportModel model = new LogReportModel();
					model.setActivity(e.getActivity());
					model.setDescription(e.getDescription());
					if (e.getQuestionId() != null) {
						QuestionsEntity questEnt = questionDAO.findByQuestionId(e.getQuestionId());
						model.setFieldName(questEnt.getQuestionTitle());
					}
					model.setOriginalAnswer(e.getOriginalAnswer());
					model.setModifiedAnswer(e.getModifiedAnswer());
					model.setTrailParticipant(e.getTrialParticipant());
					model.setSiteId("1");
					if (e.getUserId() != null) {
						UserEntity user = userDAO.findByUserId(e.getUserId());
						if (user.getRole() != null) {
							RoleEntity role = roleDAO.findByRoleId(user.getRole());
							model.setRoleName(role.getRoleName());
							if (role.getRoleId() == 3 || role.getRoleId() == 4 || role.getRoleId() == 5) {
								StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(e.getTrialParticipant());
								if (patEnt.getTrailSiteId() != null) {
									model.setSiteId(patEnt.getTrailSiteId().toString());
								}
							}
						} else {
							model.setSiteId("0");
						}
					}
					model.setCreatedDate(dateTimeFormat.parse(e.getCreatedDate().toString()));
					logReports.add(model);
				}
				reportDataHMap.put("LogReports", logReports);
			} else {
				reportDataHMap = null;
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}

	public Map<String, List<BasicDataReportModel>> getBasicDataDownloadByDate(String startDate, String endDate) {
		Map<String, List<BasicDataReportModel>> reportDataHMap = new HashMap<String, List<BasicDataReportModel>>();
		try {
			List<BasicDataReportModel> dataReports = new ArrayList<BasicDataReportModel>();
			SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
			List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();

			startDate = startDate + " 00:00:00";
			endDate = endDate + " 23:59:59";

			entities = studyPatientsDAO.findByDate(dateTimeFormat.parse(startDate), dateTimeFormat.parse(endDate));

			if (entities != null) {
				for (StudyPatientsEntity e : entities) {
					BasicDataReportModel model = new BasicDataReportModel();
					model.setPatientName(e.getInitials());
					model.setPatientId(e.getPatientId());
					if (e.getRegisteredDate() != null) {
						model.setRegDate(dateTimeFormat.parse(e.getRegisteredDate().toString()));
					}
					model.setPatientStatus(e.getStatus());
					TrailSiteEntity siteEnt = trailSiteDAO.findBySiteId(e.getTrailSiteId());
					model.setSiteCode(siteEnt.getSiteCode());
					model.setSiteName(siteEnt.getSiteName());

//					List<SourceDocumentsEntity> sourceDocumentsEntities = sourceDocumentDAO
//							.findByCategorypatient(e.getPatientId(), "History,");
//					if (sourceDocumentsEntities.size() > 0) {
//						model.setPrescription("TRUE");
//					} else {
//						model.setPrescription("FALSE");
//					}
//					List<SourceDocumentsEntity> sourceDocumentsEntitiesInv = sourceDocumentDAO
//							.findByCategorypatient(e.getPatientId(), "Investigation");
//					if (sourceDocumentsEntitiesInv.size() > 0) {
//						model.setInvestigation("TRUE");
//					} else {
//						model.setInvestigation("FALSE");
//					}
					dataReports.add(model);
				}
				reportDataHMap.put("BasicDataReport", dataReports);
			} else {
				reportDataHMap = null;
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}

	public Map<String, List<PatientCountReportModel>> getPatientCountDataDownload() {
		Map<String, List<PatientCountReportModel>> reportDataHMap = new HashMap<String, List<PatientCountReportModel>>();
		try {
			List<PatientCountReportModel> dataReports = new ArrayList<PatientCountReportModel>();
			List<TrailSiteEntity> siteEntities = trailSiteDAO.findAll();
			for (int i = 0; i < siteEntities.size(); i++) {
				SiteUsersEntity siteUserEnt = siteUserDAO.findBySiteIdAndQualification(siteEntities.get(i).getId(),
						"COINV");
				PatientCountReportModel model = new PatientCountReportModel();
				int submittedCount = studyPatientsDAO.findByStatusAndSiteId("SUBMITTED", siteEntities.get(i).getId())
						.size();
				int approvedCount = studyPatientsDAO.findByStatusAndSiteId("APPROVED", siteEntities.get(i).getId())
						.size();
				model.setSiteCode(siteEntities.get(i).getSiteCode());
				model.setSubmittedPatientCount(submittedCount);
				model.setApprovedPatientCount(approvedCount);
				model.setSiteName(siteEntities.get(i).getSiteName());
				UserEntity user = userDAO.findByUserId(siteUserEnt.getUserId());
				model.setDoctorName(user.getFullName());
				dataReports.add(model);
			}
			reportDataHMap.put("PatientCountReport", dataReports);

		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}

	public void createLogReport(LogReportModel model) {
		LogReportEntity entity = new LogReportEntity();
		entity.setActivity(model.getActivity());
		entity.setDescription(model.getDescription());
		entity.setUserId(model.getUserId());
		entity.setCreatedDate(model.getCreatedDate());
		if (model.getCategoryId() != null) {
			entity.setCategoryId(Integer.parseInt(model.getCategoryId()));
		}
		entity.setQuestionId(model.getQuestionId());
		entity.setOriginalAnswer(model.getOriginalAnswer());
		entity.setModifiedAnswer(model.getModifiedAnswer());
		entity.setTrialParticipant(model.getTrailParticipant());
		logReportDAO.persist(entity);
	}

	public Map<String, List<SiteCountReportModel>> getSiteCountDataDownload() {
		Map<String, List<SiteCountReportModel>> reportDataHMap = new HashMap<String, List<SiteCountReportModel>>();
		try {
			SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
			List<SiteCountReportModel> dataReports = new ArrayList<SiteCountReportModel>();
			List<SponsorTrailSiteEntity> siteEntities = sunTrailSiteDAO.findAll();
			for (int i = 0; i < siteEntities.size(); i++) {
				SponsorTrailSiteEntity sunSiteEntity = siteEntities.get(i);
				SiteCountReportModel model = new SiteCountReportModel();
				BeanUtils.copyProperties(sunSiteEntity, model);
				if (sunSiteEntity.getSponsorRemarks().equals("null")) {
					model.setSunRemarks("");
				}
				if (sunSiteEntity.getInvEmailDate() != null) {
					model.setInvEmailDate(dateTimeFormat.format(sunSiteEntity.getInvEmailDate()));
				}

				if (sunSiteEntity.getInvEmailStatus().equals("null")) {
					model.setInvEmailStatus("");
				}
				if (sunSiteEntity.getInvMobileStatus().equals("null")) {
					model.setInvMobileStatus("");
				}

				TrailSiteEntity siteEnt = trailSiteDAO.findBySiteCode(sunSiteEntity.getSiteCode().trim());
				int submittedCount = 0;
				int approvedCount = 0;
				List<StudyPatientsEntity> patEntitesSub = studyPatientsDAO.findByStatusAndSiteId("SUBMITTED",
						siteEnt.getId());
				if (patEntitesSub != null) {
					submittedCount = patEntitesSub.size();
				}
				List<StudyPatientsEntity> patEntitesApproved = studyPatientsDAO.findByStatusAndSiteId("APPROVED",
						siteEnt.getId());
				if (patEntitesApproved != null) {
					approvedCount = patEntitesApproved.size();
				}
				model.setSiteCode(siteEntities.get(i).getSiteCode());
				model.setSubmittedPatientCount(submittedCount);
				model.setApprovedPatientCount(approvedCount);
				dataReports.add(model);
			}
			reportDataHMap.put("SiteCountReport", dataReports);

		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}

	public Map<String, ConsolidatedReportModel> getConsildatedDataDownloadByVisit(Integer visitId) {
		Map<String, ConsolidatedReportModel> reportDataHMap = new HashMap<String, ConsolidatedReportModel>();
		try {
			ConsolidatedReportModel model = new ConsolidatedReportModel();
			List<Object[]> entitesNew = secDAO.findByVisitIdS(visitId);
			
			List<CRFSectionModelN> sectionsN = new ArrayList<CRFSectionModelN>();
			if (entitesNew != null) {
				for (Object[] e : entitesNew) {
					CRFSectionModelN modelS = new CRFSectionModelN();
					modelS.setSectionId(Integer.parseInt(e[0].toString()));
					modelS.setVisitId(visitId);
					modelS.setTitle(e[3].toString());
					modelS.setCreatedDate(e[5].toString());
					List<CRFSectionsEntity> sections = crfSectionDAO.findByVisitSection(visitId, modelS.getSectionId());
					List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
					List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
					for (QuestionsEntity qEnt : qEntS) {
						CRFQuestionModel qModel = new CRFQuestionModel();
						List<CRFQuestionModel> answers = new ArrayList<CRFQuestionModel>();
						for (CRFSectionsEntity section : sections) {
							List<CRFQuestionsEntity> qEntities = crfQuestionsDAO.findByCategoryQuestionId(section.getSectionId(),qEnt.getQuestionId());
							for (CRFQuestionsEntity qEntN : qEntities) {
								CRFQuestionModel qModelN = new CRFQuestionModel();
								qModelN.setAnswer(qEntN.getAnswer());
								qModelN.setQuestionId(qEnt.getQuestionId());
								qModelN.setPatientId(qEntN.getPatientId());
								StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(qEntN.getPatientId());
								qModelN.setPatientName(patEnt.getInitials());
								qModelN.setScrNumber(patEnt.getScrNumber());
								qModelN.setRandomNumber(patEnt.getRandNumber());
								answers.add(qModelN);
							}
							qModel.setAnswers(answers);
						}
						qModel.setTitle(qEnt.getQuestionTitle());
						questions.add(qModel);
						modelS.setQuestions(questions);
					}
					// modelS.setTitle(sEnt.getTitle());
					sectionsN.add(modelS);
				}
				model.setSections(sectionsN);
			}
			System.out.print("ValueC" + sectionsN.size() + visitId);
			if (sectionsN.size() > 0) {
				reportDataHMap.put("ConsildatedReportV", model);
			} else {
				reportDataHMap = null;
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}
	public Map<String, List<QueryDownloadModel>> getQueryDownload() {
		Map<String, List<QueryDownloadModel>> reportDataHMap = new HashMap<String, List<QueryDownloadModel>>();
		try {
			List<QueryDetailsEntity> entitesNew = queryDetailsDAO.findAll();
			List<QueryDownloadModel> sectionsN = new ArrayList<QueryDownloadModel>();
			if (entitesNew != null) {
				for (QueryDetailsEntity e : entitesNew) {
					QueryDownloadModel newModel = new QueryDownloadModel();
					newModel.setPatientId(e.getQueryEnt().getPatientId());
					BeanUtils.copyProperties(e, newModel);
					newModel.setCreatedDate(dateTimeFormat.format(e.getCreatedDate()));
					VisitEntity visit = visitDAO.findByVisitId(e.getQueryEnt().getVisitId());
					newModel.setVisitName(visit.getTitle());
					SectionEntity secEnt = sectionDAO.findBySectionId(e.getQueryEnt().getSectionId());
					newModel.setSectionName(secEnt.getTitle());
					newModel.setQuestionName(questionDAO.findByQuestionId(e.getQuestionId()).getQuestionTitle());
					newModel.setQueryId(e.getQueryEnt().getId());
					sectionsN.add(newModel);
				}
			}
			if (sectionsN.size() > 0) {
				reportDataHMap.put("QueryReport", sectionsN);
			} else {
				reportDataHMap = null;
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}
	public Map<String, ConsolidatedReportModel> getConsildatedDataDownloadAllVisits() {
		Map<String, ConsolidatedReportModel> reportDataHMap = new HashMap<String, ConsolidatedReportModel>();
		try {
			ConsolidatedReportModel model = new ConsolidatedReportModel();
			List<SectionEntity> entitesNew = secDAO.findAll();
//			List<SectionEntity> entitesNew = new ArrayList<>();
//			entitesNew.add(secDAO.findBySectionId(2));
			List<CRFSectionModelN> sections = new ArrayList<CRFSectionModelN>();
			if (entitesNew != null) {
				for (SectionEntity e : entitesNew) {
					CRFSectionModelN modelS = new CRFSectionModelN();
					modelS.setSectionId(e.getSectionId());
					modelS.setTitle(e.getTitle());
					List<QuestionsEntity> qEntS = questionDAO.findBySectionId(modelS.getSectionId());
					List<CRFQuestionModel> questions = new ArrayList<CRFQuestionModel>();
					for (QuestionsEntity qEnt : qEntS) {
						CRFQuestionModel qModel = new CRFQuestionModel();
						List<CRFQuestionsEntity> qEntities = crfQuestionsDAO.findByQuestionId(qEnt.getQuestionId());
						List<CRFQuestionModel> answers = new ArrayList<CRFQuestionModel>();
						for (CRFQuestionsEntity qEntN : qEntities) {
							CRFQuestionModel qModelN = new CRFQuestionModel();
							qModelN.setAnswer(qEntN.getAnswer());
							qModelN.setQuestionId(qEnt.getQuestionId());
							qModelN.setPatientId(qEntN.getPatientId());
							StudyPatientsEntity patEnt = studyPatientsDAO.findByPatientId(qEntN.getPatientId());
							qModelN.setPatientName(patEnt.getInitials());
							qModelN.setScrNumber(patEnt.getScrNumber());
							qModelN.setRandomNumber(patEnt.getRandNumber());
							CRFSectionsEntity crfSectionsEntity = crfSectionDAO.findByCategoryId(qEntN.getCategoryId());
							VisitEntity visitEnt = visitDAO.findByVisitId(crfSectionsEntity.getVisitId());
							qModelN.setVisitName(visitEnt.getTitle());
							answers.add(qModelN);
						}
						qModel.setQuestionId(qEnt.getQuestionId());
						qModel.setTitle(qEnt.getQuestionTitle());
						qModel.setAnswers(answers);
						questions.add(qModel);
						modelS.setQuestions(questions);
					}
					// modelS.setTitle(sEnt.getTitle());
					sections.add(modelS);
				}
				model.setSections(sections);
			}
			if (sections.size() > 0) {
				reportDataHMap.put("ConsildatedReportA", model);
			} else {
				reportDataHMap = null;
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return reportDataHMap;
	}
	public List<LogReportModel> getAllLogReportsByDate(String startDate, String endDate) {
		List<LogReportModel> logReports = new ArrayList<LogReportModel>();
		try {
			Date strDate = dateTimeFormat.parse(startDate + " 00:00:00");
			Date endate = dateTimeFormat.parse(endDate + " 23:59:59");
			List<LogReportEntity> entities = logReportDAO.findByDate(strDate, endate);
			if (entities != null) {
				for (LogReportEntity e : entities) {
					LogReportModel model = new LogReportModel();
					model.setActivity(e.getActivity());
					model.setDescription(e.getDescription());
					model.setSiteId("1");
					if (e.getUserId() != null) {
						UserEntity user = userDAO.findByUserId(e.getUserId());
						if (user.getRole() != null) {
							RoleEntity role = roleDAO.findByRoleId(user.getRole());
							model.setRoleName(role.getRoleName());

						} else {
							model.setRoleName("");
						}
						model.setUserName(user.getFullName());
					}
					model.setCreatedDate(e.getCreatedDate());
					model.setRemarks("");
					model.setCreatedDateStr(dateTimeFormat.format(e.getCreatedDate()));
					logReports.add(model);
				}
			}
		} catch (Exception e2) {
			e2.printStackTrace();
		}
		return logReports;
	}
	public List<DownloadLogsModel> findAllLogsDownload() {
		List<DownloadLogsModel> sectionList = new ArrayList<DownloadLogsModel>();
		try {
			List<DownloadLogsEntity> entities = downloadLogsDAO.findAllFilter();
			if (entities != null)
				for (DownloadLogsEntity e : entities) {
					DownloadLogsModel model = new DownloadLogsModel();
					BeanUtils.copyProperties(e, model);
					model.setCreatedDate(dateTimeFormat.format(e.getCreatedDate()));
					UserEntity userEnt = userDAO.findByUserId(e.getUserId());
					model.setUserName(userEnt.getFullName());
					sectionList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}
	public List<DownloadLogsModel> findAllLogsDownloadByType(String category) {
		List<DownloadLogsModel> sectionList = new ArrayList<DownloadLogsModel>();
		try {
			List<DownloadLogsEntity> entities = downloadLogsDAO.findByCategory(category);
			if (entities != null)
				for (DownloadLogsEntity e : entities) {
					DownloadLogsModel model = new DownloadLogsModel();
					BeanUtils.copyProperties(e, model);
					model.setCreatedDate(dateTimeFormat.format(e.getCreatedDate()));
					UserEntity userEnt = userDAO.findByUserId(e.getUserId());
					model.setUserName(userEnt.getFullName());
					sectionList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}
//	public void createNewLog(String category, Integer userId) {
//		DownloadLogsEntity logEnt = new DownloadLogsEntity();
//		logEnt.setCategory(category);
//		logEnt.setUserId(userId);
//		logEnt.setCreatedDate(Calendar.getInstance().getTime());
//		logEnt.setStatus("Inprogress");
//		Date dNow = new Date();
//		SimpleDateFormat ft = new SimpleDateFormat("yyMMddhhmmssMs");
//		String datetime = ft.format(dNow);
//		logEnt.setFileCode(datetime);
//		downloadLogsDAO.persist(logEnt);
//		myService.processQueryDownload(datetime, category);
////		if (category.equals("Query")) {
//////			myService.processQueryDownload(datetime);
//////			new Thread(new Runnable() {
//////			    @Override public void run() {
//////			    	createQueryDownload(datetime);
//////			    }
//////			}).start();
////		}
//		
//	}
//	public void createNewLog(String category, Integer userId, String startDate, String endDate, 
//			Integer secId, Integer vstId, String patientId) {
//		DownloadLogsEntity logEnt = new DownloadLogsEntity();
//		logEnt.setCategory(category);
//		Integer sectionId = 0;
//		if (category.contains("Audit")) {
//			logEnt.setCategory(category + " From: " + startDate + " To:" + endDate);
//		}
//		if (category.contains("Form")) {
//			sectionId = secId;
//			logEnt.setCategory("Form Name: " + secDAO.findBySectionId(secId).getTitle());
//		}
//		if (category.contains("Visit")) {
//			sectionId = vstId;
//			logEnt.setCategory("Visit Name: " + visitDAO.findByVisitId(vstId).getTitle());
//		}
//		if (category.contains("Patient")) {
//			sectionId = vstId;
//			logEnt.setCategory("Patient Cosolidated Data: " + patientId);
//		}
//		logEnt.setUserId(userId);
//		logEnt.setCreatedDate(Calendar.getInstance().getTime());
//		logEnt.setStatus("Inprogress");
//		Date dNow = new Date();
//		SimpleDateFormat ft = new SimpleDateFormat("yyMMddhhmmssMs");
//		String datetime = ft.format(dNow);
//		logEnt.setFileCode(datetime);
//		downloadLogsDAO.persist(logEnt);
//		myService.processQueryDownload(datetime, category, startDate, endDate, sectionId, patientId);		
//	}
	public void createNewLog(String category, Integer userId, String startDate, String endDate, 
			String secId, String vstId, String patientId) {
		String sectionId = "";
		DownloadLogsEntity logEnt = new DownloadLogsEntity();
		logEnt.setCategory(category);
		if (category.contains("Audit")) {
			logEnt.setCategory(category + " From: " + startDate + " To:" + endDate);
		}
		if (category.contains("Form")) {
			sectionId = secId;
			if(secId.contains(",")) {
				String[] formArrs = secId.split(",");
		        StringBuilder sb = new StringBuilder();
		        for (String id : formArrs) {
		            SectionEntity section = secDAO.findBySectionId(Integer.parseInt(id.trim()));
		            if (section != null) {
		                if (sb.length() > 0) {
		                    sb.append(", "); // separator
		                }
		                sb.append(section.getTitle());
		            }
		        }
		        logEnt.setCategory("Form Names: " + sb.toString());
			}
			else {
				logEnt.setCategory("Form Name: " + secDAO.findBySectionId(Integer.parseInt(secId)).getTitle());
			}
		}
		if (category.contains("Visit")) {
			sectionId = secId;
			if(secId.contains(",")) {
				String[] formArrs = secId.split(",");
		        StringBuilder sb = new StringBuilder();
		        for (String id : formArrs) {
		            VisitEntity section = visitDAO.findByVisitId(Integer.parseInt(id.trim()));
		            if (section != null) {
		                if (sb.length() > 0) {
		                    sb.append(", "); // separator
		                }
		                sb.append(section.getTitle());
		            }
		        }
		        logEnt.setCategory("Visit Names: " + sb.toString());
			}
			else {
				logEnt.setCategory("Visit Name: " + visitDAO.findByVisitId(Integer.parseInt(secId)).getTitle());
			}
		}
//		if (category.contains("Visit")) {
//			sectionId = vstId;
//			logEnt.setCategory("Visit Name: " + visitDAO.findByVisitId(vstId).getTitle());
//		}
		if (category.contains("Patient")) {
			sectionId = vstId;
			logEnt.setCategory("Patient Cosolidated Data: " + patientId);
		}
		logEnt.setUserId(userId);
		logEnt.setCreatedDate(Calendar.getInstance().getTime());
		logEnt.setStatus("Inprogress");
		Date dNow = new Date();
		SimpleDateFormat ft = new SimpleDateFormat("yyMMddhhmmssMs");
		String datetime = ft.format(dNow);
		logEnt.setFileCode(datetime);
		downloadLogsDAO.persist(logEnt);
		downloadLogsDAO.flush();
		Integer recId = logEnt.getId();
		DownloadLogsEntity fetched = downloadLogsDAO.findById(recId);
		myService.processQueryDownload(datetime, category, startDate, endDate, sectionId, patientId,userId,fetched);		
	}
}
