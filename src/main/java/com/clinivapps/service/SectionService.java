package com.clinivapps.service;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import com.clinivapps.dao.StudyDAO;
import com.clinivapps.dao.StudyPatientsDAO;
import com.clinivapps.dao.TrailSiteDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.dao.VisitDAO;
import com.clinivapps.dao.CRFQuestionDAO;
import com.clinivapps.dao.CRFQuestionMedicationDAO;
import com.clinivapps.dao.CRFSectionDAO;
import com.clinivapps.dao.LogReportDAO;
import com.clinivapps.dao.PatientVisitDAO;
import com.clinivapps.dao.QueryDAO;
import com.clinivapps.dao.QuestionDAO;
import com.clinivapps.dao.SectionDAO;
import com.clinivapps.entity.VisitEntity;
import com.clinivapps.entity.CRFQuestionsEntity;
import com.clinivapps.entity.CRFQuestionsMedicationEntity;
import com.clinivapps.entity.CRFSectionsEntity;
import com.clinivapps.entity.LogReportEntity;
import com.clinivapps.entity.PatientVisitEntity;
import com.clinivapps.entity.QueriesEntity;
import com.clinivapps.entity.QuestionsEntity;
import com.clinivapps.entity.SectionEntity;
import com.clinivapps.entity.StudyEntity;
import com.clinivapps.entity.StudyPatientsEntity;
import com.clinivapps.entity.TrailSiteEntity;
import com.clinivapps.entity.UserEntity;
import com.clinivapps.model.AEEmailReportModel;
import com.clinivapps.model.CRFQuestionMedicationModel;
import com.clinivapps.model.CRFQuestionModel;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.Mail;
import com.clinivapps.model.QueryModel;
import com.clinivapps.model.SectionModel;
import com.clinivapps.model.StudyVisitModel;
import com.clinivapps.model.VisitQuestionModel;
import com.clinivapps.model.VisitSectionModel;

@Service("sectionService")
@Transactional
public class SectionService {

	@Autowired
	SectionDAO sectionDAO;

	@Autowired
	StudyDAO studyDAO;

	@Autowired
	CRFQuestionDAO crfQuestionDAO;

	@Autowired
	CRFSectionDAO crfSectionDAO;

	@Autowired
	QuestionDAO questionDAO;

	@Autowired
	LogReportDAO logReportDAO;

	@Autowired
	StudyPatientsDAO studyPatientDAO;

	@Autowired
	PatientVisitDAO patientVisitDAO;

	@Autowired
	VisitDAO visitDAO;

	@Autowired
	EmailService emailService;

	@Autowired
	QueryService queryService;

	@Autowired
	MasterDataService masterDataService;

	@Autowired
	UserDAO userDAO;

	@Autowired
	QueryDAO queryDAO;

	@Autowired
	TrailSiteDAO trialSiteDAO;

	@Autowired
	CRFQuestionMedicationDAO medicationDAO;

	DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	DateFormat dyformatter = new SimpleDateFormat("yyyy-MM-dd");
	DateFormat timeformatter = new SimpleDateFormat("HH:mm:ss");

	public SimpleDateFormat getDateYearFormat() {
		SimpleDateFormat dateYearFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		dateYearFormat.setTimeZone(TimeZone.getTimeZone("Asia/Kolkata"));
		dateYearFormat.setTimeZone(TimeZone.getTimeZone("Asia/Calcutta"));
		return dateYearFormat;
	}

	public SimpleDateFormat getDateFormat() {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		dateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Kolkata"));
		dateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Calcutta"));
		return dateFormat;
	}

	public List<SectionModel> findAll() {
		List<SectionModel> sectionList = new ArrayList<SectionModel>();
		try {
			List<SectionEntity> entities = sectionDAO.findAll();
			if (entities != null) {
				for (SectionEntity e : entities) {
					SectionModel model = new SectionModel();
					model.setSectionId(e.getSectionId());
					model.setTitle(e.getTitle());
					model.setVisitId(e.getVisitId());
					model.setDescription(e.getDescription());
					model.setCreatedDate(formatter.format(e.getCreatedDate()));
					sectionList.add(model);
				}
				sectionList.sort(Comparator.comparing(SectionModel::getTitle, String.CASE_INSENSITIVE_ORDER));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public List<StudyVisitModel> findAllVisits() {
		List<StudyVisitModel> sectionList = new ArrayList<StudyVisitModel>();
		try {
			List<VisitEntity> entities = visitDAO.findAll();
			if (entities != null) {
				for (VisitEntity e : entities) {
					StudyVisitModel model = new StudyVisitModel();
					model.setVisitId(e.getVisitId());
					model.setDescription(e.getDescription());
					model.setFromDay(e.getFromDay());
					model.setToDay(e.getToDay());
					model.setVisitName(e.getTitle());
					sectionList.add(model);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public List<StudyVisitModel> findAllVisitsForDownload() {
		List<StudyVisitModel> sectionList = new ArrayList<StudyVisitModel>();
		try {
			List<VisitEntity> entities = visitDAO.findAll();
			if (entities != null)
				for (VisitEntity e : entities) {
					StudyVisitModel model = new StudyVisitModel();
					model.setVisitId(e.getVisitId());
					model.setDescription(e.getDescription());
					model.setFromDay(e.getFromDay());
					model.setToDay(e.getToDay());
					model.setVisitName(e.getTitle());
					sectionList.add(model);
				}
			StudyVisitModel model = new StudyVisitModel();
			model.setVisitId(0);
			model.setDescription("Additional Forms");
			model.setFromDay(0);
			model.setToDay(0);
			model.setVisitName("Addtional Forms");
			sectionList.add(model);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public List<SectionModel> findByVisitId(Integer visitId) {
		List<SectionModel> sectionList = new ArrayList<SectionModel>();
		try {
//			List<SectionEntity> entities = sectionDAO.findByVisitId(visitId);
//			if (entities != null)
//				for (SectionEntity e : entities) {
//					SectionModel model = new SectionModel();
//					model.setSectionId(e.getSectionId());
//					model.setTitle(e.getTitle());
//					model.setVisitId(e.getVisitId());
//					model.setType(e.getType());
//					model.setDescription(e.getDescription());
//					model.setCreatedDate(formatter.format(e.getCreatedDate()));
//					sectionList.add(model);
//				}
			List<Object[]> entitesNew = sectionDAO.findByVisitIdS(visitId);
			if (entitesNew != null) {
				for (Object[] e : entitesNew) {
					SectionModel model = new SectionModel();
					model.setSectionId(Integer.parseInt(e[0].toString()));
					model.setVisitId(visitId.toString());
					model.setTitle(e[3].toString());
					model.setDescription(e[4].toString());
					model.setType(e[5].toString());
					model.setAccess(e[8].toString());
					model.setPosition(Integer.parseInt(e[2].toString()));
					model.setCreatedDate(e[6].toString());
					sectionList.add(model);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public List<SectionModel> findByPatientVisitSectionId(Integer visitId, Integer sectionId, String patientId) {
		List<SectionModel> sectionList = new ArrayList<SectionModel>();
		try {
			List<CRFSectionsEntity> entities = new ArrayList<>();
			SectionEntity secEnt = sectionDAO.findBySectionId(sectionId);
			if (secEnt.getVisitId().contains(",")) {
				entities = crfSectionDAO.findByVisitSectionAndPatient(visitId, sectionId, patientId);
			} else {
				if (secEnt.getVisitId().equals("0")) {
					entities = crfSectionDAO.findBySectionAndPatient(sectionId, patientId);
				} else {
					entities = crfSectionDAO.findByVisitSectionAndPatient(visitId, sectionId, patientId);
				}
			}
			if (entities != null)
				for (CRFSectionsEntity e : entities) {
					SectionModel model = new SectionModel();
					SectionEntity entity = sectionDAO.findBySectionId(e.getStudySectionId());
					model.setSectionId(e.getSectionId());
					model.setTitle(entity.getTitle());
					model.setType(entity.getType());
					model.setAccess(entity.getAccess());
					model.setVisitId(e.getVisitId().toString());
					model.setStudySectionId(sectionId);
					model.setCreatedDate(formatter.format(e.getCreatedDate()));
					model.setMedicalTerm("");
					if (e.getStudySectionId() == 35) {
						List<CRFQuestionsEntity> dataEnt = crfQuestionDAO.findByCategoryId(e.getSectionId());
						model.setMedicalTerm(dataEnt.get(1).getAnswer());
						if (dataEnt.get(2).getAnswer() != null) {
							model.setStartDate(dataEnt.get(2).getAnswer());
						}
						model.setOngoing("");
						if (dataEnt.get(6).getAnswer() != null) {
							model.setEndDate(dataEnt.get(6).getAnswer());
						}
						model.setSeverity(dataEnt.get(7).getAnswer());
						model.setOutcome(dataEnt.get(4).getAnswer());
					} else if (e.getStudySectionId() == 37) {
						List<CRFQuestionsEntity> dataEnt = crfQuestionDAO.findByCategoryId(e.getSectionId());
						model.setMedicalTerm(dataEnt.get(1).getAnswer());
						if (dataEnt.get(2).getAnswer() != null) {
							model.setStartDate(dataEnt.get(2).getAnswer());
						}
						model.setOngoing(dataEnt.get(3).getAnswer());
						if (dataEnt.get(4).getAnswer() != null) {
							model.setEndDate(dataEnt.get(4).getAnswer());
						}
						model.setSeverity(dataEnt.get(5).getAnswer());
						model.setOutcome(dataEnt.get(6).getAnswer());
					} else if (e.getStudySectionId() == 36) {
						List<CRFQuestionsEntity> dataEnt = crfQuestionDAO.findByCategoryId(e.getSectionId());
						model.setMedicalTerm(dataEnt.get(1).getAnswer());
						if (dataEnt.get(2).getAnswer() != null) {
							model.setStartDate(dataEnt.get(2).getAnswer());
						}
						model.setOngoing(dataEnt.get(3).getAnswer());
						if (dataEnt.get(4).getAnswer() != null) {
							model.setEndDate(dataEnt.get(4).getAnswer());
						}
						model.setSeverity(dataEnt.get(5).getAnswer());
					}
					sectionList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public List<SectionModel> findByPatientVisitId(Integer visitId, String patientId) {
		List<SectionModel> sectionList = new ArrayList<SectionModel>();
		List<SectionModel> newSectionList = new ArrayList<SectionModel>();
		try {
			List<Integer> integerList = new ArrayList<Integer>();
			List<CRFSectionsEntity> crfSectionsC = crfSectionDAO.findByVisitAndPatient(visitId, patientId);
			for (int i = 0; i < crfSectionsC.size(); i++) {
				integerList.add(crfSectionsC.get(i).getStudySectionId());
			}
			Integer vstId = 0;
			if (visitId > 1000) {
				vstId = 1000;
			} else {
				vstId = visitId;
			}
			List<Object[]> entities = sectionDAO.findByVisitIdS(vstId);
//			List<SectionEntity> entities = sectionDAO.findByVisitId(visitId);
			if (entities != null)
				for (Object[] e : entities) {
					SectionModel model = new SectionModel();
					model.setSectionId(Integer.parseInt(e[0].toString()));
					model.setTitle(e[3].toString());
					model.setVisitId(visitId.toString());
					model.setType(e[5].toString());
					model.setDescription(e[4].toString());
					model.setPosition(Integer.parseInt(e[2].toString()));
					model.setCreatedDate(getDateYearFormat().format(getDateYearFormat().parse(e[6].toString())));
					model.setQueryStatus("No");
					model.setQueryId(0);
					model.setAccess(e[8].toString());
//					String queryStr = "";
					List<CRFSectionsEntity> crfSections = crfSectionDAO.findByVisitSectionAndPatient(visitId,
							model.getSectionId(), patientId);
					if (crfSections.size() > 0) {
						model.setFillStatus("SUBMITTED");
						List<QueriesEntity> queries = new ArrayList<>();
						for (CRFSectionsEntity crfSection : crfSections) {
							queries = queryDAO.findByPatientCategory(crfSection.getSectionId(), patientId, "CLOSED");
						}
						if (queries.size() > 0) {
							model.setQueryStatus("Yes");
							model.setQueryId(crfSections.get(0).getSectionId());
						} else {
							model.setQueryStatus("No");
							model.setQueryId(0);
						}
					} else {
						model.setFillStatus("OPEN");
					}
					sectionList.add(model);
				}

			boolean statusC = false;
			List<CRFQuestionsEntity> crfQuestEnts = crfQuestionDAO.findByQuestionAndPatient(529, patientId);
			if (crfQuestEnts.size() > 0) {
				if (crfQuestEnts.get(0).getAnswer().equals("Childbearing Potential")) {
					statusC = true;
				}
			}
			for (int i = 0; i < sectionList.size(); i++) {
				if (sectionList.get(i).getSectionId() == 13) {
					if (statusC) {
						newSectionList.add(sectionList.get(i));
					}
				} else {
					newSectionList.add(sectionList.get(i));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return newSectionList;
	}

	public List<SectionModel> findByFilledDataByPatientId(String patientId) {
		List<SectionModel> sectionList = new ArrayList<SectionModel>();
		try {
			List<Integer> integerList = new ArrayList<Integer>();
			List<CRFSectionsEntity> crfSections = crfSectionDAO.findByPatientId(patientId);
			for (int i = 0; i < crfSections.size(); i++) {
				integerList.add(crfSections.get(i).getStudySectionId());
			}
			List<Object[]> entities = sectionDAO.findByVisitIdS(0);
			if (entities != null) {
				for (Object[] e : entities) {
					SectionModel model = new SectionModel();
					model.setSectionId(Integer.parseInt(e[0].toString()));
					model.setTitle(e[3].toString());
					model.setVisitId("0");
					model.setType(e[5].toString());
					model.setDescription(e[4].toString());
					model.setPosition(Integer.parseInt(e[2].toString()));
					model.setAccess(e[8].toString());
					model.setCreatedDate(getDateYearFormat().format(getDateYearFormat().parse(e[6].toString())));
					if (integerList.contains(model.getSectionId())) {
						model.setFillStatus("SUBMITTED");
					} else
						model.setFillStatus("OPEN");
					sectionList.add(model);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public int daysBetweenDates(String date1, String date2) {
		LocalDate dt1 = LocalDate.parse(date1);
		LocalDate dt2 = LocalDate.parse(date2);

		long diffDays = ChronoUnit.DAYS.between(dt1, dt2);

		return Math.abs((int) diffDays);
	}

	public void createSection(Model model) throws IOException {
		SectionModel sectionModel = (SectionModel) model.asMap().get("section");
		try {

			SectionEntity sectionEntity = new SectionEntity();
			sectionEntity.setVisitId(sectionModel.getVisitId());
			sectionEntity.setDescription(sectionModel.getDescription());
			sectionEntity.setTitle(sectionModel.getTitle());
			sectionEntity.setCreatedDate(Calendar.getInstance().getTime());

			sectionDAO.persist(sectionEntity);
		} catch (Exception e) {
			System.out.println(e);

		}
	}

	public VisitSectionModel findVisitsByPatientAndCategory(Integer categoryId, String patientId) {
		VisitSectionModel model = new VisitSectionModel();
		try {
			CRFSectionsEntity secEntity = crfSectionDAO.findByCategoryId(categoryId);
			List<VisitQuestionModel> questionmodels = new ArrayList<VisitQuestionModel>();
			if (secEntity != null) {
				List<QuestionsEntity> questions = questionDAO.findBySectionId(secEntity.getStudySectionId());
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
						question.setVisibility("VISIBLE");
						question.setVisibleOptions(question.getVisibleOptions());
						questionModel.setSectionId(question.getSectionId());
						CRFQuestionsEntity crfQuestionsEntity = crfQuestionDAO
								.findBySectionQuestionAndCategory(patientId, question.getQuestionId(), categoryId);
						questionModel.setAnswer(crfQuestionsEntity.getAnswer());
						questionmodels.add(questionModel);
					}
				}
			}
			model.setQuestions(questionmodels);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public void sendAEEmail(String patientId) {

		AEEmailReportModel modelData = new AEEmailReportModel();
		StudyPatientsEntity patEnt = studyPatientDAO.findByPatientId(patientId);
		StudyEntity studyEnt = studyDAO.findAll().get(0);
		Map<String, String> valueMap = new HashMap<String, String>();
		Map<String, AEEmailReportModel> valueMapAE = new HashMap<String, AEEmailReportModel>();
		modelData.setPatientName(patEnt.getInitials());
		modelData.setPatientId(patientId);
		modelData.setStudyTitle(studyEnt.getStudyName());
		TrailSiteEntity siteEnt = trialSiteDAO.findBySiteId(patEnt.getTrailSiteId());
		modelData.setSiteNumber(siteEnt.getSiteCode());
		UserEntity userEnt = userDAO.findByUserId(patEnt.getEnrolledUserId());
		modelData.setInvName(userEnt.getFullName());
		valueMapAE.put("data", modelData);

		final Mail mail = new Mail();
		mail.setTemplateName("New Adverse Event");
		mail.setSubject("New Serious Adverse Event - ELU42 Study (Site # " + siteEnt.getSiteCode() + ")");
		mail.setMailTo("bindu.sakshi@orcimedlifesciences.com");
		mail.setMailCc("tarush.ch@cliniv.in");
		mail.setMailBcc("info@cliniv.in");
		valueMap.put("STUDY", "ELU42 Study");
		valueMap.put("PATIENT", patientId);
		valueMap.put("SITE", siteEnt.getSiteCode());
		mail.setValueMap(valueMap);
		emailService.sendMailWithFile(mail);
		//
//		if (device) {
//			Mail mail2 = new Mail();
//			mail2.setTemplateName("New Adverse Event Device");
//			mail2.setSubject("Device Malfunction - Teleflex Urolift Study (Site # " + siteEnt.getSiteCode() + ")");
//			// String[] bccUsers = new String[]
//			// {"info@cliniv.in",userEnt.getEmailId(),"Vivek.Vijayendra@teleflex.com","harleen.kaur@teleflex.com","madhusudhan.bhemappavenkatesh@teleflex.com","yashashri.naik@eversana.com","rohit.dang@eversana.com","hitesh.bharucha@eversana.com","rohit.mandlik@eversana.com","Shreyansh.rai@eversana.com"};
//			String[] bccUsers2 = new String[] { "venkat@cliniv.in" };
//			mail2.setMultipleMailBcc(bccUsers2);
//			mail2.setValueMap(valueMap);
//			mail2.setValueMapObj(valueMapAE);
//			emailService.sendMailWithFile(mail2);
//		}
	}

	public void approveQuestions(List<CRFQuestionModel> crfQuestionList) throws IOException {
		try {
			PatientVisitEntity crfEntity = patientVisitDAO.findByPatientAndVisitId(
					crfQuestionList.get(0).getPatientId(), crfQuestionList.get(0).getVisitId());
			if (crfEntity.getPatientId() != null) {
				crfEntity.setApprovalStatus("VERFIFIED");
				patientVisitDAO.merge(crfEntity);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public List<SectionModel> findByAllAdv(Integer sectionId) {
		List<SectionModel> sectionList = new ArrayList<SectionModel>();
		try {
			List<CRFSectionsEntity> entities = crfSectionDAO.findByStudySectionId(sectionId);
			if (entities != null)
				for (CRFSectionsEntity e : entities) {
					SectionModel model = new SectionModel();
					model.setSectionId(e.getSectionId());
					model.setDescription(e.getPatientId());
					model.setTitle(e.getPatientId());
					model.setStudySectionId(e.getStudySectionId());
					model.setCreatedDate(formatter.format(e.getCreatedDate()));

					List<CRFQuestionsEntity> advEntities = crfQuestionDAO.findByCategoryId(e.getSectionId());
					if (advEntities != null) {
						for (int i = 0; i < advEntities.size(); i++) {
							if (advEntities.get(i).getAnswer().equals("Yes")
									&& advEntities.get(i).getQuestionId() == 277) {
								sectionList.add(model);
							}
						}
					}
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public List<CRFQuestionModel> findByAllByCategoryId(Integer categoryId, String patientId) {
		List<CRFQuestionModel> sectionList = new ArrayList<CRFQuestionModel>();
		try {
			List<CRFQuestionsEntity> entities = crfQuestionDAO.findByCategoryId(categoryId);
			if (entities != null) {
				for (CRFQuestionsEntity e : entities) {
					CRFQuestionModel model = new CRFQuestionModel();
					model.setPatientId(e.getPatientId());
					QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
					model.setRemarks(quesEnt.getQuestionTitle());
					model.setAnswer(e.getAnswer());
					model.setCreatedDate(formatter.format(e.getCreatedDate()));
					sectionList.add(model);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public List<SectionModel> findCategoryFromByPatientSectionDate(String patientId, Integer sectionId, String fromDate,
			String toDate) {
		List<SectionModel> sectionList = new ArrayList<SectionModel>();
		try {
			List<CRFSectionsEntity> entities = crfSectionDAO.findBySectionAndPatientDate(sectionId, patientId,
					dyformatter.parse(fromDate), dyformatter.parse(toDate));
			if (entities != null)
				for (CRFSectionsEntity e : entities) {
					SectionModel model = new SectionModel();
					model.setSectionId(e.getSectionId());
					model.setTitle(e.getTitle());
					model.setCreatedDate(formatter.format(e.getCreatedDate()));
					sectionList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public String submitQuestions(List<CRFQuestionModel> crfQuestionList, String patientId) throws IOException {
		String status = "Open";
		Integer sectionIdS = crfQuestionList.get(0).getSectionId();
		try {

			SectionEntity secEnt = sectionDAO.findBySectionId(crfQuestionList.get(0).getSectionId());
//			if (sectionIdS == 1) {
////				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
////					status = "Is the visit performed must be Yes!";
////				}
////				if (status.length() == 4) {
////					status = "Success";
////					submitAnswers(crfQuestionList, patientId, secEnt.getTitle());
////				}
//			}
//			if (sectionIdS == 3) {
//				String staStr = "";
//				for (int i = 15; i < 37; i++) {
//					if (!crfQuestionList.get(i).getAnswer().equals("No")
//							&& !crfQuestionList.get(i).getAnswer().contains("N/A")) {
//						staStr = staStr + "No";
//						System.out.print("Status" + crfQuestionList.get(i).getAnswer()
//								+ crfQuestionList.get(i).getQuestionId() + "\n");
//					}
//				}
//				for (int i = 0; i < 15; i++) {
//					if (!crfQuestionList.get(i).getAnswer().equals("Yes")
//							&& !crfQuestionList.get(i).getAnswer().contains("N/A")) {
//						staStr = staStr + "No";
//						System.out.print("Status" + crfQuestionList.get(i).getAnswer()
//								+ crfQuestionList.get(i).getQuestionId() + "\n");
//					}
//				}
//				if (staStr.contains("No")) {
//					status = "Some of the Inclusion Criteria selected as No or Exclusion Criteria selected as Yes, Please update";
//				}
//				if (status.length() == 4) {
//					status = "Success";
//					submitAnswers(crfQuestionList, patientId, secEnt.getTitle());
//				}
//			} 
			if (sectionIdS == 4) {
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					status = "Was the subject enrolled for the study after providing informed consent? must be Yes!";
				}
				if (status.length() == 4) {
					status = "Success";
					submitAnswers(crfQuestionList, patientId, secEnt.getTitle());
				}
			}
//			else if (sectionIdS == 4) {
//				List<CRFSectionsEntity> crfSectD = crfSectionDAO.findByVisitSectionAndPatient(1, 3, patientId);
//				if (crfSectD.size() == 0) {
//					status = "Please fill Inclusion & Exclusion critera form";
//				} else {
//					List<CRFQuestionsEntity> crfQuestList = crfQuestionDAO
//							.findByCategoryId(crfSectD.get(0).getSectionId());
//					if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
//						if (!crfQuestList.get(19).getAnswer().equals("No")
//								|| !crfQuestList.get(20).getAnswer().equals("No")
//								|| !crfQuestList.get(21).getAnswer().equals("No")
//								|| !crfQuestList.get(22).getAnswer().equals("No")
//								|| !crfQuestList.get(23).getAnswer().equals("No")
//								|| !crfQuestList.get(24).getAnswer().equals("No")
//								|| !crfQuestList.get(25).getAnswer().equals("No")
//								|| !crfQuestList.get(26).getAnswer().equals("No")
//								|| !crfQuestList.get(27).getAnswer().equals("No")
//								|| !crfQuestList.get(28).getAnswer().equals("No")
//								|| !crfQuestList.get(29).getAnswer().equals("No")
//								|| !crfQuestList.get(30).getAnswer().equals("No")
//								|| !crfQuestList.get(31).getAnswer().equals("No")
//								|| !crfQuestList.get(32).getAnswer().equals("No")
//								|| !crfQuestList.get(33).getAnswer().equals("No")
//								|| !crfQuestList.get(34).getAnswer().equals("No")
//								|| !crfQuestList.get(35).getAnswer().equals("No")
//								|| !crfQuestList.get(36).getAnswer().equals("No")
//								|| !crfQuestList.get(37).getAnswer().equals("No")
//								|| !crfQuestList.get(38).getAnswer().equals("No")
//								|| !crfQuestList.get(39).getAnswer().equals("No")
//								|| !crfQuestList.get(40).getAnswer().equals("No")) {
//							status = "Some of the Exclusion Criteria selected Yes, Please update the Inclusion & Exclusion criteria form";
//						}
//						if (!crfQuestList.get(0).getAnswer().equals("Yes")
//								|| !crfQuestList.get(1).getAnswer().equals("Yes")
//								|| !crfQuestList.get(2).getAnswer().equals("Yes")
//								|| !crfQuestList.get(3).getAnswer().equals("Yes")
//								|| !crfQuestList.get(4).getAnswer().equals("Yes")
//								|| !crfQuestList.get(5).getAnswer().equals("Yes")
//								|| !crfQuestList.get(6).getAnswer().equals("Yes")
//								|| !crfQuestList.get(7).getAnswer().equals("Yes")
//								|| !crfQuestList.get(8).getAnswer().equals("Yes")
//								|| !crfQuestList.get(9).getAnswer().equals("Yes")
//								|| !crfQuestList.get(10).getAnswer().equals("Yes")
//								|| !crfQuestList.get(11).getAnswer().equals("Yes")
//								|| !crfQuestList.get(12).getAnswer().equals("Yes")
//								|| !crfQuestList.get(13).getAnswer().equals("Yes")
//								|| !crfQuestList.get(14).getAnswer().equals("Yes")
//								|| !crfQuestList.get(15).getAnswer().equals("Yes")
//								|| !crfQuestList.get(16).getAnswer().equals("Yes")
//								|| !crfQuestList.get(17).getAnswer().equals("Yes")
//								|| !crfQuestList.get(18).getAnswer().equals("Yes")) {
//							status = "Some of the Inclusion Criteria selected No, Please update the Inclusion & Exclusion criteria form";
//						}
//					}
//				}
//				if (status.length() == 4) {
//					status = "Success";
//					submitAnswers(crfQuestionList, patientId, secEnt.getTitle());
//				}
//			}
//			else if (sectionIdS == 6) {
//				if (Integer.parseInt(crfQuestionList.get(1).getAnswer()) < 18
//						|| Integer.parseInt(crfQuestionList.get(1).getAnswer()) > 75) {
//					status = "Age must be in between 18 - 75 years";
//				}
//				if (status.length() == 4) {
//					status = "Success";
//					submitAnswers(crfQuestionList, patientId, secEnt.getTitle());
//				}
//			} 
//			else if (sectionIdS == 35) {
//				if (crfQuestionList.get(0).getAnswer().toLowerCase().contains("unknown")
//						&& crfQuestionList.get(0).getAnswer().length() > 7) {
//					status = "You can't select Unknown and other values same time";
//				}
//				if (status.length() == 4) {
//					status = "Success";
//					submitAnswers(crfQuestionList, patientId, secEnt.getTitle());
//				}
//			}
//			else if (sectionIdS == 35 || sectionIdS == 36 || sectionIdS == 37) {
//				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
//					if (crfQuestionList.get(3).getAnswer().equals("No")) {
//						Date date1 = dyformatter.parse(crfQuestionList.get(2).getAnswer());
//						Date date2 = dyformatter.parse(crfQuestionList.get(4).getAnswer());
//						long diff = date2.getTime() - date1.getTime();
//						float days = (diff / (1000 * 60 * 60 * 24));
//						System.out.print("Days" + days);
//						if (days < 0) {
//							status = "The End Date should be on or after Start Date";
//						}
//					}
//				}
//				if (status.length() == 4) {
//					status = "Success";
//					submitAnswers(crfQuestionList, patientId, secEnt.getTitle());
//				}
//			}
			else {
				status = "Success";
				submitAnswers(crfQuestionList, patientId, secEnt.getTitle());
			}
			if (crfQuestionList.get(0).getVisitId() != 0) {
				PatientVisitEntity visitEntity = patientVisitDAO.findByPatientAndVisitId(patientId,
						crfQuestionList.get(0).getVisitId());
				if (visitEntity.getPatientId() != null) {
					String statusStr = "";
					List<Object[]> entities = sectionDAO.findByVisitIdS(crfQuestionList.get(0).getVisitId());
					for (int i = 0; i < entities.size(); i++) {
						List<CRFSectionsEntity> secEntities = crfSectionDAO.findByVisitSectionAndPatient(
								crfQuestionList.get(0).getVisitId(), Integer.parseInt(entities.get(i)[0].toString()),
								patientId);
						if (secEntities.size() == 0) {
							statusStr = statusStr + "," + "OPEN-" + Integer.parseInt(entities.get(i)[0].toString());
						}
					}
					if (!statusStr.contains("OPEN")) {
						visitEntity.setStatus("SUBMITTED");
						patientVisitDAO.merge(visitEntity);
					}
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	public String updateForm(List<CRFQuestionModel> crfQuestionList) throws IOException {
		String status = "Open";
		Integer sectionIdS = crfQuestionList.get(0).getSectionId();
		try {
			CRFSectionsEntity secEnt = crfSectionDAO.findByCategoryPatient(crfQuestionList.get(0).getCategoryId(),
					crfQuestionList.get(0).getPatientId());
			if (secEnt != null) {
				String patientId = crfQuestionList.get(0).getPatientId();
//				if (sectionIdS == 1) {
////					if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
////						status = "Is the Visit performed must be Yes!";
////					}
////					if (status.length() == 4) {
////						status = "Success";
////						updateAnswers(crfQuestionList, patientId);
////					}
//					updateAnswers(crfQuestionList, patientId);
//				} 
//				if (sectionIdS == 3) {
//					String staStr = "";
//					for (int i = 15; i < 37; i++) {
//						if (!crfQuestionList.get(i).getAnswer().equals("No")
//								&& !crfQuestionList.get(i).getAnswer().contains("N/A")) {
//							staStr = staStr + "No";
//						}
//						System.out.print("TestE" + crfQuestionList.get(i).getAnswer());
//					}
//					for (int i = 0; i < 15; i++) {
//						if (!crfQuestionList.get(i).getAnswer().equals("Yes")
//								&& !crfQuestionList.get(i).getAnswer().contains("N/A")) {
//							staStr = staStr + "No";
//						}
//						System.out.print("TestI" + crfQuestionList.get(i).getAnswer());
//					}
//
//					if (staStr.contains("No")) {
//						status = "Some of the Inclusion Criteria selected as No or Exclusion Criteria selected as Yes, Please update";
//					}
//					if (status.length() == 4) {
//						status = "Success";
//						updateAnswers(crfQuestionList, patientId);
//					}
//				} 
				if (sectionIdS == 4) {
					if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
						status = "Was the subject enrolled for the study after providing informed consent? must be Yes!";
					}
					if (status.length() == 4) {
						status = "Success";
						updateAnswers(crfQuestionList, patientId);
					}
				}
//				else if (sectionIdS == 6) {
//					if (Integer.parseInt(crfQuestionList.get(1).getAnswer()) < 18
//							|| Integer.parseInt(crfQuestionList.get(1).getAnswer()) > 75) {
//						status = "Age must be in between 18 - 75 years";
//					}
//					if (status.length() == 4) {
//						status = "Success";
//						updateAnswers(crfQuestionList, patientId);
//					}
//				}
//				else if (sectionIdS == 35) {
//					if (crfQuestionList.get(0).getAnswer().toLowerCase().contains("unknown")
//							&& crfQuestionList.get(0).getAnswer().length() > 7) {
//						status = "You can't select Unknown and other values same time";
//					}
//					if (status.length() == 4) {
//						status = "Success";
//						updateAnswers(crfQuestionList, patientId);
//					}
//				}
//				else if (sectionIdS == 35 || sectionIdS == 36 || sectionIdS == 37) {
//					if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
//						if (crfQuestionList.get(3).getAnswer().equals("No")) {
//							Date date1 = dyformatter.parse(crfQuestionList.get(2).getAnswer());
//							Date date2 = dyformatter.parse(crfQuestionList.get(4).getAnswer());
//							long diff = date2.getTime() - date1.getTime();
//							float days = (diff / (1000 * 60 * 60 * 24));
//							System.out.print("Days" + days);
//							if (days < 0) {
//								status = "The End Date should be on or after Start Date";
//							}
//						}
//					}
//					if (status.length() == 4) {
//						status = "Success";
//						updateAnswers(crfQuestionList, crfQuestionList.get(0).getPatientId());
//					}
//				}
				else {
					status = "Success";
					updateAnswers(crfQuestionList, crfQuestionList.get(0).getPatientId());
				}
			}
		} catch (

		Exception e) {
			System.out.println(e);
		}
		return status;
	}

	// Submit Form
	public void submitAnswers(List<CRFQuestionModel> crfQuestionList, String patientId, String secTitle)
			throws ParseException, IOException {
		CRFSectionsEntity sectionEntity = new CRFSectionsEntity();
		Integer sectionIdS = crfQuestionList.get(0).getSectionId();
		if (crfQuestionList.get(0).getCreatedDate() != null) {
			String selDate = crfQuestionList.get(0).getCreatedDate().substring(0, 10);
			selDate = selDate + " " + timeformatter.format(Calendar.getInstance().getTime());
			sectionEntity.setCreatedDate(formatter.parse(selDate));
		} else {
			sectionEntity.setCreatedDate(Calendar.getInstance().getTime());
		}
		sectionEntity.setUserId(crfQuestionList.get(0).getUserId());
		sectionEntity.setStudySectionId(crfQuestionList.get(0).getSectionId());
		sectionEntity.setPatientId(patientId);
		sectionEntity.setVisitId(crfQuestionList.get(0).getVisitId());
		sectionEntity.setTitle(secTitle);
		sectionEntity.setDataLock("No");
		sectionEntity.setSdvCheck("Open");
		sectionEntity.setReviewStatus("Open");
		sectionEntity.setReviewStatusDM("Open");
		crfSectionDAO.persist(sectionEntity);
		Integer catId = sectionEntity.getSectionId();

		LogReportModel logModel = new LogReportModel();
		logModel.setActivity("CRF SUBMITTED");
		logModel.setCreatedDate(Calendar.getInstance().getTime());
		logModel.setUserId(crfQuestionList.get(0).getUserId());
		logModel.setCategoryId(catId.toString());
		logModel.setDescription("CRF Page Submitted:" + crfQuestionList.get(0).getSectionId());
		logModel.setTrailParticipant(patientId);
		masterDataService.createLogReport(logModel);

		if (crfQuestionList.get(0).getSectionId() == 7) {
			if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
				submitMedcation(crfQuestionList, patientId, catId);
			}
		}
		if (crfQuestionList.get(0).getSectionId() == 8) {
			if (crfQuestionList.get(8).getAnswer().equals("Yes") || crfQuestionList.get(9).getAnswer().equals("Yes")
					|| crfQuestionList.get(7).getAnswer().equals("Yes")) {
				submitMedcation(crfQuestionList, patientId, catId);
			}
		}
		if (crfQuestionList.get(0).getSectionId() == 10) {
			if ("Confirmed".equals(crfQuestionList.get(23).getAnswer())) {
				submitMedcation(crfQuestionList, patientId, catId);
			}
		}
//		if (crfQuestionList.get(0).getSectionId() == 18) {
//			if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
//				submitMedcation(crfQuestionList, patientId, catId);
//			}
//		}
		for (int i = 0; i < crfQuestionList.size(); i++) {
			CRFQuestionModel questionModel = crfQuestionList.get(i);
			CRFQuestionsEntity questionEntity = new CRFQuestionsEntity();
			questionEntity.setQuestionId(questionModel.getQuestionId());
			questionEntity.setCategoryId(sectionEntity.getSectionId());
			questionEntity.setAnswer(questionModel.getAnswer());
			questionEntity.setCreatedDate(Calendar.getInstance().getTime());
			questionEntity.setRemarks(questionModel.getRemarks());
			questionEntity.setSectionId(questionModel.getSectionId());
			questionEntity.setUserId(questionModel.getUserId());
			questionEntity.setPatientId(patientId);
			questionEntity.setSdvCheck("Open");
			questionEntity.setReviewStatus("Open");
			questionEntity.setReviewStatusDM("Open");
			crfQuestionDAO.persist(questionEntity);
		}
//		for (int i = 0; i < crfQuestionList.size(); i++) {
//			CRFQuestionModel questionModel = crfQuestionList.get(i);
//			QuestionsEntity questEnt = questionDAO.findByQuestionId(questionModel.getQuestionId());
//			if (questEnt.getQuestionType().equals("DATE")) {
//				dateQueryValidation(sectionIdS, catId, questEnt.getQuestionId(), questionModel.getAnswer(), patientId);
//			}
//		}
		commonQueryModel(crfQuestionList, sectionIdS, catId);
//		if (sectionIdS == 19) {
//			if (crfQuestionList.get(2).getAnswer().length() > 0) {
//				queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(2).getQuestionId(),
//						crfQuestionList.get(2).getAnswer());
//			}
//			if (crfQuestionList.get(3).getAnswer().length() > 0) {
//				queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(3).getQuestionId(),
//						crfQuestionList.get(3).getAnswer());
//			}
//		}

	}

	public void submitMedcation(List<CRFQuestionModel> crfQuestionModel, String patientId, Integer categoryId) {
		if (crfQuestionModel.get(0).getSectionId() == 7) {
			for (CRFQuestionModel crfQuestionModel2 : crfQuestionModel) {
				if (crfQuestionModel2.getQuestionId() == 61) {
					for (int i = 0; i < crfQuestionModel2.getMedication().size(); i++) {
						CRFQuestionMedicationModel medModel = crfQuestionModel2.getMedication().get(i);
						CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
						newEntity.setCategory("MED7");
						newEntity.setMedical(medModel.getMedical());
						newEntity.setDisease(medModel.getDisease()); // Date Time
						newEntity.setHisStatus(medModel.getHisStatus()); // Followup Details
						newEntity.setPatientId(crfQuestionModel.get(0).getPatientId());
						newEntity.setCreatedDate(Calendar.getInstance().getTime());
						newEntity.setUserId(crfQuestionModel.get(0).getUserId());
						newEntity.setCategoryId(categoryId);
						if (medModel.getStartDate() != null) {
							if (medModel.getStartDate().length() > 0) {
								newEntity.setStartDate(medModel.getStartDate());
							}
						}
						if (medModel.getStopDate() != null) {
							if (medModel.getStopDate().length() > 0) {
								newEntity.setStopDate(medModel.getStopDate());
							}
						}
						medicationDAO.persist(newEntity);
					}
				}
			}
		}
		if (crfQuestionModel.get(0).getSectionId() == 8) {
			if (crfQuestionModel.get(7).getQuestionId() == 310) {
				for (int i = 0; i < crfQuestionModel.get(7).getMedication().size(); i++) {
					CRFQuestionMedicationModel medModel = crfQuestionModel.get(7).getMedication().get(i);
					CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
					newEntity.setCategory("TAB1");
					newEntity.setLocationDFU(medModel.getLocation());
					newEntity.setWagner(medModel.getWagner());
					newEntity.setLevel(medModel.getLevel());
					newEntity.setFoot(medModel.getFoot());
					newEntity.setPatientId(crfQuestionModel.get(0).getPatientId());
					newEntity.setCreatedDate(Calendar.getInstance().getTime());
					newEntity.setUserId(crfQuestionModel.get(0).getUserId());
					newEntity.setCategoryId(categoryId);
					medicationDAO.persist(newEntity);
				}
			}
			if (crfQuestionModel.get(8).getQuestionId() == 72) {
				for (int i = 0; i < crfQuestionModel.get(8).getMedication().size(); i++) {
					CRFQuestionMedicationModel medModel = crfQuestionModel.get(8).getMedication().get(i);
					CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
					newEntity.setCategory("TAB2");
					newEntity.setFoot(medModel.getFoot());
					if (medModel.getStartDate() != null) {
						if (medModel.getStartDate().length() > 0) {
							newEntity.setStartDate(medModel.getStartDate());
						}
					}
					if (medModel.getStopDate() != null) {
						if (medModel.getStopDate().length() > 0) {
							newEntity.setStopDate(medModel.getStopDate());
						}
					}
					newEntity.setPatientId(crfQuestionModel.get(0).getPatientId());
					newEntity.setCreatedDate(Calendar.getInstance().getTime());
					newEntity.setUserId(crfQuestionModel.get(0).getUserId());
					newEntity.setCategoryId(categoryId);
					medicationDAO.persist(newEntity);
				}
			}

			if (crfQuestionModel.get(9).getQuestionId() == 74) {
				for (int i = 0; i < crfQuestionModel.get(9).getMedication().size(); i++) {
					CRFQuestionMedicationModel medModel = crfQuestionModel.get(9).getMedication().get(i);
					CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
					newEntity.setCategory("TAB4");
					newEntity.setLevel(medModel.getLevel());
					newEntity.setFoot(medModel.getFoot());
					newEntity.setPatientId(crfQuestionModel.get(0).getPatientId());
					newEntity.setCreatedDate(Calendar.getInstance().getTime());
					newEntity.setUserId(crfQuestionModel.get(0).getUserId());
					newEntity.setCategoryId(categoryId);
					medicationDAO.persist(newEntity);
				}
			}

		}
		if (crfQuestionModel.get(0).getSectionId() == 10) {
			for (CRFQuestionModel crfQuestionModel2 : crfQuestionModel) {
				if (crfQuestionModel2.getQuestionId() == 413) {
					for (int i = 0; i < crfQuestionModel2.getMedication().size(); i++) {
						CRFQuestionMedicationModel medModel = crfQuestionModel2.getMedication().get(i);
						CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
						newEntity.setCategory("TAB9");
						newEntity.setTestName(medModel.getTest());
						newEntity.setResult(medModel.getResult()); // Date Time
						newEntity.setUnit(medModel.getUnit()); // Followup Details
						newEntity.setPatientId(crfQuestionModel.get(0).getPatientId());
						newEntity.setCreatedDate(Calendar.getInstance().getTime());
						newEntity.setUserId(crfQuestionModel.get(0).getUserId());
						newEntity.setCategoryId(categoryId);
						medicationDAO.persist(newEntity);
					}
				}
			}
		}
//		if (crfQuestionModel.get(0).getSectionId() == 18) {
//			CRFQuestionModel crfQuestionModel2 = crfQuestionModel.get(0);
//			if (crfQuestionModel2.getQuestionId() == 125) {
//				for (int i = 0; i < crfQuestionModel2.getMedication().size(); i++) {
//					CRFQuestionMedicationModel medModel = crfQuestionModel2.getMedication().get(i);
//					CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
//					newEntity.setCategory("TAB5");
//					newEntity.setTestName(medModel.getTest());
//					newEntity.setResult(medModel.getResult());
//					newEntity.setUnit(medModel.getUnit());
//					newEntity.setNormal(medModel.getRange());
//					newEntity.setClinical(medModel.getClinical());
//					newEntity.setPatientId(patientId);
//					newEntity.setCreatedDate(Calendar.getInstance().getTime());
//					newEntity.setUserId(crfQuestionModel.get(0).getUserId());
//					newEntity.setCategoryId(categoryId);
//					medicationDAO.persist(newEntity);
//				}
//				for (int i = 0; i < crfQuestionModel2.getMedication2().size(); i++) {
//					CRFQuestionMedicationModel medModel = crfQuestionModel2.getMedication2().get(i);
//					CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
//					newEntity.setCategory("TAB6");
//					newEntity.setTestName(medModel.getTest());
//					newEntity.setResult(medModel.getResult());
//					newEntity.setUnit(medModel.getUnit());
//					newEntity.setNormal(medModel.getRange());
//					newEntity.setClinical(medModel.getClinical());
//					newEntity.setPatientId(patientId);
//					newEntity.setCreatedDate(Calendar.getInstance().getTime());
//					newEntity.setUserId(crfQuestionModel.get(0).getUserId());
//					newEntity.setCategoryId(categoryId);
//					medicationDAO.persist(newEntity);
//				}
//				for (int i = 0; i < crfQuestionModel2.getMedication3().size(); i++) {
//					CRFQuestionMedicationModel medModel = crfQuestionModel2.getMedication3().get(i);
//					CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
//					newEntity.setCategory("TAB7");
//					newEntity.setTestName(medModel.getTest());
//					newEntity.setResult(medModel.getResult());
//					newEntity.setUnit(medModel.getUnit());
//					newEntity.setNormal(medModel.getRange());
//					newEntity.setClinical(medModel.getClinical());
//					newEntity.setPatientId(patientId);
//					newEntity.setCreatedDate(Calendar.getInstance().getTime());
//					newEntity.setUserId(crfQuestionModel.get(0).getUserId());
//					newEntity.setCategoryId(categoryId);
//					medicationDAO.persist(newEntity);
//				}
//			}
//		}
	}

	public void updatedMedValues(CRFQuestionModel questionModel, String patientId,
			List<CRFQuestionsMedicationEntity> medIntArr) throws ParseException {
		if (questionModel.getSectionId() == 7) {
			if (questionModel.getQuestionId() == 61) {
				if (questionModel.getAnswer().equals("Yes")) {
					String notMatchedIds = "";
					for (int j = 0; j < questionModel.getMedication().size(); j++) {
						CRFQuestionMedicationModel medModel = questionModel.getMedication().get(j);
						if (medModel.getId() == 0) {
							CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
							newEntity.setCategory("MED7");
							newEntity.setMedical(medModel.getMedical());
							newEntity.setDisease(medModel.getDisease()); // Date Time
							newEntity.setHisStatus(medModel.getHisStatus()); // Followup Details
							newEntity.setPatientId(questionModel.getPatientId());
							if (medModel.getStartDate().length() > 0) {
								newEntity.setStartDate(medModel.getStartDate());
							}
							if (medModel.getStopDate() != null) {
								if (medModel.getStopDate().length() > 0) {
									newEntity.setStopDate(medModel.getStopDate());
								}
							}
							newEntity.setUserId(questionModel.getUserId());
							newEntity.setCreatedDate(Calendar.getInstance().getTime());
							newEntity.setCategoryId(questionModel.getCategoryId());
							medicationDAO.persist(newEntity);

						} else {
							CRFQuestionsMedicationEntity newEntity = medicationDAO.findById(medModel.getId());
							newEntity.setCategory("MED7");
							newEntity.setMedical(medModel.getMedical());
							newEntity.setDisease(medModel.getDisease()); // Date Time
							newEntity.setHisStatus(medModel.getHisStatus()); // Followup Details
							newEntity.setPatientId(patientId);
							newEntity.setUserId(questionModel.getUserId());
							if (medModel.getStartDate() != null) {
								if (medModel.getStartDate().length() > 0) {
									newEntity.setStartDate(medModel.getStartDate());
								}
							}
							if (medModel.getStopDate() != null) {
								if (medModel.getStopDate().length() > 0) {
									newEntity.setStopDate(medModel.getStopDate());
								}
							}
							medicationDAO.merge(newEntity);
							if (medIntArr.size() > 0) {
								for (int i = 0; i < medIntArr.size(); i++) {
									if (medIntArr.get(i).getId().equals(medModel.getId())) {
										if (notMatchedIds.length() == 0) {
											notMatchedIds = String.valueOf(medIntArr.get(i).getId());
										} else {
											notMatchedIds = notMatchedIds + "," + medIntArr.get(i).getId();
										}
									}
								}
							}
						}
					}
					System.out.print("Data:" + notMatchedIds);
					String delVat = "";
					if (notMatchedIds.length() > 0) {
						for (int i = 0; i < medIntArr.size(); i++) {
							if (!notMatchedIds.contains(medIntArr.get(i).getId().toString())) {
								if (delVat.length() == 0) {
									delVat = String.valueOf(medIntArr.get(i).getId());
								} else {
									delVat = delVat + "," + medIntArr.get(i).getId();
								}
							}
						}
					}
					if (delVat.length() > 0) {
						if (delVat.contains(",")) {
							String[] strArr = delVat.split(",");
							if (medIntArr.size() > 0) {
								for (int i = 0; i < strArr.length; i++) {
									medicationDAO.deleteMedication(Integer.parseInt(strArr[i]));
								}
							}
						} else {
							if (medIntArr.size() > 0) {
								medicationDAO.deleteMedication(Integer.parseInt(delVat));
							}
						}
					}
				} else {
					for (int j = 0; j < medIntArr.size(); j++) {
						medicationDAO.deleteMedication(medIntArr.get(j).getId());
					}
				}
			}
		}
		if (questionModel.getSectionId() == 8) {
			if (questionModel.getQuestionId() == 310) {
				if (questionModel.getAnswer().equals("Yes")) {
					String notMatchedIds = "";
					for (int j = 0; j < questionModel.getMedication().size(); j++) {
						CRFQuestionMedicationModel medModel = questionModel.getMedication().get(j);
						if (medModel.getId() == 0) {
							CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
							newEntity.setCategory("TAB1");
							newEntity.setLocationDFU(medModel.getLocation());
							newEntity.setWagner(medModel.getWagner());
							newEntity.setLevel(medModel.getLevel());
							newEntity.setFoot(medModel.getFoot());
							newEntity.setPatientId(questionModel.getPatientId());
							newEntity.setUserId(questionModel.getUserId());
							newEntity.setCreatedDate(Calendar.getInstance().getTime());
							newEntity.setCategoryId(questionModel.getCategoryId());
							medicationDAO.persist(newEntity);

						} else {
							CRFQuestionsMedicationEntity newEntity = medicationDAO.findById(medModel.getId());
							newEntity.setCategory("TAB1");
							newEntity.setLocationDFU(medModel.getLocation());
							newEntity.setWagner(medModel.getWagner());
							newEntity.setLevel(medModel.getLevel());
							newEntity.setFoot(medModel.getFoot());
							newEntity.setPatientId(patientId);
							newEntity.setUserId(questionModel.getUserId());
							medicationDAO.merge(newEntity);
							if (medIntArr.size() > 0) {
								for (int i = 0; i < medIntArr.size(); i++) {
									if (medIntArr.get(i).getId().equals(medModel.getId())) {
										if (notMatchedIds.length() == 0) {
											notMatchedIds = String.valueOf(medIntArr.get(i).getId());
										} else {
											notMatchedIds = notMatchedIds + "," + medIntArr.get(i).getId();
										}
									}
								}
							}
						}
					}
					System.out.print("Data:" + notMatchedIds);
					String delVat = "";
					if (notMatchedIds.length() > 0) {
						for (int i = 0; i < medIntArr.size(); i++) {
							if (!notMatchedIds.contains(medIntArr.get(i).getId().toString())) {
								if (delVat.length() == 0) {
									delVat = String.valueOf(medIntArr.get(i).getId());
								} else {
									delVat = delVat + "," + medIntArr.get(i).getId();
								}
							}
						}
					}
					if (delVat.length() > 0) {
						if (delVat.contains(",")) {
							String[] strArr = delVat.split(",");
							if (medIntArr.size() > 0) {
								for (int i = 0; i < strArr.length; i++) {
									medicationDAO.deleteMedication(Integer.parseInt(strArr[i]));
								}
							}
						} else {
							if (medIntArr.size() > 0) {
								medicationDAO.deleteMedication(Integer.parseInt(delVat));
							}
						}
					}
				} else {
					for (int j = 0; j < medIntArr.size(); j++) {
						medicationDAO.deleteMedication(medIntArr.get(j).getId());
					}
				}
			}
			if (questionModel.getQuestionId() == 72) {
				if (questionModel.getAnswer().equals("Yes")) {
					String notMatchedIds = "";
					for (int j = 0; j < questionModel.getMedication().size(); j++) {
						CRFQuestionMedicationModel medModel = questionModel.getMedication().get(j);
						if (medModel.getId() == 0) {
							CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
							newEntity.setCategory("TAB2");
							newEntity.setFoot(medModel.getFoot());
							if (medModel.getStartDate() != null) {
								if (medModel.getStartDate().length() > 0) {
									newEntity.setStartDate(medModel.getStartDate());
								}
							}
							if (medModel.getStopDate() != null) {
								if (medModel.getStopDate().length() > 0) {
									newEntity.setStopDate(medModel.getStopDate());
								}
							}
							newEntity.setPatientId(questionModel.getPatientId());
							newEntity.setUserId(questionModel.getUserId());
							newEntity.setCreatedDate(Calendar.getInstance().getTime());
							newEntity.setCategoryId(questionModel.getCategoryId());
							medicationDAO.persist(newEntity);

						} else {
							CRFQuestionsMedicationEntity newEntity = medicationDAO.findById(medModel.getId());
							newEntity.setCategory("TAB2");
							newEntity.setFoot(medModel.getFoot());
							if (medModel.getStartDate() != null) {
								if (medModel.getStartDate().length() > 0) {
									newEntity.setStartDate(medModel.getStartDate());
								}
							}
							if (medModel.getStopDate() != null) {
								if (medModel.getStopDate().length() > 0) {
									newEntity.setStopDate(medModel.getStopDate());
								}
							}
							newEntity.setPatientId(patientId);
							newEntity.setUserId(questionModel.getUserId());
							medicationDAO.merge(newEntity);
							if (medIntArr.size() > 0) {
								for (int i = 0; i < medIntArr.size(); i++) {
									if (medIntArr.get(i).getId().equals(medModel.getId())) {
										if (notMatchedIds.length() == 0) {
											notMatchedIds = String.valueOf(medIntArr.get(i).getId());
										} else {
											notMatchedIds = notMatchedIds + "," + medIntArr.get(i).getId();
										}
									}
								}
							}
						}
					}
					System.out.print("Data:" + notMatchedIds);
					String delVat = "";
					if (notMatchedIds.length() > 0) {
						for (int i = 0; i < medIntArr.size(); i++) {
							if (!notMatchedIds.contains(medIntArr.get(i).getId().toString())) {
								if (delVat.length() == 0) {
									delVat = String.valueOf(medIntArr.get(i).getId());
								} else {
									delVat = delVat + "," + medIntArr.get(i).getId();
								}
							}
						}
					}
					if (delVat.length() > 0) {
						if (delVat.contains(",")) {
							String[] strArr = delVat.split(",");
							if (medIntArr.size() > 0) {
								for (int i = 0; i < strArr.length; i++) {
									medicationDAO.deleteMedication(Integer.parseInt(strArr[i]));
								}
							}
						} else {
							if (medIntArr.size() > 0) {
								medicationDAO.deleteMedication(Integer.parseInt(delVat));
							}
						}
					}
				} else {
					for (int j = 0; j < medIntArr.size(); j++) {
						medicationDAO.deleteMedication(medIntArr.get(j).getId());
					}
				}
			}

			if (questionModel.getQuestionId() == 74) {
				if (questionModel.getAnswer().equals("Yes")) {
					String notMatchedIds = "";
					for (int j = 0; j < questionModel.getMedication().size(); j++) {
						CRFQuestionMedicationModel medModel = questionModel.getMedication().get(j);
						if (medModel.getId() == 0) {
							CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
							newEntity.setCategory("TAB4");
							newEntity.setFoot(medModel.getFoot());
							newEntity.setLevel(medModel.getLevel());
							newEntity.setPatientId(questionModel.getPatientId());
							newEntity.setUserId(questionModel.getUserId());
							newEntity.setCreatedDate(Calendar.getInstance().getTime());
							newEntity.setCategoryId(questionModel.getCategoryId());
							medicationDAO.persist(newEntity);

						} else {
							CRFQuestionsMedicationEntity newEntity = medicationDAO.findById(medModel.getId());
							newEntity.setCategory("TAB4");
							newEntity.setFoot(medModel.getFoot());
							newEntity.setLevel(medModel.getLevel());
							newEntity.setPatientId(patientId);
							newEntity.setUserId(questionModel.getUserId());
							medicationDAO.merge(newEntity);
							if (medIntArr.size() > 0) {
								for (int i = 0; i < medIntArr.size(); i++) {
									if (medIntArr.get(i).getId().equals(medModel.getId())) {
										if (notMatchedIds.length() == 0) {
											notMatchedIds = String.valueOf(medIntArr.get(i).getId());
										} else {
											notMatchedIds = notMatchedIds + "," + medIntArr.get(i).getId();
										}
									}
								}
							}
						}
					}
					System.out.print("Data:" + notMatchedIds);
					String delVat = "";
					if (notMatchedIds.length() > 0) {
						for (int i = 0; i < medIntArr.size(); i++) {
							if (!notMatchedIds.contains(medIntArr.get(i).getId().toString())) {
								if (delVat.length() == 0) {
									delVat = String.valueOf(medIntArr.get(i).getId());
								} else {
									delVat = delVat + "," + medIntArr.get(i).getId();
								}
							}
						}
					}
					if (delVat.length() > 0) {
						if (delVat.contains(",")) {
							String[] strArr = delVat.split(",");
							if (medIntArr.size() > 0) {
								for (int i = 0; i < strArr.length; i++) {
									medicationDAO.deleteMedication(Integer.parseInt(strArr[i]));
								}
							}
						} else {
							if (medIntArr.size() > 0) {
								medicationDAO.deleteMedication(Integer.parseInt(delVat));
							}
						}
					}
				} else {
					for (int j = 0; j < medIntArr.size(); j++) {
						medicationDAO.deleteMedication(medIntArr.get(j).getId());
					}
				}
			}
		}
		if (questionModel.getSectionId() == 10) {
			if (questionModel.getQuestionId() == 413) {
				if (questionModel.getAnswer().equals("Confirmed")) {
					String notMatchedIds = "";
					for (int j = 0; j < questionModel.getMedication().size(); j++) {
						CRFQuestionMedicationModel medModel = questionModel.getMedication().get(j);
						if (medModel.getId() == 0) {
							CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
							newEntity.setCategory("TAB9");
							newEntity.setTestName(medModel.getTest());
							newEntity.setResult(medModel.getResult());
							newEntity.setUnit(medModel.getUnit());
							newEntity.setPatientId(questionModel.getPatientId());
							newEntity.setUserId(questionModel.getUserId());
							newEntity.setCreatedDate(Calendar.getInstance().getTime());
							newEntity.setCategoryId(questionModel.getCategoryId());
							medicationDAO.persist(newEntity);

						} else {
							CRFQuestionsMedicationEntity newEntity = medicationDAO.findById(medModel.getId());
							newEntity.setCategory("TAB9");
							newEntity.setTestName(medModel.getTest());
							newEntity.setResult(medModel.getResult());
							newEntity.setUnit(medModel.getUnit());
							newEntity.setPatientId(patientId);
							newEntity.setUserId(questionModel.getUserId());
							medicationDAO.merge(newEntity);
							if (medIntArr.size() > 0) {
								for (int i = 0; i < medIntArr.size(); i++) {
									if (medIntArr.get(i).getId().equals(medModel.getId())) {
										if (notMatchedIds.length() == 0) {
											notMatchedIds = String.valueOf(medIntArr.get(i).getId());
										} else {
											notMatchedIds = notMatchedIds + "," + medIntArr.get(i).getId();
										}
									}
								}
							}
						}
					}
					System.out.print("Data:" + notMatchedIds);
					String delVat = "";
					if (notMatchedIds.length() > 0) {
						for (int i = 0; i < medIntArr.size(); i++) {
							if (!notMatchedIds.contains(medIntArr.get(i).getId().toString())) {
								if (delVat.length() == 0) {
									delVat = String.valueOf(medIntArr.get(i).getId());
								} else {
									delVat = delVat + "," + medIntArr.get(i).getId();
								}
							}
						}
					}
					if (delVat.length() > 0) {
						if (delVat.contains(",")) {
							String[] strArr = delVat.split(",");
							if (medIntArr.size() > 0) {
								for (int i = 0; i < strArr.length; i++) {
									medicationDAO.deleteMedication(Integer.parseInt(strArr[i]));
								}
							}
						} else {
							if (medIntArr.size() > 0) {
								medicationDAO.deleteMedication(Integer.parseInt(delVat));
							}
						}
					}
				} else {
					for (int j = 0; j < medIntArr.size(); j++) {
						medicationDAO.deleteMedication(medIntArr.get(j).getId());
					}
				}
			}
		}
		if (questionModel.getSectionId() == 18) {
			if (questionModel.getQuestionId() == 125) {
				if (questionModel.getAnswer().equals("Yes")) {
					if (questionModel.getMedication() != null) {
						for (int j = 0; j < questionModel.getMedication().size(); j++) {
							CRFQuestionMedicationModel medModel = questionModel.getMedication().get(j);
							if (medModel.getId() == 0) {
								CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
								newEntity.setCategory("TAB5");
								newEntity.setTestName(medModel.getTest());
								newEntity.setResult(medModel.getResult());
								newEntity.setUnit(medModel.getUnit());
								newEntity.setNormal(medModel.getRange());
								newEntity.setClinical(medModel.getClinical());
								newEntity.setPatientId(patientId);
								newEntity.setUserId(questionModel.getUserId());
								newEntity.setCreatedDate(Calendar.getInstance().getTime());
								newEntity.setCategoryId(questionModel.getCategoryId());
								medicationDAO.persist(newEntity);

							} else {
								CRFQuestionsMedicationEntity newEntity = medicationDAO.findById(medModel.getId());
								newEntity.setCategory("TAB5");
								newEntity.setTestName(medModel.getTest());
								newEntity.setResult(medModel.getResult());
								newEntity.setUnit(medModel.getUnit());
								newEntity.setNormal(medModel.getRange());
								newEntity.setClinical(medModel.getClinical());
								newEntity.setPatientId(patientId);
								newEntity.setUserId(questionModel.getUserId());
								medicationDAO.merge(newEntity);
							}
						}
					}
					if (questionModel.getMedication2() != null) {
						for (int j = 0; j < questionModel.getMedication2().size(); j++) {
							CRFQuestionMedicationModel medModel = questionModel.getMedication2().get(j);
							if (medModel.getId() == 0) {
								CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
								newEntity.setCategory("TAB6");
								newEntity.setTestName(medModel.getTest());
								newEntity.setResult(medModel.getResult());
								newEntity.setUnit(medModel.getUnit());
								newEntity.setNormal(medModel.getRange());
								newEntity.setClinical(medModel.getClinical());
								newEntity.setPatientId(patientId);
								newEntity.setUserId(questionModel.getUserId());
								newEntity.setCreatedDate(Calendar.getInstance().getTime());
								newEntity.setCategoryId(questionModel.getCategoryId());
								medicationDAO.persist(newEntity);

							} else {
								CRFQuestionsMedicationEntity newEntity = medicationDAO.findById(medModel.getId());
								newEntity.setCategory("TAB6");
								newEntity.setTestName(medModel.getTest());
								newEntity.setResult(medModel.getResult());
								newEntity.setUnit(medModel.getUnit());
								newEntity.setNormal(medModel.getRange());
								newEntity.setClinical(medModel.getClinical());
								newEntity.setPatientId(patientId);
								newEntity.setUserId(questionModel.getUserId());
								medicationDAO.merge(newEntity);
							}
						}
					}
					if (questionModel.getMedication3() != null) {
						for (int j = 0; j < questionModel.getMedication3().size(); j++) {
							CRFQuestionMedicationModel medModel = questionModel.getMedication3().get(j);
							if (medModel.getId() == 0) {
								CRFQuestionsMedicationEntity newEntity = new CRFQuestionsMedicationEntity();
								newEntity.setCategory("TAB7");
								newEntity.setTestName(medModel.getTest());
								newEntity.setResult(medModel.getResult());
								newEntity.setUnit(medModel.getUnit());
								newEntity.setNormal(medModel.getRange());
								newEntity.setClinical(medModel.getClinical());
								newEntity.setPatientId(patientId);
								newEntity.setUserId(questionModel.getUserId());
								newEntity.setCreatedDate(Calendar.getInstance().getTime());
								newEntity.setCategoryId(questionModel.getCategoryId());
								medicationDAO.persist(newEntity);

							} else {
								CRFQuestionsMedicationEntity newEntity = medicationDAO.findById(medModel.getId());
								newEntity.setCategory("TAB7");
								newEntity.setTestName(medModel.getTest());
								newEntity.setResult(medModel.getResult());
								newEntity.setUnit(medModel.getUnit());
								newEntity.setNormal(medModel.getRange());
								newEntity.setClinical(medModel.getClinical());
								newEntity.setPatientId(patientId);
								newEntity.setUserId(questionModel.getUserId());
								medicationDAO.merge(newEntity);
							}
						}
					}
				} else {
					List<CRFQuestionsMedicationEntity> medIntArr1 = medicationDAO.findByCategoryAndPatient("TAB5",
							patientId, questionModel.getCategoryId());
					List<CRFQuestionsMedicationEntity> medIntArr2 = medicationDAO.findByCategoryAndPatient("TAB6",
							patientId, questionModel.getCategoryId());
					List<CRFQuestionsMedicationEntity> medIntArr3 = medicationDAO.findByCategoryAndPatient("TAB7",
							patientId, questionModel.getCategoryId());
					for (int j = 0; j < medIntArr1.size(); j++) {
						medicationDAO.deleteMedication(medIntArr1.get(j).getId());
					}
					for (int j = 0; j < medIntArr2.size(); j++) {
						medicationDAO.deleteMedication(medIntArr2.get(j).getId());
					}
					for (int j = 0; j < medIntArr3.size(); j++) {
						medicationDAO.deleteMedication(medIntArr3.get(j).getId());
					}
				}
			}
		}
	}

	// Update Form
	public void updateAnswers(List<CRFQuestionModel> crfQuestionList, String patientId) throws IOException {
		String dataStr = "";
		Integer sectionIdS = crfQuestionList.get(0).getSectionId();
		Integer catId = crfQuestionList.get(0).getCategoryId();
		for (int i = 0; i < crfQuestionList.size(); i++) {
			CRFQuestionModel questionModel = crfQuestionList.get(i);
			CRFQuestionsEntity questionEntity = crfQuestionDAO.findBySectionQuestionAndCategory(
					questionModel.getPatientId(), questionModel.getQuestionId(), questionModel.getCategoryId());
			String oldAnswer = "";
			oldAnswer = questionEntity.getAnswer();
			if (questionEntity.getAnswer() != null) {
				if (!oldAnswer.equals(questionModel.getAnswer())) {
					System.out.print(
							"Testing.." + oldAnswer + ":" + questionModel.getAnswer() + ":" + questionEntity.getId());
					dataStr = dataStr + "Yes";
					questionEntity.setRemarks(questionModel.getRemarks());
					questionEntity.setPatientId(patientId);
					questionEntity.setAnswer(questionModel.getAnswer());
					crfQuestionDAO.merge(questionEntity);
					updateLogReportForm(questionModel, oldAnswer);
				}
			} else {
				questionEntity.setRemarks(questionModel.getRemarks());
				questionEntity.setAnswer(questionModel.getAnswer());
				crfQuestionDAO.merge(questionEntity);
				updateLogReportForm(questionModel, oldAnswer);
			}
		}
		// Update Table Forms
		for (int i = 0; i < crfQuestionList.size(); i++) {
			CRFQuestionModel questionModel = crfQuestionList.get(i);
			CRFQuestionsEntity questionEntity = crfQuestionDAO.findBySectionQuestionAndCategory(
					questionModel.getPatientId(), questionModel.getQuestionId(), questionModel.getCategoryId());
			String oldAnswer = "";
			oldAnswer = questionEntity.getAnswer();
			if (questionEntity.getAnswer() != null) {
				if (!oldAnswer.equals(questionModel.getAnswer())) {
					dataStr = dataStr + "Yes";
					questionEntity.setRemarks(questionModel.getRemarks());
					questionEntity.setAnswer(questionModel.getAnswer());
					crfQuestionDAO.merge(questionEntity);
				}
			} else {
				questionEntity.setRemarks(questionModel.getRemarks());
				questionEntity.setAnswer(questionModel.getAnswer());
				crfQuestionDAO.merge(questionEntity);
			}
			updateTableChecks(questionModel, crfQuestionList, patientId);
		}
//		if (sectionIdS == 19) {
//			if (crfQuestionList.get(2).getAnswer().length() > 0) {
//				queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(2).getQuestionId(),
//						crfQuestionList.get(2).getAnswer());
//			}
//			if (crfQuestionList.get(3).getAnswer().length() > 0) {
//				queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(3).getQuestionId(),
//						crfQuestionList.get(3).getAnswer());
//			}
//		}
		if (dataStr.contains("Yes")) {
			CRFSectionsEntity secEnt = crfSectionDAO.findByCategoryId(crfQuestionList.get(0).getCategoryId());
			secEnt.setSdvCheck("Open");
			crfSectionDAO.merge(secEnt);
		}
//		for (int i = 0; i < crfQuestionList.size(); i++) {
//			CRFQuestionModel questionModel = crfQuestionList.get(i);
//			QuestionsEntity questEnt = questionDAO.findByQuestionId(questionModel.getQuestionId());
//			if (questEnt.getQuestionType().equals("DATE")) {
//				dateQueryValidation(sectionIdS, catId, questEnt.getQuestionId(), questionModel.getAnswer(), patientId);
//			}
//		}
		// Query Cross Checking
		commonQueryModel(crfQuestionList, sectionIdS, catId);
	}

	public void updateTableChecks(CRFQuestionModel questionModel, List<CRFQuestionModel> crfQuestionList,
			String patientId) {
		try {
			if (questionModel.getQuestionId() == 61) {
				List<CRFQuestionsMedicationEntity> medIntArr1 = medicationDAO.findByCategoryAndPatient("MED7",
						crfQuestionList.get(0).getPatientId(), crfQuestionList.get(0).getCategoryId());
				updatedMedValues(questionModel, patientId, medIntArr1);
			}
			if (questionModel.getQuestionId() == 310) {
				List<CRFQuestionsMedicationEntity> medIntArr1 = medicationDAO.findByCategoryAndPatient("TAB1",
						crfQuestionList.get(0).getPatientId(), crfQuestionList.get(0).getCategoryId());
				updatedMedValues(questionModel, patientId, medIntArr1);
			}
			if (questionModel.getQuestionId() == 72) {
				List<CRFQuestionsMedicationEntity> medIntArr1 = medicationDAO.findByCategoryAndPatient("TAB2",
						crfQuestionList.get(0).getPatientId(), crfQuestionList.get(0).getCategoryId());
				updatedMedValues(questionModel, patientId, medIntArr1);
			}

			if (questionModel.getQuestionId() == 74) {
				List<CRFQuestionsMedicationEntity> medIntArr1 = medicationDAO.findByCategoryAndPatient("TAB4",
						crfQuestionList.get(0).getPatientId(), crfQuestionList.get(0).getCategoryId());
				updatedMedValues(questionModel, patientId, medIntArr1);
			}
			if (questionModel.getQuestionId() == 125) {
				List<CRFQuestionsMedicationEntity> medIntArr1 = new ArrayList<>();
				updatedMedValues(questionModel, patientId, medIntArr1);
			}
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void commonQueryModel(List<CRFQuestionModel> crfQuestionList, Integer sectionIdS, Integer catId) {
		try {
			CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
			if (sectionIdS == 1) {
				QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(2).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), crfQuestionList.get(2).getAnswer());

					// Date Validation with Visit Date
					List<CRFQuestionsEntity> crfQuestEnts = crfQuestionDAO.findByQuestionAndPatient(5,
							crfQuestionList.get(0).getPatientId());
					if (crfQuestEnts.size() > 0) {
						if (crfQuestionList.get(1).getAnswer().length() > 0
								&& crfQuestEnts.get(0).getAnswer().length() > 0) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(1).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(1).getAnswer());

							queryValidation(sectionIdS, catId, crfQuestionList.get(1).getAnswer(),
									crfQuestEnts.get(0).getAnswer(), crfQuestionList.get(1).getQuestionId(),
									crfQuestionList.get(1).getAnswer());
						}
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEntN = questionDAO.findByQuestionId(crfQuestionList.get(2).getQuestionId());
					String answer = crfQuestionList.get(2).getAnswer();
					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(2).getQuestionId(), answer,
							questEntN.getQueryText());
					// Auto Close Other Fields
					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEntS.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 2) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {

					QuestionsEntity questEnt1 = questionDAO.findByQuestionId(crfQuestionList.get(1).getQuestionId());
					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(),
							crfQuestionList.get(1).getAnswer(), questEnt1.getQueryText());

					if (crfQuestionList.get(1).getAnswer().equals("Yes")) {
						QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(1).getQuestionId());
						String[] questArr = questEnt.getVisibleOptions().split(",");
						for (int i = 0; i < questArr.length; i++) {
							QuestionsEntity questEntN = questionDAO.findByQuestionId(
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
							String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
							queryValidationFollowing(sectionIdS, catId, "", "",
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
									questEntN.getQueryText());
						}
						// Date Validation with Visit Date
						List<CRFSectionsEntity> crfSects = crfSectionDAO.findByVisitSectionAndPatient(
								crfQuestionList.get(0).getVisitId(), 4, crfQuestionList.get(0).getPatientId());
						if (crfSects.size() > 0) {
							List<CRFQuestionsEntity> crfQuestEnts = crfQuestionDAO
									.findByCategoryId(crfSects.get(0).getSectionId());
							if (crfQuestionList.get(3).getAnswer().length() > 0
									&& crfQuestEnts.get(1).getAnswer().length() > 0) {
								queryValidation(sectionIdS, catId, crfQuestEnts.get(1).getAnswer(),
										crfQuestionList.get(3).getAnswer(), crfQuestionList.get(3).getQuestionId(),
										crfQuestionList.get(3).getAnswer());
							}
						}
					} else {
						// Auto Close Other Fields
						QuestionsEntity questEntS = questionDAO
								.findByQuestionId(crfQuestionList.get(1).getQuestionId());
						String[] questArr = questEntS.getVisibleOptions().split(",");
						for (int i = 0; i < questArr.length; i++) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS,
									catId, crfSec.getVisitId(), "");
						}
					}
				}
			}
//			if (sectionIdS == 3) {
//				if (crfQuestionList.get(37).getAnswer().equals("Yes")) {
//					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(38).getQuestionId());
//					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(38).getQuestionId(),
//							crfQuestionList.get(38).getAnswer(), questEntS.getQueryText());
//					// Auto Close Other Fields
//					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(39).getQuestionId(),
//							sectionIdS, catId, crfSec.getVisitId(), "");
//				} else {
//					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(39).getQuestionId());
//					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(39).getQuestionId(),
//							crfQuestionList.get(39).getAnswer(), questEntS.getQueryText());
//					// Auto Close Other Fields
//					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(38).getQuestionId(),
//							sectionIdS, catId, crfSec.getVisitId(), "");
//				}
//			}
			if (sectionIdS == 4) {
				QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().equals("Yes")) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(3).getQuestionId());
						String answer = crfQuestionList.get(3).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(3).getQuestionId(),
								answer, questEntN.getQueryText());
						if (crfQuestionList.get(1).getAnswer().length() > 0
								&& crfQuestionList.get(3).getAnswer().length() > 0) {
							queryValidation(sectionIdS, catId, crfQuestionList.get(1).getAnswer(),
									crfQuestionList.get(3).getAnswer(), crfQuestionList.get(3).getQuestionId(),
									crfQuestionList.get(3).getAnswer());
						}
					}
					if (!crfQuestionList.get(2).getAnswer().equals("Yes")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(3).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}

				}
			}
			if (sectionIdS == 24) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(1).getQuestionId());
					String answer = crfQuestionList.get(1).getAnswer();
					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(), answer,
							questEnt.getQueryText());

				} else {
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(1).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
//			if (sectionIdS == 5) {
//				if (crfQuestionList.get(0).getAnswer().equals("No")) {
//					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(1).getQuestionId());
//					String answer = crfQuestionList.get(1).getAnswer();
//					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(), answer,
//							questEnt.getQueryText());
//				} else {
//					// Auto Close Other Fields
//					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(1).getQuestionId(),
//							sectionIdS, catId, crfSec.getVisitId(), "");
//				}
//			}
			if (sectionIdS == 6) {
				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(0).getQuestionId(),
						crfQuestionList.get(0).getAnswer(),
						questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId()).getQueryText());

				if (crfQuestionList.get(0).getAnswer().length() > 0) {
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(1).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), crfQuestionList.get(1).getAnswer());

					queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(),
							crfQuestionList.get(1).getAnswer());
				}
				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(2).getQuestionId(),
						crfQuestionList.get(2).getAnswer(),
						questionDAO.findByQuestionId(crfQuestionList.get(2).getQuestionId()).getQueryText());

				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(3).getQuestionId(),
						crfQuestionList.get(3).getAnswer(),
						questionDAO.findByQuestionId(crfQuestionList.get(3).getQuestionId()).getQueryText());

				if (crfQuestionList.get(3).getAnswer().contains("Other")) {
					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(4).getQuestionId(),
							crfQuestionList.get(4).getAnswer(),
							questionDAO.findByQuestionId(crfQuestionList.get(4).getQuestionId()).getQueryText());
				}
				if (!crfQuestionList.get(3).getAnswer().contains("Other")) {
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(4).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(5).getQuestionId(),
						crfQuestionList.get(5).getAnswer(),
						questionDAO.findByQuestionId(crfQuestionList.get(5).getQuestionId()).getQueryText());

				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(6).getQuestionId(),
						crfQuestionList.get(6).getAnswer(),
						questionDAO.findByQuestionId(crfQuestionList.get(6).getQuestionId()).getQueryText());

				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(7).getQuestionId(),
						crfQuestionList.get(7).getAnswer(),
						questionDAO.findByQuestionId(crfQuestionList.get(7).getQuestionId()).getQueryText());

				if (crfQuestionList.get(7).getAnswer().contains("Yes")) {
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(7).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), crfQuestionList.get(7).getAnswer());

					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(8).getQuestionId(),
							crfQuestionList.get(8).getAnswer(),
							questionDAO.findByQuestionId(crfQuestionList.get(8).getQuestionId()).getQueryText());
					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(9).getQuestionId(),
							crfQuestionList.get(9).getAnswer(),
							questionDAO.findByQuestionId(crfQuestionList.get(9).getQuestionId()).getQueryText());
				}
				if (!crfQuestionList.get(7).getAnswer().contains("Yes")) {
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(8).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(9).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
			if (sectionIdS == 8) {
				if (crfQuestionList.get(0).getAnswer().length() > 0) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
				}
				if (crfQuestionList.get(0).getAnswer().length() == 0) {
					// Auto Close Other Fields
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
				if (crfQuestionList.get(5).getAnswer().length() > 0) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(6).getQuestionId());
					String answer = crfQuestionList.get(6).getAnswer();
					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(6).getQuestionId(), answer,
							questEnt.getQueryText());
				}
				if (crfQuestionList.get(5).getAnswer().length() == 0) {
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(6).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
			if (sectionIdS == 10) {
				QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					// Date Validation with Visit Date
					List<CRFSectionsEntity> crfSects = crfSectionDAO.findByVisitSectionAndPatient(
							crfQuestionList.get(0).getVisitId(), sectionIdS, crfQuestionList.get(0).getPatientId());
					if (crfSects.size() > 0) {
						List<CRFQuestionsEntity> crfQuestEnts = crfQuestionDAO
								.findByCategoryId(crfSects.get(0).getSectionId());
						if (crfQuestionList.get(1).getAnswer().length() > 0
								&& crfQuestEnts.get(1).getAnswer().length() > 0) {
							queryValidation(sectionIdS, catId, crfQuestEnts.get(1).getAnswer(),
									crfQuestionList.get(2).getAnswer(), crfQuestionList.get(1).getQuestionId(),
									crfQuestionList.get(2).getAnswer());
						}
					}
					processYesNoWithAbnormal(crfQuestionList, 2, 3, 4, sectionIdS, catId, crfSec);
					processYesNoWithAbnormal(crfQuestionList, 5, 6, 7, sectionIdS, catId, crfSec);
					processYesNoWithAbnormal(crfQuestionList, 8, 9, 10, sectionIdS, catId, crfSec);
					processYesNoWithAbnormal(crfQuestionList, 11, 12, 13, sectionIdS, catId, crfSec);
					processYesNoWithAbnormal(crfQuestionList, 14, 15, 16, sectionIdS, catId, crfSec);
					processYesNoWithAbnormal(crfQuestionList, 17, 18, 19, sectionIdS, catId, crfSec);
					processYesNoWithAbnormal(crfQuestionList, 20, 21, 22, sectionIdS, catId, crfSec);
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					// Auto Close Other Fields
					for (int i = 1; i < 23; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(i).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 11) {
				QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
						if (answer.length() > 0 && i > 3) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS,
									catId, crfSec.getVisitId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer());

							queryValidation(sectionIdS, catId, "", "",
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer());
						}
					}
				}
			}
			if (sectionIdS == 12) {
				QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
				}
			}

			if (sectionIdS == 13) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().length() > 0) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(2).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(2).getAnswer());

						queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(2).getQuestionId(),
								crfQuestionList.get(2).getAnswer());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEntS.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 14) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(1).getQuestionId());
					String answer = crfQuestionList.get(1).getAnswer();
					queryValidationFollowing(sectionIdS, catId, "", "", questEnt.getQuestionId(), answer,
							questEnt.getQueryText());
					if (crfQuestionList.get(1).getAnswer().length() > 0) {
						updateQuery(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(1).getQuestionId(),
								sectionIdS, catId, crfSec.getVisitId(), crfQuestionList.get(1).getAnswer());
					}
				}
			}
			if (sectionIdS == 16) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(1).getAnswer().length() > 0) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(1).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(1).getAnswer());

						queryValidation(sectionIdS, catId, crfQuestionList.get(1).getAnswer(),
								crfQuestionList.get(1).getAnswer(), crfQuestionList.get(1).getQuestionId(),
								crfQuestionList.get(1).getAnswer());
					}
					if (crfQuestionList.get(2).getAnswer().length() > 0) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(2).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(2).getAnswer());

						queryValidation(sectionIdS, catId, crfQuestionList.get(2).getAnswer(),
								crfQuestionList.get(2).getAnswer(), crfQuestionList.get(2).getQuestionId(),
								crfQuestionList.get(2).getAnswer());
					}
				}
			}
			if (sectionIdS == 15) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().length() > 0) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(2).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(2).getAnswer());

						queryValidation(sectionIdS, catId, crfQuestionList.get(2).getAnswer(),
								crfQuestionList.get(2).getAnswer(), crfQuestionList.get(2).getQuestionId(),
								crfQuestionList.get(2).getAnswer());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEntS.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 31) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(1).getAnswer().length() > 0) {
						List<CRFQuestionsEntity> crfQuestionsEntities = crfQuestionDAO.findByQuestionAndPatient(
								crfQuestionList.get(1).getQuestionId(), crfQuestionList.get(0).getPatientId());
						if (crfQuestionsEntities.size() > 1) {
							if (!crfQuestionList.get(1).getAnswer().equals(crfQuestionsEntities.get(0).getAnswer())) {
								updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
										crfQuestionList.get(1).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
										"");
								queryValidation(sectionIdS, catId, crfQuestionList.get(1).getAnswer(),
										crfQuestionsEntities.get(0).getAnswer(), crfQuestionList.get(1).getQuestionId(),
										crfQuestionList.get(1).getAnswer());
							}
						}
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEntS.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}

			if (sectionIdS == 18) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(3).getAnswer().contains("Other")) {
						Integer pos = 4;
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(pos).getQuestionId());
						queryValidationFollowing(sectionIdS, catId, "", "", questEntN.getQuestionId(),
								crfQuestionList.get(pos).getAnswer(), questEntN.getQueryText());
					}
					if (!crfQuestionList.get(3).getAnswer().contains("Other")) {
						Integer pos = 4;
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(pos).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEntS.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(4).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
			if (sectionIdS == 17 || sectionIdS == 43 || sectionIdS == 51 || sectionIdS == 41) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEntS.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 19) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().length() > 0) {

						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(2).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(2).getAnswer());

						queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(2).getQuestionId(),
								crfQuestionList.get(2).getAnswer());
					}
				}
			}
			if (sectionIdS == 20) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEntS.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 21) {
				QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
						Integer questionId = crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId();
						if (answer.length() > 0 && (questionId == 455 || questionId == 456 || questionId == 458
								|| questionId == 459 || questionId == 461 || questionId == 462)) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS,
									catId, crfSec.getVisitId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer());

							queryValidation(sectionIdS, catId, "", "",
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer());
						}
					}
				}

			}
			if (sectionIdS == 22) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}

					if (crfQuestionList.get(2).getAnswer().length() > 0) {
						Integer position = 2;
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(position).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(position).getAnswer());
						List<CRFSectionsEntity> crfSects = crfSectionDAO.findByVisitSectionAndPatient(
								crfSec.getVisitId(), 27, crfQuestionList.get(0).getPatientId());
						if (crfSects.size() > 0) {
							List<CRFQuestionsEntity> crfquests = crfQuestionDAO
									.findByCategoryId(crfSects.get(0).getSectionId());
							if (crfquests.get(5).getAnswer().length() > 0) {
								SimpleDateFormat format = new SimpleDateFormat("HH:mm");
								try {
									Date date1 = format.parse(crfQuestionList.get(2).getAnswer());
									Date date2 = format.parse(crfquests.get(5).getAnswer());
									long diffMs = date1.getTime() - date2.getTime();
									long diffMinutes = (diffMs / 1000) / 60;
									long hours = diffMinutes / 60;
									System.out.print("Minutes:" + diffMinutes);
									queryValidation(sectionIdS, catId, String.valueOf(diffMinutes),
											crfQuestionList.get(position).getAnswer(),
											crfQuestionList.get(position).getQuestionId(),
											crfQuestionList.get(position).getAnswer());
								} catch (ParseException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}

							}
						}
					}
					if (crfQuestionList.get(3).getAnswer().equals("Other")) {
						QuestionsEntity questEnt4 = questionDAO
								.findByQuestionId(crfQuestionList.get(4).getQuestionId());
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(4).getQuestionId(),
								crfQuestionList.get(4).getAnswer(), questEnt4.getQueryText());
					}
					if (!crfQuestionList.get(3).getAnswer().equals("Other")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(4).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
				if (crfQuestionList.get(5).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(5).getQuestionId());
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(7).getAnswer().length() > 0) {
						Integer position = 7;
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(position).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(position).getAnswer());
						List<CRFSectionsEntity> crfSects = crfSectionDAO.findByVisitSectionAndPatient(
								crfSec.getVisitId(), 27, crfQuestionList.get(0).getPatientId());
						if (crfSects.size() > 0) {
							List<CRFQuestionsEntity> crfquests = crfQuestionDAO
									.findByCategoryId(crfSects.get(0).getSectionId());
							if (crfquests.get(5).getAnswer().length() > 0) {
								SimpleDateFormat format = new SimpleDateFormat("HH:mm");
								try {
									Date date1 = format.parse(crfQuestionList.get(7).getAnswer());
									Date date2 = format.parse(crfquests.get(5).getAnswer());
									long diffMs = date1.getTime() - date2.getTime();
									long diffMinutes = (diffMs / 1000) / 60;
									long hours = diffMinutes / 60;
									System.out.print("Hours:" + diffMinutes);
									queryValidation(sectionIdS, catId, String.valueOf(diffMinutes),
											crfQuestionList.get(position).getAnswer(),
											crfQuestionList.get(position).getQuestionId(),
											crfQuestionList.get(position).getAnswer());
								} catch (ParseException e) {
									// TODO Auto-generated catch block
									e.printStackTrace();
								}

							}
						}
					}
					if (crfQuestionList.get(8).getAnswer().equals("Other")) {
						QuestionsEntity questEnt4 = questionDAO
								.findByQuestionId(crfQuestionList.get(9).getQuestionId());
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(9).getQuestionId(),
								crfQuestionList.get(9).getAnswer(), questEnt4.getQueryText());
					}
					if (!crfQuestionList.get(8).getAnswer().equals("Other")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(9).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}

			}
			if (sectionIdS == 25) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().length() > 0
							&& crfQuestionList.get(3).getAnswer().length() > 0
							&& crfQuestionList.get(4).getAnswer().length() > 0) {
						double totVal = Double.parseDouble(crfQuestionList.get(2).getAnswer())
								+ Double.parseDouble(crfQuestionList.get(3).getAnswer())
								+ Double.parseDouble(crfQuestionList.get(4).getAnswer());
						if (totVal != 100) {
							queryValidation(sectionIdS, catId, crfQuestionList.get(2).getAnswer(),
									String.valueOf(totVal), crfQuestionList.get(2).getQuestionId(),
									crfQuestionList.get(2).getAnswer());
							queryValidation(sectionIdS, catId, crfQuestionList.get(3).getAnswer(),
									String.valueOf(totVal), crfQuestionList.get(3).getQuestionId(),
									crfQuestionList.get(3).getAnswer());
							queryValidation(sectionIdS, catId, crfQuestionList.get(4).getAnswer(),
									String.valueOf(totVal), crfQuestionList.get(4).getQuestionId(),
									crfQuestionList.get(4).getAnswer());
						}
					}
					if (crfQuestionList.get(5).getAnswer().length() > 0
							&& crfQuestionList.get(6).getAnswer().length() > 0) {
						if (crfQuestionList.get(5).getAnswer().contains("No Exudate")) {
							queryValidation(sectionIdS, catId, crfQuestionList.get(6).getAnswer(),
									crfQuestionList.get(6).getAnswer(), crfQuestionList.get(6).getQuestionId(),
									crfQuestionList.get(6).getAnswer());
						}
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(i).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 27) {
				if (crfQuestionList.get(0).getAnswer().equals("Completed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(1).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), crfQuestionList.get(1).getAnswer());
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Completed")) {
					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(1).getQuestionId());
					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(),
							crfQuestionList.get(1).getAnswer(), questEntS.getQueryText());
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
//			if (sectionIdS == 27) {
//				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
//					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
//					String[] questArr = questEnt.getReqOptions().split(",");
//					for (int i = 0; i < questArr.length; i++) {
//						QuestionsEntity questEntN = questionDAO
//								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
//						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
//						queryValidationFollowing(sectionIdS, catId, "", "",
//								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
//								questEntN.getQueryText());
//					}
//					if (crfQuestionList.get(3).getAnswer().length() > 0
//							&& crfQuestionList.get(4).getAnswer().length() > 0) {
//						queryValidation(sectionIdS, catId, crfQuestionList.get(3).getAnswer(),
//								crfQuestionList.get(3).getAnswer(), crfQuestionList.get(4).getQuestionId(),
//								crfQuestionList.get(4).getAnswer());
//					}
//					if (crfQuestionList.get(3).getAnswer().length() > 0
//							&& crfQuestionList.get(5).getAnswer().length() > 0) {
//						queryValidation(sectionIdS, catId, crfQuestionList.get(3).getAnswer(),
//								crfQuestionList.get(5).getAnswer(), crfQuestionList.get(5).getQuestionId(),
//								crfQuestionList.get(5).getAnswer());
//					}
//					if (crfQuestionList.get(4).getAnswer().length() > 0
//							&& crfQuestionList.get(5).getAnswer().length() > 0) {
//						queryValidation(sectionIdS, catId, crfQuestionList.get(4).getAnswer(),
//								crfQuestionList.get(5).getAnswer(), crfQuestionList.get(5).getQuestionId(),
//								crfQuestionList.get(5).getAnswer());
//					}
//					// Auto Close Other Fields
//					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(7).getQuestionId(),
//							sectionIdS, catId, crfSec.getVisitId(), "");
//				}
//				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
//					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(7).getQuestionId());
//					String answer = crfQuestionList.get(7).getAnswer();
//					queryValidationFollowing(sectionIdS, catId, "", "", questEnt.getQuestionId(), answer,
//							questEnt.getQueryText());
//					QuestionsEntity questEnt2 = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
//					String[] questArr = questEnt2.getReqOptions().split(",");
//					for (int i = 0; i < questArr.length; i++) {
//						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
//								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
//								crfSec.getVisitId(), "");
//					}
//				}
//			}

			if (sectionIdS == 30) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(1).getQuestionId());
					String answer = crfQuestionList.get(1).getAnswer();
					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(), answer,
							questEnt.getQueryText());
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(1).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
			if (sectionIdS == 32) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(1).getQuestionId());
					String answer = crfQuestionList.get(1).getAnswer();
					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(), answer,
							questEnt.getQueryText());
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					// Auto Close Other Fields
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(1).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
			if (sectionIdS == 34) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEntS = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEntS.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 35) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().length() > 0) {
						List<CRFQuestionsEntity> crfQuest = crfQuestionDAO.findByQuestionAndPatient(5,
								crfQuestionList.get(0).getPatientId());
						if (crfQuest.size() > 0) {
							if (crfQuest.get(0).getAnswer().length() > 0) {
								updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
										crfQuestionList.get(2).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
										crfQuestionList.get(2).getAnswer());
								queryValidation(sectionIdS, catId, crfQuest.get(0).getAnswer(),
										crfQuestionList.get(2).getAnswer(), crfQuestionList.get(2).getQuestionId(),
										crfQuestionList.get(2).getAnswer());
							}
						}
					}

					if (crfQuestionList.get(4).getAnswer().equals("Recovered or resolved")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(6).getQuestionId());
						String answer = crfQuestionList.get(6).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(6).getQuestionId(),
								answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(4).getAnswer().equals("Recovered or resolved")
							&& !crfQuestionList.get(4).getAnswer().equals("Recovered or resolved with sequelae")) {
						// Auto Close Other Fields
						if (crfQuestionList.get(6).getAnswer().length() > 0) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(6).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(6).getAnswer());
						}
					}
					if (crfQuestionList.get(4).getAnswer().equals("Recovered or resolved with sequelae")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(6).getQuestionId());
						String answer = crfQuestionList.get(6).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(6).getQuestionId(),
								answer, questEnt3.getQueryText());
						QuestionsEntity questEnt5 = questionDAO
								.findByQuestionId(crfQuestionList.get(5).getQuestionId());
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(5).getQuestionId(),
								crfQuestionList.get(5).getAnswer(), questEnt5.getQueryText());
					}
					if (!crfQuestionList.get(4).getAnswer().equals("Recovered or resolved with sequelae")) {
						// Auto Close Other Fields
						if (crfQuestionList.get(5).getAnswer().length() > 0) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(5).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(5).getAnswer());
						}
					}
					if (crfQuestionList.get(4).getAnswer().length() > 0
							&& crfQuestionList.get(7).getAnswer().length() > 0) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(4).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(4).getAnswer());
						queryValidation(sectionIdS, catId, crfQuestionList.get(4).getAnswer(),
								crfQuestionList.get(7).getAnswer(), crfQuestionList.get(4).getQuestionId(),
								crfQuestionList.get(4).getAnswer());
					}
					if (crfQuestionList.get(4).getAnswer().length() > 0
							&& crfQuestionList.get(7).getAnswer().length() > 0) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(7).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(7).getAnswer());
						queryValidation(sectionIdS, catId, crfQuestionList.get(7).getAnswer(),
								crfQuestionList.get(4).getAnswer(), crfQuestionList.get(7).getQuestionId(),
								crfQuestionList.get(7).getAnswer());
					}
					if (crfQuestionList.get(9).getAnswer().length() > 0
							&& crfQuestionList.get(7).getAnswer().length() > 0) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(9).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(9).getAnswer());
						if (crfQuestionList.get(9).getAnswer().equals("Yes")) {
							queryValidation(sectionIdS, catId, crfQuestionList.get(9).getAnswer(),
									crfQuestionList.get(7).getAnswer(), crfQuestionList.get(9).getQuestionId(),
									crfQuestionList.get(9).getAnswer());
							sendAEEmail(crfQuestionList.get(0).getPatientId());
						}
						if (crfQuestionList.get(9).getAnswer().equals("No")) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(9).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(9).getAnswer());
						}
					}
					if (crfQuestionList.get(2).getAnswer().length() > 0
							&& crfQuestionList.get(6).getAnswer().length() > 0) {

						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(6).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(6).getAnswer());

						queryValidation(sectionIdS, catId, crfQuestionList.get(2).getAnswer(),
								crfQuestionList.get(6).getAnswer(), crfQuestionList.get(6).getQuestionId(),
								crfQuestionList.get(6).getAnswer());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					for (int i = 1; i < 12; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(i).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 36) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(3).getAnswer().contains("No")) {
						if (crfQuestionList.get(2).getAnswer().length() > 0
								&& crfQuestionList.get(2).getAnswer().length() > 0) {
							queryValidation(sectionIdS, catId, crfQuestionList.get(2).getAnswer(),
									crfQuestionList.get(4).getAnswer(), crfQuestionList.get(4).getQuestionId(),
									crfQuestionList.get(4).getAnswer());
						} else {
							QuestionsEntity questEnt3 = questionDAO
									.findByQuestionId(crfQuestionList.get(4).getQuestionId());
							String answer = crfQuestionList.get(4).getAnswer();
							queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(4).getQuestionId(),
									answer, questEnt3.getQueryText());
						}
					}
					if (!crfQuestionList.get(3).getAnswer().contains("No")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(4).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}

					if (crfQuestionList.get(5).getAnswer().contains("Adverse Event (AE)")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(6).getQuestionId());
						String answer = crfQuestionList.get(6).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(6).getQuestionId(),
								answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(5).getAnswer().contains("Adverse Event (AE)")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(6).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(6).getAnswer());
					}
					if (crfQuestionList.get(5).getAnswer().contains("Medical History")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(7).getQuestionId());
						String answer = crfQuestionList.get(7).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(7).getQuestionId(),
								answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(5).getAnswer().contains("Medical History")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(7).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(7).getAnswer());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					for (int i = 1; i < 8; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(i).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 37) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(3).getAnswer().contains("No")) {
						if (crfQuestionList.get(2).getAnswer().length() > 0
								&& crfQuestionList.get(2).getAnswer().length() > 0) {
							queryValidation(sectionIdS, catId, crfQuestionList.get(2).getAnswer(),
									crfQuestionList.get(4).getAnswer(), crfQuestionList.get(4).getQuestionId(),
									crfQuestionList.get(4).getAnswer());
						} else {
							QuestionsEntity questEnt3 = questionDAO
									.findByQuestionId(crfQuestionList.get(4).getQuestionId());
							String answer = crfQuestionList.get(4).getAnswer();
							queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(4).getQuestionId(),
									answer, questEnt3.getQueryText());
						}
					}
					if (!crfQuestionList.get(3).getAnswer().contains("No")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(4).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}

					if (crfQuestionList.get(14).getAnswer().contains("Adverse Event (AE)")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(15).getQuestionId());
						String answer = crfQuestionList.get(15).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(15).getQuestionId(),
								answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(14).getAnswer().contains("Adverse Event (AE)")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(15).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(15).getAnswer());
					}
					if (crfQuestionList.get(14).getAnswer().contains("Medical History")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(16).getQuestionId());
						String answer = crfQuestionList.get(16).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(16).getQuestionId(),
								answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(14).getAnswer().contains("Medical History")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(16).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(16).getAnswer());
					}
					if (crfQuestionList.get(6).getAnswer().contains("Other")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(7).getQuestionId());
						String answer = crfQuestionList.get(7).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(7).getQuestionId(),
								answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(6).getAnswer().contains("Other")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(7).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
					if (crfQuestionList.get(8).getAnswer().contains("Other")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(9).getQuestionId());
						String answer = crfQuestionList.get(9).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(9).getQuestionId(),
								answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(8).getAnswer().contains("Other")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(7).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
					if (crfQuestionList.get(10).getAnswer().contains("Other")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(11).getQuestionId());
						String answer = crfQuestionList.get(11).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(11).getQuestionId(),
								answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(10).getAnswer().contains("Other")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(11).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
					if (crfQuestionList.get(12).getAnswer().contains("Other")) {
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(13).getQuestionId());
						String answer = crfQuestionList.get(13).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(13).getQuestionId(),
								answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(12).getAnswer().contains("Other")) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(13).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					for (int i = 1; i < 17; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(i).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
			}
//			if (sectionIdS == 51) {
//				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
//					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(5).getQuestionId(),
//							sectionIdS, catId, crfSec.getVisitId(), "");
//					QuestionsEntity questEnt2 = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
//					String[] questArr = questEnt2.getVisibleOptions().split(",");
//					for (int i = 0; i < questArr.length; i++) {
//						QuestionsEntity questEntN = questionDAO
//								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
//						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
//						queryValidationFollowing(sectionIdS, catId, "", "",
//								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
//								questEntN.getQueryText());
//					}
//				}
//				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
//					QuestionsEntity questEnt2 = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
//					String[] questArr = questEnt2.getVisibleOptions().split(",");
//					for (int i = 0; i < questArr.length; i++) {
//						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
//								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
//								crfSec.getVisitId(), "");
//					}
//					QuestionsEntity questEnt3 = questionDAO.findByQuestionId(crfQuestionList.get(5).getQuestionId());
//					String answer = crfQuestionList.get(5).getAnswer();
//					queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(5).getQuestionId(), answer,
//							questEnt3.getQueryText());
//				}
//			}
			if (sectionIdS == 53) {
				for (int i = 0; i < 25; i++) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(i).getQuestionId());
					if (crfQuestionList.get(i).getAnswer().equals("Washout NOT Met")
							&& questEnt.getQuestionType().equals("SELECT")) {
						Integer posInteger = i + 1;
						QuestionsEntity questEnt3 = questionDAO
								.findByQuestionId(crfQuestionList.get(posInteger).getQuestionId());
						String answer = crfQuestionList.get(posInteger).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(posInteger).getQuestionId(), answer, questEnt3.getQueryText());
					}
					if (!crfQuestionList.get(i).getAnswer().equals("Washout NOT Met")
							&& questEnt.getQuestionType().equals("SELECT")) {
						Integer posInteger = i + 1;
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(posInteger).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								"");
					}
				}
			}
			if (sectionIdS == 54) {
				for (int i = 0; i < 3; i++) {
					if (crfQuestionList.get(i).getAnswer().length() == 0) {
						QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(i).getQuestionId());
						String answer = crfQuestionList.get(i).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(i).getQuestionId(),
								answer, questEnt.getQueryText());
					} else {
						updateQuery(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(i).getQuestionId(),
								sectionIdS, catId, crfSec.getVisitId(), crfQuestionList.get(i).getAnswer());
					}
				}
			}
			if (sectionIdS == 55) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
				}
				QuestionsEntity questEnt3 = questionDAO.findByQuestionId(crfQuestionList.get(3).getQuestionId());
				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(3).getQuestionId(),
						crfQuestionList.get(3).getAnswer(), questEnt3.getQueryText());
			}
			if (sectionIdS == 56) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().equals("Yes")) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(3).getQuestionId());
						String answer = crfQuestionList.get(3).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(3).getQuestionId(),
								answer, questEntN.getQueryText());
					}
					if (!crfQuestionList.get(2).getAnswer().equals("Yes")) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(3).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(3).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
			if (sectionIdS == 59) {
				if (crfQuestionList.get(0).getAnswer().equals("Female")) {
					String[] questArr = ("1,2").split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}

					if (crfQuestionList.get(1).getAnswer().length() > 0) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(1).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(1).getAnswer());
						if (crfQuestionList.get(1).getAnswer().equals("Yes")) {
							queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(),
									crfQuestionList.get(1).getAnswer());
						}
					}
					if (crfQuestionList.get(2).getAnswer().equals("Childbearing Potential")) {
						String[] questArrN = ("5,6").split(",");
						for (int i = 0; i < questArrN.length; i++) {
							QuestionsEntity questEntN = questionDAO.findByQuestionId(
									crfQuestionList.get(Integer.parseInt(questArrN[i])).getQuestionId());
							String answer = crfQuestionList.get(Integer.parseInt(questArrN[i])).getAnswer();
							queryValidationFollowing(sectionIdS, catId, "", "",
									crfQuestionList.get(Integer.parseInt(questArrN[i])).getQuestionId(), answer,
									questEntN.getQueryText());
						}
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(3).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(4).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");

						if (crfQuestionList.get(6).getAnswer().equals("Yes")) {
							QuestionsEntity questEntN = questionDAO
									.findByQuestionId(crfQuestionList.get(7).getQuestionId());
							String answer = crfQuestionList.get(7).getAnswer();
							queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(7).getQuestionId(),
									answer, questEntN.getQueryText());

							if (crfQuestionList.get(7).getAnswer().length() > 0) {
								// Auto Close Other Fields
								updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
										crfQuestionList.get(7).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
										crfQuestionList.get(7).getAnswer());

								queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(7).getQuestionId(),
										crfQuestionList.get(7).getAnswer());
							}
						}
						if (!crfQuestionList.get(6).getAnswer().equals("Yes")) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(7).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");

							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(6).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(6).getAnswer());

							queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(6).getQuestionId(),
									crfQuestionList.get(6).getAnswer());
						}
					}
					if (crfQuestionList.get(2).getAnswer().equals("Not of Childbearing Potential")) {
						String[] questArrN = ("5,6").split(",");
						for (int i = 0; i < questArrN.length; i++) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(Integer.parseInt(questArrN[i])).getQuestionId(), sectionIdS,
									catId, crfSec.getVisitId(), "");
						}
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(7).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");

						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(3).getQuestionId());
						String answer = crfQuestionList.get(3).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(3).getQuestionId(),
								answer, questEntN.getQueryText());
						if (crfQuestionList.get(3).getAnswer().equals("Surgically Sterilized")) {
							QuestionsEntity questEnt3 = questionDAO
									.findByQuestionId(crfQuestionList.get(4).getQuestionId());
							String answer3 = crfQuestionList.get(4).getAnswer();
							queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(4).getQuestionId(),
									answer3, questEnt3.getQueryText());
						}
						if (!crfQuestionList.get(3).getAnswer().equals("Surgically Sterilized")) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(4).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
						}
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Female")) {
					String[] questArr = ("1,2,3,4,5,6,7").split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 60) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().length() > 0) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(2).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(2).getAnswer());

						queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(2).getQuestionId(),
								crfQuestionList.get(2).getAnswer());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
					queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(0).getQuestionId(),
							crfQuestionList.get(0).getAnswer());
				}
			}
			if (sectionIdS == 61) {
				if (crfQuestionList.get(0).getAnswer().equals("Completed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().contains("Abnormal")) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(3).getQuestionId());
						String answer = crfQuestionList.get(3).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(3).getQuestionId(),
								answer, questEntN.getQueryText());
					}
					if (!crfQuestionList.get(2).getAnswer().contains("Abnormal")) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(3).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Completed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
				QuestionsEntity questEnt4 = questionDAO.findByQuestionId(crfQuestionList.get(4).getQuestionId());
				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(4).getQuestionId(),
						crfQuestionList.get(4).getAnswer(), questEnt4.getQueryText());
			}
			if (sectionIdS == 62) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());

						if (i == 12 && crfQuestionList.get(i).getAnswer().length() > 0) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS,
									catId, crfSec.getVisitId(), crfQuestionList.get(i).getAnswer());
							queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(i).getQuestionId(),
									crfQuestionList.get(i).getAnswer());
						}
					}

				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 63) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(7).getAnswer().equals("No")) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(9).getQuestionId());
						String answer = crfQuestionList.get(9).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(9).getQuestionId(),
								answer, questEntN.getQueryText());
						if (crfQuestionList.get(9).getAnswer().length() > 0) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(9).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(9).getAnswer());
							queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(9).getQuestionId(),
									crfQuestionList.get(9).getAnswer());
						}
					}
					if (!crfQuestionList.get(7).getAnswer().equals("No")) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(9).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}

				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(9).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
			if (sectionIdS == 64) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(2).getAnswer().equals("Yes")) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(3).getQuestionId());
						String answer = crfQuestionList.get(3).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(3).getQuestionId(),
								answer, questEntN.getQueryText());
					}
					if (!crfQuestionList.get(2).getAnswer().equals("Yes")) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(3).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
					if (crfQuestionList.get(4).getAnswer().equals("Yes")) {
						QuestionsEntity questEnt4 = questionDAO
								.findByQuestionId(crfQuestionList.get(4).getQuestionId());
						String[] questArr4 = questEnt4.getReqOptions().split(",");
						for (int i = 0; i < questArr4.length; i++) {
							QuestionsEntity questEntN = questionDAO.findByQuestionId(
									crfQuestionList.get(Integer.parseInt(questArr4[i])).getQuestionId());
							String answer = crfQuestionList.get(Integer.parseInt(questArr4[i])).getAnswer();
							queryValidationFollowing(sectionIdS, catId, "", "",
									crfQuestionList.get(Integer.parseInt(questArr4[i])).getQuestionId(), answer,
									questEntN.getQueryText());
						}
					}
					if (!crfQuestionList.get(4).getAnswer().equals("Yes")) {
						QuestionsEntity questEnt4 = questionDAO
								.findByQuestionId(crfQuestionList.get(4).getQuestionId());
						String[] questArr4 = questEnt4.getReqOptions().split(",");
						for (int i = 0; i < questArr4.length; i++) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(Integer.parseInt(questArr4[i])).getQuestionId(), sectionIdS,
									catId, crfSec.getVisitId(), "");
						}

					}
					if (crfQuestionList.get(10).getAnswer().equals("No")) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(11).getQuestionId());
						String answer = crfQuestionList.get(11).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(11).getQuestionId(),
								answer, questEntN.getQueryText());
						if (crfQuestionList.get(11).getAnswer().length() > 0) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(11).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(11).getAnswer());
							queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(11).getQuestionId(),
									crfQuestionList.get(11).getAnswer());
						}
					}
					if (!crfQuestionList.get(10).getAnswer().equals("No")) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(11).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < 13; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}

				QuestionsEntity questEnt13 = questionDAO.findByQuestionId(crfQuestionList.get(12).getQuestionId());
				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(13).getQuestionId(),
						crfQuestionList.get(13).getAnswer(), questEnt13.getQueryText());
			}
			if (sectionIdS == 65) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(3).getAnswer().equals("No")) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(4).getQuestionId());
						String answer = crfQuestionList.get(4).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(4).getQuestionId(),
								answer, questEntN.getQueryText());
					}
					if (!crfQuestionList.get(3).getAnswer().equals("No")) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(4).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
					if (crfQuestionList.get(5).getAnswer().equals("No")) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(6).getQuestionId());
						String answer = crfQuestionList.get(6).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(6).getQuestionId(),
								answer, questEntN.getQueryText());
						if (crfQuestionList.get(6).getAnswer().length() > 0) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(6).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(6).getAnswer());
							queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(6).getQuestionId(),
									crfQuestionList.get(6).getAnswer());
						}
					}
					if (!crfQuestionList.get(5).getAnswer().equals("No")) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(6).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(4).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(6).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
				QuestionsEntity questEnt8 = questionDAO.findByQuestionId(crfQuestionList.get(8).getQuestionId());
				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(8).getQuestionId(),
						crfQuestionList.get(8).getAnswer(), questEnt8.getQueryText());
			}
			if (sectionIdS == 66) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(10).getAnswer().equals("No")) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(11).getQuestionId());
						String answer = crfQuestionList.get(11).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(11).getQuestionId(),
								answer, questEntN.getQueryText());
						if (crfQuestionList.get(11).getAnswer().length() > 0) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(11).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(11).getAnswer());
							queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(11).getQuestionId(),
									crfQuestionList.get(11).getAnswer());
						}
					}
					if (!crfQuestionList.get(10).getAnswer().equals("No")) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(11).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(11).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
				QuestionsEntity questEnt13 = questionDAO.findByQuestionId(crfQuestionList.get(13).getQuestionId());
				queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(13).getQuestionId(),
						crfQuestionList.get(13).getAnswer(), questEnt13.getQueryText());
			}
			if (sectionIdS == 67) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(3).getAnswer().equals("Yes")) {
						Integer posInt = 4;
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(posInt).getQuestionId());
						String answer = crfQuestionList.get(posInt).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(posInt).getQuestionId(),
								answer, questEntN.getQueryText());
					}
					if (!crfQuestionList.get(3).getAnswer().equals("Yes")) {
						Integer posInt = 4;
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(posInt).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								"");
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(), crfQuestionList.get(4).getQuestionId(),
							sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
			if (sectionIdS == 68) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(1).getAnswer().length() > 0) {
						// Auto Close Other Fields
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(1).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(1).getAnswer());

						queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(),
								crfQuestionList.get(1).getAnswer());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 69) {
				if (crfQuestionList.get(0).getAnswer().equals("Completed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Completed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 70) {
				QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					String[] questArr = questEnt.getVisibleOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
						if (answer.length() > 0 && (i > 0)) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS,
									catId, crfSec.getVisitId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer());

							queryValidation(sectionIdS, catId, "", "",
									crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(),
									crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer());
						}
					}
				}
			}
			if (sectionIdS == 71) {
				queryValidation(sectionIdS, catId, "", "", crfQuestionList.get(1).getQuestionId(),
						crfQuestionList.get(1).getAnswer());
			}
			if (sectionIdS == 72) {
				if (crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(3).getAnswer().equals("Other")) {
						Integer posInt = 4;
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(posInt).getQuestionId());
						String answer = crfQuestionList.get(posInt).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(posInt).getQuestionId(),
								answer, questEntN.getQueryText());
					}
					if (!crfQuestionList.get(3).getAnswer().equals("Other")) {
						Integer posInt = 4;
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(posInt).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								"");
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Confirmed")) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), sectionIdS, catId,
								crfSec.getVisitId(), "");
					}
					Integer posInt = 4;
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
							crfQuestionList.get(posInt).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
				}
			}
			if (sectionIdS == 73) {
				if (crfQuestionList.get(0).getAnswer().equals("Yes")) {
					System.out.print("Testing1" + "\n");
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(6).getAnswer()
							.equals("Requires subject hospitalization or prolongs existing hospitalization")) {
						System.out.print("Testing2" + "\n");
						String disOpt = "7,8";
						String[] questArr2 = disOpt.split(",");
						for (int i = 0; i < questArr2.length; i++) {
							QuestionsEntity questEntN = questionDAO.findByQuestionId(
									crfQuestionList.get(Integer.parseInt(questArr2[i])).getQuestionId());
							String answer = crfQuestionList.get(Integer.parseInt(questArr2[i])).getAnswer();
							queryValidationFollowing(sectionIdS, catId, "", "",
									crfQuestionList.get(Integer.parseInt(questArr2[i])).getQuestionId(), answer,
									questEntN.getQueryText());
						}
					}
					if (!crfQuestionList.get(6).getAnswer()
							.equals("Requires subject hospitalization or prolongs existing hospitalization")) {
						System.out.print("Testing3" + "\n");
						String disOpt = "7,8";
						String[] questArr2 = disOpt.split(",");
						for (int i = 0; i < questArr2.length; i++) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(Integer.parseInt(questArr2[i])).getQuestionId(), sectionIdS,
									catId, crfSec.getVisitId(),
									crfQuestionList.get(Integer.parseInt(questArr2[i])).getAnswer());
						}
					}
					if (crfQuestionList.get(6).getAnswer().equals("Results in death")) {
						String disOpt = "13,14,15,16";
						System.out.print("Testing4" + "\n");
						String[] questArr2 = disOpt.split(",");
						for (int i = 0; i < questArr2.length; i++) {
							QuestionsEntity questEntN = questionDAO.findByQuestionId(
									crfQuestionList.get(Integer.parseInt(questArr2[i])).getQuestionId());
							String answer = crfQuestionList.get(Integer.parseInt(questArr2[i])).getAnswer();
							queryValidationFollowing(sectionIdS, catId, "", "",
									crfQuestionList.get(Integer.parseInt(questArr2[i])).getQuestionId(), answer,
									questEntN.getQueryText());
						}
					}
					if (!crfQuestionList.get(6).getAnswer().equals("Results in death")) {
						String disOpt = "13,14,15,16";
						System.out.print("Testing5" + "\n");
						String[] questArr2 = disOpt.split(",");
						for (int i = 0; i < questArr2.length; i++) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(Integer.parseInt(questArr2[i])).getQuestionId(), sectionIdS,
									catId, crfSec.getVisitId(),
									crfQuestionList.get(Integer.parseInt(questArr2[i])).getAnswer());
						}
					}
					if (crfQuestionList.get(6).getAnswer()
							.equals("Life threatening (subject at immediate risk of dying from the adverse experience)")
							&& crfQuestionList.get(1).getAnswer().length() > 0) {
						System.out.print("Testing6" + "\n");
						List<CRFQuestionsEntity> crfQueEntities = crfQuestionDAO.findByQuestionAndPatient(263,
								crfQuestionList.get(0).getPatientId());
						if (crfQueEntities.size() >= Integer.parseInt(crfQuestionList.get(1).getAnswer())) {
							queryValidation(sectionIdS, catId, crfQuestionList.get(6).getAnswer(),
									crfQueEntities.get(Integer.parseInt(crfQuestionList.get(1).getAnswer()) - 1)
											.getAnswer(),
									crfQuestionList.get(6).getQuestionId(), crfQuestionList.get(6).getAnswer());
						}
					}
					if (crfQuestionList.get(6).getAnswer().equals("Results in death")
							&& crfQuestionList.get(1).getAnswer().length() > 0) {
						System.out.print("Testing7" + "\n");
						List<CRFQuestionsEntity> crfQueEntities = crfQuestionDAO.findByQuestionAndPatient(263,
								crfQuestionList.get(0).getPatientId());
						if (crfQueEntities.size() >= Integer.parseInt(crfQuestionList.get(1).getAnswer())) {
							queryValidation(sectionIdS, catId, crfQuestionList.get(6).getAnswer(),
									crfQueEntities.get(Integer.parseInt(crfQuestionList.get(1).getAnswer()) - 1)
											.getAnswer(),
									crfQuestionList.get(6).getQuestionId(), crfQuestionList.get(6).getAnswer());
						}
					}
					if (crfQuestionList.get(1).getAnswer().length() > 0
							&& crfQuestionList.get(2).getAnswer().length() > 0) {
						System.out.print("Testing8" + "\n");
						List<CRFQuestionsEntity> crfQueEntities = crfQuestionDAO.findByQuestionAndPatient(255,
								crfQuestionList.get(0).getPatientId());
						if (crfQueEntities.size() >= Integer.parseInt(crfQuestionList.get(1).getAnswer())) {
							updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
									crfQuestionList.get(2).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
									crfQuestionList.get(2).getAnswer());

							queryValidation(sectionIdS, catId, crfQuestionList.get(2).getAnswer(),
									crfQueEntities.get(Integer.parseInt(crfQuestionList.get(1).getAnswer()) - 1)
											.getAnswer(),
									crfQuestionList.get(2).getQuestionId(), crfQuestionList.get(2).getAnswer());
						}
					}
					if (crfQuestionList.get(26).getAnswer().length() > 0
							&& crfQuestionList.get(2).getAnswer().length() > 0) {
						System.out.print("Testing9" + "\n");
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(26).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(26).getAnswer());
						queryValidation(sectionIdS, catId, crfQuestionList.get(26).getAnswer(),
								crfQuestionList.get(2).getAnswer(), crfQuestionList.get(26).getQuestionId(),
								crfQuestionList.get(26).getAnswer());
					}
					if (crfQuestionList.get(7).getAnswer().length() > 0
							&& crfQuestionList.get(8).getAnswer().length() > 0) {
						System.out.print("Testing10" + "\n");

						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(8).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(8).getAnswer());

						queryValidation(sectionIdS, catId, crfQuestionList.get(8).getAnswer(),
								crfQuestionList.get(7).getAnswer(), crfQuestionList.get(8).getQuestionId(),
								crfQuestionList.get(8).getAnswer());
					}
					if (crfQuestionList.get(4).getAnswer().length() > 0
							&& crfQuestionList.get(2).getAnswer().length() > 0) {
						System.out.print("Testing11" + "\n");
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(4).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(4).getAnswer());

						queryValidation(sectionIdS, catId, crfQuestionList.get(4).getAnswer(),
								crfQuestionList.get(2).getAnswer(), crfQuestionList.get(4).getQuestionId(),
								crfQuestionList.get(4).getAnswer());
					}
					if (crfQuestionList.get(13).getAnswer().length() > 0
							&& crfQuestionList.get(2).getAnswer().length() > 0) {
						System.out.print("Testing12" + "\n");
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(13).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								crfQuestionList.get(13).getAnswer());
						queryValidation(sectionIdS, catId, crfQuestionList.get(13).getAnswer(),
								crfQuestionList.get(2).getAnswer(), crfQuestionList.get(13).getQuestionId(),
								crfQuestionList.get(13).getAnswer());
					}
				}
				if (!crfQuestionList.get(0).getAnswer().equals("Yes")) {
					for (int i = 1; i < 38; i++) {
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(i).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
					}
				}
			}
			if (sectionIdS == 74) {
				if (crfQuestionList.get(0).getAnswer().length() > 0) {
					QuestionsEntity questEnt = questionDAO.findByQuestionId(crfQuestionList.get(0).getQuestionId());
					String[] questArr = questEnt.getReqOptions().split(",");
					for (int i = 0; i < questArr.length; i++) {
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId());
						String answer = crfQuestionList.get(Integer.parseInt(questArr[i])).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "",
								crfQuestionList.get(Integer.parseInt(questArr[i])).getQuestionId(), answer,
								questEntN.getQueryText());
					}
					if (crfQuestionList.get(1).getAnswer().equals("Other")) {
						Integer posInt = 2;
						QuestionsEntity questEntN = questionDAO
								.findByQuestionId(crfQuestionList.get(posInt).getQuestionId());
						String answer = crfQuestionList.get(posInt).getAnswer();
						queryValidationFollowing(sectionIdS, catId, "", "", crfQuestionList.get(posInt).getQuestionId(),
								answer, questEntN.getQueryText());
					}
					if (!crfQuestionList.get(1).getAnswer().equals("Other")) {
						Integer posInt = 2;
						updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
								crfQuestionList.get(posInt).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(),
								"");
					}
				}
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private void processYesNoWithAbnormal(List<CRFQuestionModel> crfQuestionList, int yesIndex, int abnormalIndex,
			int nextIndex, Integer sectionIdS, Integer catId, CRFSectionsEntity crfSec) {
		String yesAnswer = crfQuestionList.get(yesIndex).getAnswer();
		try {
			if ("Confirmed".equals(yesAnswer)) {
				QuestionsEntity questEnt = questionDAO
						.findByQuestionId(crfQuestionList.get(abnormalIndex).getQuestionId());
				String answer = crfQuestionList.get(abnormalIndex).getAnswer();
				queryValidationFollowing(sectionIdS, catId, "", "", questEnt.getQuestionId(), answer,
						questEnt.getQueryText());

				String abnormalAnswer = crfQuestionList.get(abnormalIndex).getAnswer();
				if (abnormalAnswer.contains("Abnormal")) {
					QuestionsEntity questEntNext = questionDAO
							.findByQuestionId(crfQuestionList.get(nextIndex).getQuestionId());
					queryValidationFollowing(sectionIdS, catId, "", "", questEntNext.getQuestionId(),
							crfQuestionList.get(nextIndex).getAnswer(), questEntNext.getQueryText());
				} else {
					updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
							crfQuestionList.get(nextIndex).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
				}
			} else {
				updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
						crfQuestionList.get(abnormalIndex).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
				updateQueryAutoClose(crfQuestionList.get(0).getPatientId(),
						crfQuestionList.get(nextIndex).getQuestionId(), sectionIdS, catId, crfSec.getVisitId(), "");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void queryValidationFollowing(Integer sectionIdS, Integer catId, String answer1, String answer2,
			Integer questionId, String queryAnswer, String queryText) {
		try {
			CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
			if (queryAnswer.length() == 0) {
				createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(), queryText);
			} else {
				updateQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(), queryAnswer);
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void dateQueryValidation(Integer sectionIdS, Integer catId, Integer questionId, String queryAnswer,
			String patientId) {
		try {
			if (sectionIdS != 2 && sectionIdS != 6) {
				List<CRFQuestionsEntity> crfQuest = crfQuestionDAO.findByQuestionAndPatient(5, patientId);
				if (crfQuest.size() > 0 && queryAnswer.length() > 0) {
					if (crfQuest.get(0).getAnswer() != null && crfQuest.get(0).getAnswer().length() > 0) {
						CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
						String answer1 = crfQuest.get(0).getAnswer();
						Date date1 = getDateFormat().parse(answer1);
						Date date2 = getDateFormat().parse(queryAnswer);
						long diff = date2.getTime() - date1.getTime();
						float dvDays = (diff / (1000 * 60 * 60 * 24));
						System.out.print("QDays" + dvDays);
						if (dvDays < 0) {
							createQuery(patientId, questionId, sectionIdS, catId, crfSec.getVisitId(),
									"Selected Date is before Informed consent date, Please review and update.");
						} else {
							updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId,
									crfSec.getVisitId(), queryAnswer);
						}
					}
				}
			}
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void queryValidation(Integer sectionIdS, Integer catId, String answer1, String answer2, Integer questionId,
			String queryAnswer) {
		try {
			if (sectionIdS == 1) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				Date date1 = getDateFormat().parse(answer1);
				Date date2 = getDateFormat().parse(answer2);
				long diff = date1.getTime() - date2.getTime();
				float dvDays = (diff / (1000 * 60 * 60 * 24));
				System.out.print("QDays" + dvDays);
				if (dvDays < 0) {
					createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							"The Visit Date is before the Date of Informed Consent. Please review and update or clarify");
				} else {
					updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							queryAnswer);
				}
			}
			if (sectionIdS == 2) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				Date date1 = getDateFormat().parse(answer1);
				Date date2 = getDateFormat().parse(answer2);
				long diff = date1.getTime() - date2.getTime();
				float dvDays = (diff / (1000 * 60 * 60 * 24));
				System.out.print("QDays" + dvDays);
				if (dvDays < 0) {
					createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							"The Date of Informed Consent is after the Date of Enrollment. Please review and update or clarify");
				} else {
					updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							queryAnswer);
				}
			}
			if (sectionIdS == 4) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				Date date1 = getDateFormat().parse(answer1);
				Date date2 = getDateFormat().parse(answer2);
				long diff = date2.getTime() - date1.getTime();
				float dvDays = (diff / (1000 * 60 * 60 * 24));
				System.out.print("QDays" + dvDays);
				if (dvDays < 0) {
					createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							"Date of visit occurs before Date of Enrollment. Please review and update or clarify");
				} else {
					updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							queryAnswer);
				}
			}
			if (sectionIdS == 10) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				Date date1 = getDateFormat().parse(answer1);
				Date date2 = getDateFormat().parse(answer2);
				long diff = date1.getTime() - date2.getTime();
				float dvDays = (diff / (1000 * 60 * 60 * 24));
				System.out.print("QDays" + dvDays);
				if (dvDays < 0) {
					createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							"Physical Exam date should not before the visit date. Please review and update.");
				} else {
					updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							queryAnswer);
				}
			}
			if (sectionIdS == 11) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (questionId == 351 || questionId == 354 || questionId == 357 || questionId == 360
						|| questionId == 363 || questionId == 366) {
					if (queryAnswer.equals("Abnormal CS")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Abnormal clinical significance has been selected. Please confirm if this findings has been added to Adverse Events (AE) or Medical History as per as per investigator’s consideration or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 350) {
					if (Integer.parseInt(queryAnswer) < 90 || Integer.parseInt(queryAnswer) > 140) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Systolic Blood Pressure is outside the expected range (90-140 mmHg). kindly confirm the Investigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 353) {
					if (Integer.parseInt(queryAnswer) < 60 || Integer.parseInt(queryAnswer) > 90) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Diastolic Blood Pressure is outside the expected range (60-90 mmHg). kinldy confirm the Investigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 356) {
					if (Integer.parseInt(queryAnswer) < 60 || Integer.parseInt(queryAnswer) > 100) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Heart Rate is outside the expected range (60-100 bpm). kinldy confirm theInvestigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 359) {
					if (Integer.parseInt(queryAnswer) < 8 || Integer.parseInt(queryAnswer) > 16) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Respiratory Rate is outside the expected range (8-16 breaths per minute). kindly confirm the Investigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 362) {
					if (Integer.parseInt(queryAnswer) < 88 || Integer.parseInt(queryAnswer) > 92) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Oxyzen saturation is outside the expected range (88% - 92% ). kindly confirm theInvestigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 365) {
					double answerVal = Float.parseFloat(queryAnswer);
					if (answerVal < 95.5 || answerVal > 100.0) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Tempearture is outside the expected range ( 95.5ºF -100.0ºF  ).  Kindly confirm the Investigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 6) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				System.out.print("Data" + ":" + queryAnswer + ":" + catId + "\n");
				if (Integer.parseInt(queryAnswer) < 18) {
					createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							"PD: Subject is younger than 18 years at the time of informed consent. Please verify eligibility.");
				} else {
					updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							queryAnswer);
				}
			}
			if (sectionIdS == 25) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (questionId == 191) {
					if (!answer2.equals("Not Applicable: No Exudate Present")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"The amount of exudate volume absorbed into the index ulcer dressing is selected as No Exudate. Please review and update.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				} else {
					double answer2Val = Double.parseDouble(answer2);
					if (answer2Val != 100) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Appearance assessment should total to 100%. Please review and update.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
//			if (sectionIdS == 27) {
//				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
//				double answer1Val = Double.parseDouble(answer1);
//				double answer2Val = Double.parseDouble(answer2);
//				if (questionId == 214) {
//					if (answer2Val > answer1Val) {
//						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								"The volume applied cannot be greater than the volume drawn into the syringe. Please review and update");
//					} else {
//						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								queryAnswer);
//					}
//				}
//				if (questionId == 215) {
//					if (answer2Val > answer1Val) {
//						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								"The volume remaining in the syringe cannot be greater than the total volume drawn/applied. Please review and update");
//					} else {
//						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								queryAnswer);
//					}
//				}
//			}
//			if (sectionIdS == 43) {
//				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
//				if (answer2.equals("Antiseptic solution")) {
//					createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//							"PD:'Antiseptic solution’ is prohibited for wound cleaning as per protocol. Please review and confirm the selection");
//				} else {
//					updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//							queryAnswer);
//				}
//			}

//			if (sectionIdS == 14) {
//				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
//				if (Integer.parseInt(queryAnswer) > 10) {
//					createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//							"Pain assesment rating should be between 0-10. Please review and update.");
//				} else {
//					updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//							queryAnswer);
//				}
//			}
			if (sectionIdS == 13) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (questionId == 103) {
					if (queryAnswer.equals("Unclear or indeterminate UPT")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Urine pregnancy test result is recorded as 'Unclear/Indeterminate'. Please perform a blood pregnancy test at the local laboratory for confirmation.");
					} else if (queryAnswer.equals("Positive")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Pregnancy has been confirmed. As per protocol, the subject should be withdraw from the study once pregnancy is confirmed. Kinldy review and confirm.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 15) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (Integer.parseInt(queryAnswer) > 100) {
					createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							"The Range should be 0 - 100 only, Please review and update.");
				} else {
					updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							queryAnswer);
				}
			}
			if (sectionIdS == 16) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (Integer.parseInt(queryAnswer) > 100) {
					createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							"The Range should be 0 - 100 only, Please review and update.");
				} else {
					updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
							queryAnswer);
				}
			}
			if (sectionIdS == 19) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 133) {
					double b1CompVal = Float.parseFloat(queryAnswer);
					System.out.print("Value" + b1CompVal);
					if (b1CompVal < 4 || b1CompVal > 10) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"The reported HbA1c value is outside the expected range as per protocol. Please verify and confirm subject eligibility. In addition, confirm whether the finding has been recorded under Adverse Events (AE) or Medical History (MH), as per the investigator’s confirmation, or provide clarification");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
//				if (queryAnswer.length() > 0 && questionId == 136) {
//					double b2CompVal = Float.parseFloat(queryAnswer);
//					System.out.print("ValueN" + b2CompVal);
//					if (b2CompVal < 0.2 || b2CompVal > 15.0) {
//						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								"Creatinine must be between 0.2 and 15.0 mg/dL. Please verify");
//					} else {
//						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								queryAnswer);
//					}
//				}
			}
			if (sectionIdS == 21) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (questionId == 456 || questionId == 459 || questionId == 462) {
					if (queryAnswer.equals("Abnormal CS")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Abnormal clinical significance has been selected. Please confirm if this findings has been added to Adverse Events (AE) or Medical History as per as per investigator’s consideration or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 455) {
					if (Integer.parseInt(queryAnswer) < 60 || Integer.parseInt(queryAnswer) > 100) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Heart rate falls outside of normal expected range (<60 or >100 bpm). Please select if the result is abnormal or clarify.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 458) {
					double answerVal = Float.parseFloat(queryAnswer);
					if (answerVal < 0.12 || answerVal > 0.2) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"PR interval falls outside of normal expected range ( <0.12 ms or >0.2 ms).Please select if the result is abnormal or clarify.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 461) {
					if (Integer.parseInt(queryAnswer) < 70 || Integer.parseInt(queryAnswer) > 110) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"QRS duration falls outside of normal expected range ( <70 ms or >110 ms).Please select if the result is abnormal or clarify.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 22) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (questionId == 148) {
					if (Integer.parseInt(answer1) < 50 || Integer.parseInt(answer1) > 70) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"The Pk collection is supposed be 1-Hour(+/- 10 minutes) post IP administration. However  IP administration is not with in the time interval. Kinldy review and update or confirm");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 150) {
					if (Integer.parseInt(answer1) < 290 || Integer.parseInt(answer1) > 310) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"The Pk collection is supposed be 5-Hour(+/- 10 minutes) post IP administration. However  IP administration is not with in the time interval. Kinldy review and update or confirm");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 29) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (questionId == 224) {
					if (Integer.parseInt(queryAnswer) > 100) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"The Range should be 0 - 100 only, Please review and update.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				} else if (questionId == 225) {
					if (queryAnswer.equals("No")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Value should be Yes as per the protocol, Please review and update.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 31) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (questionId == 230) {
					if (!answer1.equals(answer2)) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"The recorded side of placement is not consistent with Visit 1. Please review and update or provide clarification");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 35) {
				if (questionId == 255) {
					CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
					Date date1 = getDateFormat().parse(answer1);
					Date date2 = getDateFormat().parse(answer2);
					long diff = date2.getTime() - date1.getTime();
					float dvDays = (diff / (1000 * 60 * 60 * 24));
					System.out.print("QDays" + dvDays);
					if (dvDays < 0) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"The Start Date for Adverse Event is before the Date of Informed Consent. Please reconcile.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				} else if (questionId == 262) {
					CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
					Date date1 = getDateFormat().parse(answer1);
					Date date2 = getDateFormat().parse(answer2);
					long diff = date2.getTime() - date1.getTime();
					float dvDays = (diff / (1000 * 60 * 60 * 24));
					System.out.print("QDays" + dvDays);
					if (dvDays < 0) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"End Date for Adverse Event is before the Start Date. Please review and update.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				} else if (questionId == 260) {
					CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
					if (answer1.equals("Fatal") && !answer2.equals("Grade 5 - Death")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"The outcome has been recorded as Fatal, but the corresponding severity grade does not align. Please review and update outcome and severity fields for consistency.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				} else if (questionId == 263) {
					CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
					if (!answer2.equals("Fatal") && answer1.equals("Grade 5 - Death")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"The severity grade has been recorded as Grade '5 - Death', but the corresponding outcome does not align. Please review and update outcome and severity fields for consistency.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				} else if (questionId == 265) {
					CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
					if (answer1.equals("No")) {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					} else if (answer2.equals("Grade 3 - Severe") || answer2.equals("Grade 4 - Life-Threatening")) {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					} else {
						if (answer1.equals("Yes") && (!answer2.equals("Grade 3 - Severe")
								|| !answer2.equals("Grade 4 - Life-Threatening"))) {
							createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
									"'Was the adverse event serious?' has recorded as 'Yes.' Please review and update the corresponding severity grade as per protocol/investigator's assessment");
						} else {
							updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId,
									crfSec.getVisitId(), queryAnswer);
						}
					}
				}
//				else if (questionId == 268) {
//					CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
//					Date date1 = getDateFormat().parse(answer1);
//					Date date2 = getDateFormat().parse(answer2);
//					long diff = date2.getTime() - date1.getTime();
//					float dvDays = (diff / (1000 * 60 * 60 * 24));
//					System.out.print("QDays" + dvDays);
//					if (dvDays < 0) {
//						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								"Date of Death for Adverse Event is before the Start Date. Please review and update.");
//					} else {
//						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								queryAnswer);
//					}
//				} else if (questionId == 389) {
//					CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
//					Date date1 = getDateFormat().parse(answer1);
//					Date date2 = getDateFormat().parse(answer2);
//					long diff = date2.getTime() - date1.getTime();
//					float dvDays = (diff / (1000 * 60 * 60 * 24));
//					System.out.print("QDays" + dvDays);
//					if (dvDays < 0) {
//						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								"Date of hospitalization for Adverse Event is before the Start Date. Please review and update.");
//					} else {
//						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								queryAnswer);
//					}
//				} else if (questionId == 390) {
//					CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
//					Date date1 = getDateFormat().parse(answer1);
//					Date date2 = getDateFormat().parse(answer2);
//					long diff = date2.getTime() - date1.getTime();
//					float dvDays = (diff / (1000 * 60 * 60 * 24));
//					System.out.print("QDays" + dvDays);
//					if (dvDays < 0) {
//						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								"Date of Discharge for Adverse Event is before the Start Date. Please review and update.");
//					} else {
//						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								queryAnswer);
//					}
//				}
			}
			if (sectionIdS == 59) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 533) {
					if (queryAnswer.equals("No")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Selected option does not meet protocol eligibility requirements. Please update selections or confirm eligibility");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (queryAnswer.length() > 0 && questionId == 528) {
					if (queryAnswer.equals("Yes")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Selected option does not meet protocol eligibility requirements. Please update selections or confirm eligibility.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (queryAnswer.length() > 0 && questionId == 534) {
					if (queryAnswer.contains(",")) {
						String[] dataArr = queryAnswer.split(",");
						if (dataArr.length > 2) {
							createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
									"Contraception selection does not meet protocol eligibility requirement . Please update selections or confirm eligibility.");
						} else {
							updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId,
									crfSec.getVisitId(), queryAnswer);
						}
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 60) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 535) {
					if (queryAnswer.equals("Not Confirmed")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Use of the birth control method on record for at least two complete menstrual cycles prior to initiation of IP is marked as 'Not Confirmed'. Please review and confirm. The subject is not eligible for study participation at this time. Consider rescreening after confirmation.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (queryAnswer.length() > 0 && questionId == 537) {
					if (queryAnswer.contains(",")) {
						String[] dataArr = queryAnswer.split(",");
						if (dataArr.length > 2) {
							createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
									"Contraception selection does not meet protocol  Subject is ineligible. Please update selections or confirm eligibility.");
						} else {
							updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId,
									crfSec.getVisitId(), queryAnswer);
						}
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 62) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 570) {
					if (queryAnswer.equals("Abnormal CS")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Abnormal clinical significance has been selected. Kindly confirm and document subjects eigibility as per investigator consideration or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 63) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 581) {
					if (queryAnswer.equals("Abnormal CS")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Abnormal clinical significance has been selected. Kindly confirm and document subjects eigibility as per investigator consideration or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 64) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 595) {
					if (queryAnswer.equals("Abnormal CS")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Abnormal clinical significance has been selected. Kindly confirm and document subjects eigibility as per investigator consideration or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 65) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 604) {
					if (queryAnswer.equals("Abnormal CS")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Abnormal clinical significance has been selected. Kindly confirm and document subjects eigibility as per investigator consideration or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 66) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 618) {
					if (queryAnswer.equals("Abnormal CS")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Abnormal clinical significance has been selected. Kindly confirm and document subjects eigibility as per investigator consideration or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 68) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 626) {
					if (queryAnswer.contains(",")) {
						String[] dataArr = queryAnswer.split(",");
						if (dataArr.length > 2) {
							createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
									"Contraception selection does not meet protocol (requires >=1 highly effective OR >=2 barrier methods). Subject is ineligible. Please update selections or confirm ineligibility");
						} else {
							updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId,
									crfSec.getVisitId(), queryAnswer);
						}
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 70) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (questionId == 633 || questionId == 635 || questionId == 637 || questionId == 640
						|| questionId == 642 || questionId == 644) {
					if (queryAnswer.equals("Abnormal CS")) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Abnormal clinical significance has been selected. Please confirm if this findings has been added to Adverse Events (AE) or Medical History as per as per investigator’s consideration or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 632) {
					if (Integer.parseInt(queryAnswer) < 90 || Integer.parseInt(queryAnswer) > 140) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Systolic Blood Pressure is outside the expected range (90-140 mmHg). kinldy confirm the Investigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 634) {
					if (Integer.parseInt(queryAnswer) < 60 || Integer.parseInt(queryAnswer) > 90) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Diastolic Blood Pressure is outside the expected range (60-90 mmHg). kinldy confirm the Investigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 636) {
					if (Integer.parseInt(queryAnswer) < 60 || Integer.parseInt(queryAnswer) > 100) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Heart Rate is outside the expected range (60-100 bpm). kinldy confirm theInvestigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 639) {
					if (Integer.parseInt(queryAnswer) < 8 || Integer.parseInt(queryAnswer) > 16) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Respiratory Rate is outside the expected range (8-16 breaths per minute). kindly confirm the Investigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 641) {
					if (Integer.parseInt(queryAnswer) < 88 || Integer.parseInt(queryAnswer) > 92) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Oxyzen saturation is outside the expected range (88% - 92% ). kindly confirm theInvestigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 643) {
					double answerVal = Float.parseFloat(queryAnswer);
					if (answerVal < 95.0 || answerVal > 100.0) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Result for Tempearture is outside the expected range (95.0ºF -100.0ºF).  Kindly confirm the Investigator Assessed Clinical Significance review or clarify");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 71) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
				if (queryAnswer.length() > 0 && questionId == 659) {
					String numeric = queryAnswer.replaceAll("[^0-9.]", "");
					double answerVal = Double.parseDouble(numeric);
					if (answerVal >= 30) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Wound surface area reduction (SAR) is 30% or greater. Per protocol, the subject is not eligible. Please review and confirm exclusion status.");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}
			if (sectionIdS == 73) {
				CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
//				if (questionId == 678) {
//					if (answer1
//							.equals("Life threatening (subject at immediate risk of dying from the adverse experience)")
//							&& !answer2.equals("Grade 4 - Life-Threatening")) {
//						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								"Seriousness criterion has been selected as 'Life threatening (subject at immediate risk of dying from the adverse experience),/ Please review and update the corresponding severity grade as per protocol/investigator's assessment");
//					} else if (answer1.equals("Results in death") && !answer2.equals("Grade 5 - Death")) {
//						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								"Seriousness criterion has been selected as 'Results in death,' but severity has not been updated to 'Fatal.' Please review and update accordingly");
//					} else {
//						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
//								queryAnswer);
//					}
//				}
				if (questionId == 674) {
					Date date1 = getDateFormat().parse(answer1);
					Date date2 = getDateFormat().parse(answer2);
					long diff = date1.getTime() - date2.getTime();
					float dvDays = (diff / (1000 * 60 * 60 * 24));
					System.out.print("QDays674:" + dvDays);
					if (dvDays < 0) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"SAE start date is before AE start date, Please review and update");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 698) {
					Date date1 = getDateFormat().parse(answer1);
					Date date2 = getDateFormat().parse(answer2);
					long diff = date1.getTime() - date2.getTime();
					float dvDays = (diff / (1000 * 60 * 60 * 24));
					System.out.print("QDays698:" + dvDays);
					if (dvDays < 0) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"SAE end date is before SAE start date, Please review and update");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 680) {
					Date date1 = getDateFormat().parse(answer1);
					Date date2 = getDateFormat().parse(answer2);
					long diff = date1.getTime() - date2.getTime();
					float dvDays = (diff / (1000 * 60 * 60 * 24));
					System.out.print("QDays680:" + dvDays);
					if (dvDays < 0) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"End Date of hospitalizatione is before Start Date of hospitalization, Please review and update");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 676) {
					Date date1 = getDateFormat().parse(answer1);
					Date date2 = getDateFormat().parse(answer2);
					long diff = date1.getTime() - date2.getTime();
					float dvDays = (diff / (1000 * 60 * 60 * 24));
					System.out.print("QDays676:" + dvDays);
					if (dvDays < 0) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Date site became aware of the SAE is before SAE start date, Please review and update");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
				if (questionId == 685) {
					Date date1 = getDateFormat().parse(answer1);
					Date date2 = getDateFormat().parse(answer2);
					long diff = date1.getTime() - date2.getTime();
					float dvDays = (diff / (1000 * 60 * 60 * 24));
					System.out.print("QDays685:" + dvDays);
					if (dvDays < 0) {
						createQuery(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								"Date of death is before SAE start date, Please review and update");
					} else {
						updateQueryAutoClose(crfSec.getPatientId(), questionId, sectionIdS, catId, crfSec.getVisitId(),
								queryAnswer);
					}
				}
			}

		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void createQuery(String patientId, Integer questionId, Integer sectionId, Integer categoryId,
			Integer visitId, String comments) throws IOException {
		List<QueriesEntity> querEntity = queryDAO.findByPatientVisitQuestionId(categoryId, questionId, patientId,
				"CLOSED");
		if (querEntity.size() == 0) {
			QueryModel queryDataModel = new QueryModel();
			queryDataModel.setAssignedRole("SITE");
			queryDataModel.setComments(comments);
			queryDataModel.setPatientId(patientId);
			queryDataModel.setQuestionId(questionId);
			queryDataModel.setRaisedUserId(0);
			queryDataModel.setSectionId(sectionId);
			queryDataModel.setCategoryId(categoryId);
			queryDataModel.setVisitId(visitId);
			queryService.createQuery(queryDataModel, 0);
		}
	}

	public void updateQuery(String patientId, Integer questionId, Integer sectionId, Integer categoryId,
			Integer visitId, String answer) throws IOException {
//		List<QueriesEntity> querEntity = queryDAO.findByPatientVisitQuestionIdRaised(categoryId, questionId, patientId,
//				"CLOSED", 0); // For System Raised Queries.
		List<QueriesEntity> querEntity = queryDAO.findByPatientVisitQuestionIdStatus(categoryId, questionId, patientId,
				"OPEN");
//		System.out.print("Data:" + categoryId + ":" + patientId + ":" + querEntity.size());
		if (querEntity.size() > 0) {
			QueriesEntity queryDataModel = querEntity.get(0);
			queryDataModel.setAssignedRole("SITE");
			queryDataModel.setPatientId(patientId);
			queryDataModel.setQuestionId(questionId);
			queryDataModel.setSectionId(sectionId);
			queryDataModel.setCategoryId(categoryId);
			queryDataModel.setVisitId(visitId);
			queryService.updateQuerySystem(queryDataModel, 0, answer);
		}
	}

	public void updateQueryAutoClose(String patientId, Integer questionId, Integer sectionId, Integer categoryId,
			Integer visitId, String answer) throws IOException {
		List<QueriesEntity> querEntity = queryDAO.findByPatientVisitQuestionIdRaised(categoryId, questionId, patientId,
				"CLOSED", 0);
		if (querEntity.size() > 0) {
			QueriesEntity queryDataModel = querEntity.get(0);
			queryDataModel.setAssignedRole("SITE");
			queryDataModel.setPatientId(patientId);
			queryDataModel.setQuestionId(questionId);
			queryDataModel.setSectionId(sectionId);
			queryDataModel.setCategoryId(categoryId);
			queryDataModel.setVisitId(visitId);
			queryService.updateQuerySystemAutoClose(queryDataModel, 0, answer);
		}
	}

	public void sendVisitEmailQuery(Map<String, String> valueMap) {
		Mail mail = new Mail();
		mail.setTemplateName("QUERY_ALERT");
		mail.setSubject("Cliniv - Demo Study - Patient Data Descrepency Alert!!");
		mail.setMailTo("venkat@cliniv.in");
//		mail.setMailTo("akash.k@vediclifesciences.com,Hinal.t@vediclifesciences.com");
//		mail.setMailCc("shubhangi.m@vediclifesciences.com");
		mail.setMailBcc("info@cliniv.in");
		mail.setValueMap(valueMap);
		emailService.sendMailWithFile(mail);
	}

	public void updateLogReportForm(CRFQuestionModel questionModel, String oldAnswer) {
		LogReportEntity entity = new LogReportEntity();
		QuestionsEntity questEnt = questionDAO.findByQuestionId(questionModel.getQuestionId());
		entity.setActivity("FIELD UPDATED - " + questEnt.getQuestionTitle());
		entity.setDescription("Update Value From " + oldAnswer + " - To " + questionModel.getAnswer() + " @ Reason: "
				+ questionModel.getRemarks());
		entity.setUserId(questionModel.getUserId());
		entity.setCreatedDate(Calendar.getInstance().getTime());
		entity.setTrialParticipant(questionModel.getPatientId());
		entity.setQuestionId(questionModel.getQuestionId());
		entity.setOriginalAnswer(oldAnswer);
		entity.setCategoryId(questionModel.getCategoryId());
		entity.setModifiedAnswer(questionModel.getAnswer());
		logReportDAO.persist(entity);
	}

	public List<SectionModel> findCategoryFromByPatientVisitSection(String patientId, Integer sectionId,
			Integer visitId) {
		List<SectionModel> sectionList = new ArrayList<SectionModel>();
		try {
			List<CRFSectionsEntity> entities = crfSectionDAO.findByVisitSectionAndPatient(visitId, sectionId,
					patientId);
			if (entities != null)
				for (CRFSectionsEntity e : entities) {
					SectionModel model = new SectionModel();
					model.setSectionId(e.getSectionId());
					model.setTitle(e.getTitle());
					model.setCreatedDate(formatter.format(e.getCreatedDate()));
					sectionList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

}
