package com.clinivapps.service;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.clinivapps.dao.StudyPatientsDAO;
import com.clinivapps.dao.CRFQuestionDAO;
import com.clinivapps.dao.CRFSectionDAO;
import com.clinivapps.dao.LogReportDAO;
import com.clinivapps.dao.QueryDAO;
import com.clinivapps.dao.QueryDetailsDAO;
import com.clinivapps.dao.QuestionDAO;
import com.clinivapps.dao.RoleDAO;
import com.clinivapps.dao.SectionDAO;
import com.clinivapps.dao.SiteUserDAO;
import com.clinivapps.dao.TrailSiteDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.dao.VisitDAO;
import com.clinivapps.entity.CRFQuestionsEntity;
import com.clinivapps.entity.CRFSectionsEntity;
import com.clinivapps.entity.LogReportEntity;
import com.clinivapps.entity.QueriesEntity;
import com.clinivapps.entity.QueryDetailsEntity;
import com.clinivapps.entity.QuestionsEntity;
import com.clinivapps.entity.RoleEntity;
import com.clinivapps.entity.SectionEntity;
import com.clinivapps.entity.StudyPatientsEntity;
import com.clinivapps.entity.VisitEntity;
import com.clinivapps.model.LogReportModel;
import com.clinivapps.model.QueryDetailsModel;
import com.clinivapps.model.QueryModel;

@Service("queryService")
@Transactional
public class QueryService {

	@Autowired
	TrailSiteDAO trailSiteDAO;

	@Autowired
	StudyPatientsDAO studyPatientsDAO;

	@Autowired
	UserDAO userDAO;

	@Autowired
	SiteUserDAO siteUserDAO;

	@Autowired
	QueryDAO queryDAO;

	@Autowired
	QuestionDAO questionDAO;

	@Autowired
	SectionDAO sectionDAO;

	@Autowired
	CRFSectionDAO crfSectionDAO;

	@Autowired
	QueryDetailsDAO queryDetailsDAO;

	@Autowired
	CRFQuestionDAO crfQuestionDAO;

	@Autowired
	RoleDAO roleDAO;

	@Autowired
	VisitDAO visitDAO;

	@Autowired
	LogReportDAO logReportDAO;

	@Autowired
	MasterDataService masterDataService;

	SimpleDateFormat dateYearFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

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

	public List<QueryModel> findAll() {
		List<QueryModel> models = new ArrayList<QueryModel>();
		try {
			List<QueriesEntity> queryEntities = queryDAO.findAll();
			for (QueriesEntity e : queryEntities) {
				QueryModel model = new QueryModel();
				model.setAssignedUserId(e.getAssigneduserId());
				model.setAssignedRole(e.getAssignedRole());
				model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
				model.setPatientId(e.getPatientId());
				model.setSystemPatId(studyPatientsDAO.findByPatientId(e.getPatientId()).getSystemPatId());
				model.setQueryId(e.getId());
				model.setStatus(e.getStatus());
				model.setRaisedUserId(e.getRaiseduserId());
				model.setCategoryId(e.getCategoryId());
				model.setSectionId(e.getSectionId());
				if (e.getVisitId() != 0) {
					VisitEntity visitEnt = visitDAO.findByVisitId(e.getVisitId());
					model.setVisitName(visitEnt.getTitle());
				} else {
					model.setVisitName("Additional Forms");
				}
				SectionEntity secEntity = sectionDAO.findBySectionId(e.getSectionId());
				model.setSectionName(secEntity.getTitle());
				QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
				model.setQuestionName(quesEnt.getQuestionTitle());
				models.add(model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<QueryModel> findBySiteId(Integer siteId) {
		List<QueryModel> models = new ArrayList<QueryModel>();
		try {
			List<StudyPatientsEntity> patEnts = studyPatientsDAO.findBySite(siteId);
			for (StudyPatientsEntity studyPatientsEntity : patEnts) {
				List<QueriesEntity> queryEntities = queryDAO.findByPatientId(studyPatientsEntity.getPatientId());
				for (QueriesEntity e : queryEntities) {
					QueryModel model = new QueryModel();
					model.setAssignedUserId(e.getAssigneduserId());
					model.setAssignedRole(e.getAssignedRole());
					model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
					model.setPatientId(e.getPatientId());
					model.setSystemPatId(studyPatientsEntity.getSystemPatId());
					model.setQueryId(e.getId());
					model.setStatus(e.getStatus());
					model.setRaisedUserId(e.getRaiseduserId());
					model.setCategoryId(e.getCategoryId());
					model.setSectionId(e.getSectionId());
					VisitEntity visitEnt = visitDAO.findByVisitId(e.getVisitId());
					SectionEntity secEntity = sectionDAO.findBySectionId(e.getSectionId());
					model.setSectionName(secEntity.getTitle());
					model.setVisitName(visitEnt.getTitle());
					QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
					model.setQuestionName(quesEnt.getQuestionTitle());
					models.add(model);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<QueryModel> findByPaientQuestionId(String patientId, Integer questionId) {
		List<QueryModel> models = new ArrayList<QueryModel>();
		try {
			List<QueriesEntity> queryEntities = queryDAO.findByPatientQuestionId(questionId, patientId);
			for (QueriesEntity e : queryEntities) {
				QueryModel model = new QueryModel();
				model.setAssignedUserId(e.getAssigneduserId());
				model.setAssignedRole(e.getAssignedRole());
				model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
				model.setPatientId(e.getPatientId());
				model.setSystemPatId(studyPatientsDAO.findByPatientId(e.getPatientId()).getSystemPatId());
				model.setQueryId(e.getId());
				model.setStatus(e.getStatus());
				model.setRaisedUserId(e.getRaiseduserId());
				model.setCategoryId(e.getCategoryId());
				model.setSectionId(e.getSectionId());
				VisitEntity visitEnt = visitDAO.findByVisitId(e.getVisitId());
				SectionEntity secEntity = sectionDAO.findBySectionId(e.getSectionId());
				model.setSectionName(secEntity.getTitle());
				model.setVisitName(visitEnt.getTitle());
				QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
				model.setQuestionName(quesEnt.getQuestionTitle());
				models.add(model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<QueryModel> findByPatientId(String patientId) {
		List<QueryModel> models = new ArrayList<QueryModel>();
		try {
			List<QueriesEntity> queryEntities = queryDAO.findByPatientId(patientId);
			for (QueriesEntity e : queryEntities) {
				QueryModel model = new QueryModel();
				model.setAssignedUserId(e.getAssigneduserId());
				model.setAssignedRole(e.getAssignedRole());
				model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
				model.setPatientId(e.getPatientId());
				model.setSystemPatId(studyPatientsDAO.findByPatientId(e.getPatientId()).getSystemPatId());
				model.setQueryId(e.getId());
				model.setQuestionId(e.getQuestionId());
				model.setStatus(e.getStatus());
				model.setRaisedUserId(e.getRaiseduserId());
				model.setCategoryId(e.getCategoryId());
				model.setSectionId(e.getSectionId());
				VisitEntity visitEnt = visitDAO.findByVisitId(e.getVisitId());
				SectionEntity secEntity = sectionDAO.findBySectionId(e.getSectionId());
				model.setSectionName(secEntity.getTitle());
				model.setVisitName(visitEnt.getTitle());
				QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
				model.setQuestionName(quesEnt.getQuestionTitle());
				models.add(model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<QueryModel> findByAssignedIdAndCategory(Integer assignedId, Integer categoryId) {
		List<QueryModel> models = new ArrayList<QueryModel>();
		try {
			List<QueriesEntity> queryEntities = queryDAO.findByAssignedIdAndCategory(assignedId, categoryId);
			for (QueriesEntity e : queryEntities) {
				QueryModel model = new QueryModel();
				model.setAssignedUserId(e.getAssigneduserId());
				StudyPatientsEntity studyPat = studyPatientsDAO.findByPatientId(e.getPatientId());
				model.setSystemPatId(studyPat.getSystemPatId());
				model.setAssignedRole(e.getAssignedRole());
				model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
				model.setPatientId(e.getPatientId());
				model.setQueryId(e.getId());
				model.setQuestionId(e.getQuestionId());
				model.setStatus(e.getStatus());
				model.setRaisedUserId(e.getRaiseduserId());
				model.setCategoryId(e.getCategoryId());
				model.setSectionId(e.getSectionId());
				VisitEntity visitEnt = visitDAO.findByVisitId(e.getVisitId());
				SectionEntity secEntity = sectionDAO.findBySectionId(e.getSectionId());
				model.setSectionName(secEntity.getTitle());
				model.setVisitName(visitEnt.getTitle());
				QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
				model.setQuestionName(quesEnt.getQuestionTitle());
				models.add(model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<QueryModel> findByAssignedId(Integer assignedId) {
		List<QueryModel> models = new ArrayList<QueryModel>();
		try {
			List<QueriesEntity> queryEntities = queryDAO.findByAssignedIdAndSt(assignedId);
			for (QueriesEntity e : queryEntities) {
				QueryModel model = new QueryModel();
				model.setAssignedUserId(e.getAssigneduserId());
				StudyPatientsEntity studyPat = studyPatientsDAO.findByPatientId(e.getPatientId());
				model.setSystemPatId(studyPat.getSystemPatId());
				model.setAssignedRole(e.getAssignedRole());
				model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
				model.setPatientId(e.getPatientId());
				model.setQueryId(e.getId());
				model.setQuestionId(e.getQuestionId());
				model.setStatus(e.getStatus());
				model.setRaisedUserId(e.getRaiseduserId());
				model.setCategoryId(e.getCategoryId());
				model.setSectionId(e.getSectionId());
				VisitEntity visitEnt = visitDAO.findByVisitId(e.getVisitId());
				SectionEntity secEntity = sectionDAO.findBySectionId(e.getSectionId());
				model.setSectionName(secEntity.getTitle());
				model.setVisitName(visitEnt.getTitle());
				QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
				model.setQuestionName(quesEnt.getQuestionTitle());
				models.add(model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<QueryModel> findByFilterPatientVisits(Integer visitId, Integer sectionId, Integer questionId,
			String patientId, String status, Integer assignedId) {
		List<QueryModel> models = new ArrayList<QueryModel>();
		try {
			List<QueriesEntity> queryEntities = new ArrayList<>();
			if (patientId.equals("ALL") && visitId == 0 && sectionId == 0 && questionId == 0 && status.equals("ALL")) {
				// Case 1: All filters are set to "ALL"/0
				queryEntities = queryDAO.findByAssignedIdAndSt(assignedId);
			} else if (patientId.equals("ALL") && visitId == 0 && sectionId == 0 && questionId == 0
					&& !status.equals("ALL")) {
				// Case 2: Only status is specified
				queryEntities = queryDAO.findByAssignedIdStatus(assignedId, status);
			} else if (!patientId.equals("ALL") && visitId == 0 && sectionId == 0 && questionId == 0
					&& status.equals("ALL")) {
				// Case 3: Only patientId is specified
				queryEntities = queryDAO.findByPatientIdSt(patientId);
			} else if (!patientId.equals("ALL") && visitId == 0 && sectionId == 0 && questionId == 0
					&& !status.equals("ALL")) {
				// Case 4: patientId and status specified
				queryEntities = queryDAO.findByPatientStatus(patientId, status);
			} else if (!patientId.equals("ALL") && visitId != 0 && sectionId == 0 && questionId == 0
					&& status.equals("ALL")) {
				// Case 5: patientId and visitId specified
				queryEntities = queryDAO.findByPatientIdVisitIdSt(patientId, visitId);
			} else if (!patientId.equals("ALL") && visitId != 0 && sectionId == 0 && questionId == 0
					&& !status.equals("ALL")) {
				// Case 6: patientId, visitId and status specified
				queryEntities = queryDAO.findByVisitAndPatient(visitId, patientId, status);
			} else if (!patientId.equals("ALL") && visitId != 0 && sectionId != 0 && questionId == 0
					&& status.equals("ALL")) {
				// Case 7: patientId, visitId, sectionId
				queryEntities = queryDAO.findByPatientIdVisitIdSectionIdSt(patientId, visitId, sectionId);
			} else if (!patientId.equals("ALL") && visitId != 0 && sectionId != 0 && questionId == 0
					&& !status.equals("ALL")) {
				// Case 8: patientId, visitId, sectionId, status
				queryEntities = queryDAO.findByPatientVisitSectionStatus(visitId, sectionId, patientId, status);
			} else if (!patientId.equals("ALL") && visitId != 0 && sectionId != 0 && questionId != 0
					&& status.equals("ALL")) {
				// Case 9: All filters except status
				queryEntities = queryDAO.findByPatientIdVisitIdSectionIdQuestionSt(patientId, visitId, sectionId,
						questionId);
			} else {
				// Case 10: All filters applied
				queryEntities = queryDAO.findByPatientIdVisitIdSectionIdQuestionStatus(patientId, visitId, sectionId,
						questionId, status);
			}

			for (QueriesEntity e : queryEntities) {
				QueryModel model = new QueryModel();
				model.setAssignedUserId(e.getAssigneduserId());
				model.setAssignedRole(e.getAssignedRole());
				model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
				model.setPatientId(e.getPatientId());
				StudyPatientsEntity studyPat = studyPatientsDAO.findByPatientId(e.getPatientId());
				model.setSystemPatId(studyPat.getSystemPatId());
				model.setQueryId(e.getId());
				model.setQuestionId(e.getQuestionId());
				model.setStatus(e.getStatus());
				model.setRaisedUserId(e.getRaiseduserId());
				model.setCategoryId(e.getCategoryId());
				model.setSectionId(e.getSectionId());
				VisitEntity visitEnt = visitDAO.findByVisitId(e.getVisitId());
				SectionEntity secEntity = sectionDAO.findBySectionId(e.getSectionId());
				model.setSectionName(secEntity.getTitle());
				model.setVisitName(visitEnt.getTitle());
				QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
				model.setQuestionName(quesEnt.getQuestionTitle());
				models.add(model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<QueryModel> findByAssignedIdAndStatus(Integer assignedId, String status) {
		List<QueryModel> models = new ArrayList<QueryModel>();
		try {
			List<QueriesEntity> queryEntities = queryDAO.findByAssignedIdStatus(assignedId, status);
			for (QueriesEntity e : queryEntities) {
				QueryModel model = new QueryModel();
				model.setAssignedUserId(e.getAssigneduserId());
				model.setAssignedRole(e.getAssignedRole());
				model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
				model.setPatientId(e.getPatientId());
				StudyPatientsEntity studyPat = studyPatientsDAO.findByPatientId(e.getPatientId());
				model.setSystemPatId(studyPat.getSystemPatId());
				model.setQueryId(e.getId());
				model.setQuestionId(e.getQuestionId());
				model.setStatus(e.getStatus());
				model.setRaisedUserId(e.getRaiseduserId());
				model.setCategoryId(e.getCategoryId());
				model.setSectionId(e.getSectionId());
				VisitEntity visitEnt = visitDAO.findByVisitId(e.getVisitId());
				SectionEntity secEntity = sectionDAO.findBySectionId(e.getSectionId());
				model.setSectionName(secEntity.getTitle());
				model.setVisitName(visitEnt.getTitle());
				QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
				model.setQuestionName(quesEnt.getQuestionTitle());
				models.add(model);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public List<QueryDetailsModel> findDetailsByQueryId(Integer queryId) {
		List<QueryDetailsModel> models = new ArrayList<QueryDetailsModel>();
		try {
			List<QueryDetailsEntity> queryEntities = queryDetailsDAO.findByQueryId(queryId);
			if (queryEntities != null) {
				for (QueryDetailsEntity e : queryEntities) {
					QueryDetailsModel model = new QueryDetailsModel();
					model.setCreatedDate(dateYearFormat.format(e.getCreatedDate()));
					model.setDetailId(e.getId());
					model.setQueryId(queryId);
					model.setStatus(e.getStatus());
					model.setOriginalAnswer(e.getOriginalAnswer());
					model.setModifiedAnswer(e.getModifiedAnswer());
					model.setUpdatedFrom(e.getUpdatedFrom());
					model.setComments(e.getComments());
					model.setPatientId(e.getQueryEnt().getPatientId());
					System.out.print("PattientId:" + e.getQueryEnt().getPatientId());
					StudyPatientsEntity studyPat = studyPatientsDAO.findByPatientId(e.getQueryEnt().getPatientId());
					model.setSystemPatId(studyPat.getSystemPatId());
					QuestionsEntity quesEnt = questionDAO.findByQuestionId(e.getQuestionId());
					model.setQuestionType(quesEnt.getQuestionType());
					model.setQuestionOptions(quesEnt.getOptions());
					model.setQuestionName(quesEnt.getQuestionTitle());
					model.setLength(quesEnt.getLength());
					if (e.getUpdatedUserId() == 0) {
						model.setUserName("System Generated");
					} else {
						model.setUserName(userDAO.findByUserId(e.getUpdatedUserId()).getFullName());
					}
					model.setQuestionComments(quesEnt.getQuestionComments());
					models.add(model);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return models;
	}

	public void createQuery(QueryModel queryModel, Integer roleId) throws IOException {
//		QueryModel queryModel=(QueryModel) model.asMap().get("query");
		try {
			List<QueriesEntity> queryEnt = queryDAO.findByPatientVisitQuestionIdStatus(queryModel.getCategoryId(),
					queryModel.getQuestionId(), queryModel.getPatientId(), "OPEN");

			List<QueriesEntity> queryEnt2 = queryDAO.findByPatientVisitQuestionIdStatus(queryModel.getCategoryId(),
					queryModel.getQuestionId(), queryModel.getPatientId(), "ANSWERED");
			System.out.print("Size" + queryEnt.size() + ":" + queryEnt2.size());
			if (queryEnt.size() == 0 && queryEnt2.size() == 0) {
				QueriesEntity queryEntity = new QueriesEntity();
				queryEntity.setAssignedRole(queryModel.getAssignedRole());
				if (queryModel.getAssignedRole().equals("SITE")) {
					StudyPatientsEntity patientEnt = studyPatientsDAO.findByPatientId(queryModel.getPatientId());
					queryEntity.setAssigneduserId(patientEnt.getTrailSiteId());
				}
				queryEntity.setCreatedDate(Calendar.getInstance().getTime());
				queryEntity.setPatientId(queryModel.getPatientId());
				queryEntity.setQuestionId(queryModel.getQuestionId());
				queryEntity.setRaiseduserId(queryModel.getRaisedUserId());
				queryEntity.setVisitId(queryModel.getVisitId());
				queryEntity.setStatus("OPEN");
				queryEntity.setCategoryId(queryModel.getCategoryId());
				queryEntity.setSectionId(queryModel.getSectionId());
				QueryDetailsEntity detailEnt = new QueryDetailsEntity();
				detailEnt.setCreatedDate(Calendar.getInstance().getTime());
				detailEnt.setComments(queryModel.getComments());
				detailEnt.setStatus("OPEN");
				detailEnt.setQuestionId(queryModel.getQuestionId());
				detailEnt.setUpdatedUserId(queryModel.getRaisedUserId());
				CRFQuestionsEntity crfQuestionsEntity = crfQuestionDAO.findBySectionQuestionAndCategory(
						queryModel.getPatientId(), queryModel.getQuestionId(), queryModel.getCategoryId());
				detailEnt.setOriginalAnswer(crfQuestionsEntity.getAnswer());
				if (roleId != 0) {
					RoleEntity roleEnt = roleDAO.findByRoleId(roleId);
					detailEnt.setUpdatedFrom(roleEnt.getRoleName());
				} else {
					detailEnt.setUpdatedFrom("ROLE_SYSTEM");
				}
				detailEnt.setQueryEnt(queryEntity);
				System.out.println("Data:" + detailEnt.getQueryEnt().getAssignedRole());
				queryDetailsDAO.persist(detailEnt);

				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("CREATE QUERY");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(queryModel.getRaisedUserId());
				logModel.setCategoryId(queryModel.getCategoryId().toString());
				logModel.setTrailParticipant(queryModel.getPatientId());
				logModel.setQuestionId(queryModel.getQuestionId());
				logModel.setDescription("Created query with comments " + queryModel.getComments());
				masterDataService.createLogReport(logModel);
			}
		} catch (Exception e) {
			System.out.println("Error:" + e.getLocalizedMessage());
		}
	}

	public void updateQuery(QueryDetailsModel queryModel, Integer roleId) throws IOException {
		try {
			String oldAnswer = "";
			QueryDetailsEntity queryDetailEntity = queryDetailsDAO.findByDetailId(queryModel.getDetailId());

			QueryDetailsEntity newEnt = new QueryDetailsEntity();
			newEnt.setCreatedDate(Calendar.getInstance().getTime());
			newEnt.setComments(queryModel.getComments());
			newEnt.setQuestionId(queryDetailEntity.getQuestionId());
			newEnt.setUpdatedUserId(queryModel.getUpdatedUserId());
			RoleEntity roleEnt = roleDAO.findByRoleId(roleId);
			newEnt.setUpdatedFrom(roleEnt.getRoleName());
			QueriesEntity queryEnt = queryDAO.findByQueryId(queryModel.getQueryId());
			newEnt.setQueryEnt(queryEnt);
			newEnt.setOriginalAnswer(queryDetailEntity.getOriginalAnswer());
			newEnt.setModifiedAnswer(queryModel.getModifiedAnswer());
			CRFQuestionsEntity crfQuestionEnt = crfQuestionDAO.findBySectionQuestionAndCategory(queryEnt.getPatientId(),
					queryEnt.getQuestionId(), queryEnt.getCategoryId());
			oldAnswer = crfQuestionEnt.getAnswer();
			crfQuestionEnt.setAnswer(queryModel.getModifiedAnswer());
			crfQuestionDAO.merge(crfQuestionEnt);

			queryDetailEntity.setStatus("CLOSED");
			queryDetailsDAO.merge(queryDetailEntity);

			if (queryDetailEntity.getUpdatedUserId() == 0) {
				if (queryModel.getModifiedAnswer().length() > 0) {
					if (crfQuestionEnt.getSectionId() == 1) {
						if (queryEnt.getQuestionId() == 2) {
							List<CRFQuestionsEntity> crfQuestEnts = crfQuestionDAO.findByQuestionAndPatient(5, queryEnt.getPatientId());
							if (crfQuestEnts.size() > 0) {
								if (queryModel.getModifiedAnswer().length() > 0
										&& crfQuestEnts.get(0).getAnswer().length() > 0) {
									Date date1 = getDateFormat().parse(crfQuestEnts.get(3).getAnswer());
									Date date2 = getDateFormat().parse(queryModel.getModifiedAnswer());
									long diff = date2.getTime() - date1.getTime();
									float dvDays = (diff / (1000 * 60 * 60 * 24));
									if (dvDays > 0) {
										newEnt.setStatus("OPEN");
										queryEnt.setStatus("ANSWERED");
									} else {
										newEnt.setStatus("CLOSED");
										queryEnt.setStatus("CLOSED");
									}
								}
							} else {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							}
						} else {
							newEnt.setStatus("OPEN");
							queryEnt.setStatus("ANSWERED");
						}
					}
					if (crfQuestionEnt.getSectionId() == 2) {
						if (queryEnt.getQuestionId() == 5) {
							List<CRFSectionsEntity> crfSects = crfSectionDAO
									.findByVisitSectionAndPatient(queryEnt.getVisitId(), 4, queryEnt.getPatientId());
							if (crfSects.size() > 0) {
								List<CRFQuestionsEntity> crfQuestEnts = crfQuestionDAO
										.findByCategoryId(crfSects.get(0).getSectionId());
								if (queryModel.getModifiedAnswer().length() > 0
										&& crfQuestEnts.get(3).getAnswer().length() > 0) {
									Date date1 = getDateFormat().parse(crfQuestEnts.get(3).getAnswer());
									Date date2 = getDateFormat().parse(queryModel.getModifiedAnswer());
									long diff = date1.getTime() - date2.getTime();
									float dvDays = (diff / (1000 * 60 * 60 * 24));
									if (dvDays > 0) {
										newEnt.setStatus("OPEN");
										queryEnt.setStatus("ANSWERED");
									} else {
										newEnt.setStatus("CLOSED");
										queryEnt.setStatus("CLOSED");
									}
								}
							} else {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							}
						} else {
							newEnt.setStatus("OPEN");
							queryEnt.setStatus("ANSWERED");
						}
					}
					if (crfQuestionEnt.getSectionId() == 4) {
						if (queryEnt.getQuestionId() == 480) {
							List<CRFSectionsEntity> crfSects = crfSectionDAO
									.findByVisitSectionAndPatient(queryEnt.getVisitId(), 4, queryEnt.getPatientId());
							if (crfSects.size() > 0) {
								List<CRFQuestionsEntity> crfQuestEnts = crfQuestionDAO
										.findByCategoryId(crfSects.get(0).getSectionId());
								if (queryModel.getModifiedAnswer().length() > 0
										&& crfQuestEnts.get(3).getAnswer().length() > 0) {
									Date date1 = getDateFormat().parse(crfQuestEnts.get(3).getAnswer());
									Date date2 = getDateFormat().parse(queryModel.getModifiedAnswer());
									long diff = date1.getTime() - date2.getTime();
									float dvDays = (diff / (1000 * 60 * 60 * 24));
									if (dvDays > 0) {
										newEnt.setStatus("OPEN");
										queryEnt.setStatus("ANSWERED");
									} else {
										newEnt.setStatus("CLOSED");
										queryEnt.setStatus("CLOSED");
									}
								}
							} else {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							}
						} else {
							newEnt.setStatus("OPEN");
							queryEnt.setStatus("ANSWERED");
						}
					}
					if (crfQuestionEnt.getSectionId() == 10) {
						if (queryEnt.getQuestionId() == 480) {
							List<CRFSectionsEntity> crfSects = crfSectionDAO.findByVisitSectionAndPatient(
									queryEnt.getVisitId(), crfQuestionEnt.getSectionId(), queryEnt.getPatientId());
							if (crfSects.size() > 0) {
								List<CRFQuestionsEntity> crfQuestEnts = crfQuestionDAO
										.findByCategoryId(crfSects.get(0).getSectionId());
								if (queryModel.getModifiedAnswer().length() > 0
										&& crfQuestEnts.get(1).getAnswer().length() > 0) {
									Date date1 = getDateFormat().parse(crfQuestEnts.get(1).getAnswer());
									Date date2 = getDateFormat().parse(queryModel.getModifiedAnswer());
									long diff = date1.getTime() - date2.getTime();
									float dvDays = (diff / (1000 * 60 * 60 * 24));
									if (dvDays > 0) {
										newEnt.setStatus("OPEN");
										queryEnt.setStatus("ANSWERED");
									} else {
										newEnt.setStatus("CLOSED");
										queryEnt.setStatus("CLOSED");
									}
								}
							} else {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							}
						} else {
							newEnt.setStatus("OPEN");
							queryEnt.setStatus("ANSWERED");
						}
					}
//					if (crfQuestionEnt.getSectionId() == 1) {
//						if (crfQuestionEnt.getQuestionId() == 4) {
//							if (queryModel.getModifiedAnswer().equals("Yes")) {
//								newEnt.setStatus("OPEN");
//								queryEnt.setStatus("ANSWERED");
//							} else {
//								newEnt.setStatus("CLOSED");
//								queryEnt.setStatus("CLOSED");
//							}
//						}
//					}
//					else if (crfQuestionEnt.getSectionId() == 19) {
//						if (crfQuestionEnt.getQuestionId() == 133) {
//							double val = Double.parseDouble(queryModel.getModifiedAnswer());
//							if (val < 4 || val > 15) {
//								newEnt.setStatus("OPEN");
//								queryEnt.setStatus("ANSWERED");
//							} else {
//								newEnt.setStatus("CLOSED");
//								queryEnt.setStatus("CLOSED");
//							}
//						}
//						if (crfQuestionEnt.getQuestionId() == 136) {
//							double val = Double.parseDouble(queryModel.getModifiedAnswer());
//							if (val < 0.2 || val > 15.0) {
//								newEnt.setStatus("OPEN");
//								queryEnt.setStatus("ANSWERED");
//							} else {
//								newEnt.setStatus("CLOSED");
//								queryEnt.setStatus("CLOSED");
//							}
//						}
//					}
//					else if (crfQuestionEnt.getSectionId() == 2) {
//						CRFSectionsEntity crfSec = crfSectionDAO.findByCategoryId(catId);
//						Date date1 = getDateFormat().parse(answer1);
//						Date date2 = getDateFormat().parse(answer2);
//						long diff = date1.getTime() - date2.getTime();
//						float dvDays = (diff / (1000 * 60 * 60 * 24));
//						System.out.print("QDays" + dvDays);
//						if (dvDays < 0) {
//							newEnt.setStatus("OPEN");
//							queryEnt.setStatus("ANSWERED");
//						} else {
//							newEnt.setStatus("CLOSED");
//							queryEnt.setStatus("CLOSED");
//						}
//					}
					if (crfQuestionEnt.getSectionId() == 6) {
						if (Integer.parseInt(queryModel.getModifiedAnswer()) < 18
								|| Integer.parseInt(queryModel.getModifiedAnswer()) > 75) {
							newEnt.setStatus("OPEN");
							queryEnt.setStatus("ANSWERED");
						} else {
							newEnt.setStatus("CLOSED");
							queryEnt.setStatus("CLOSED");
						}
					} else if (crfQuestionEnt.getSectionId() == 11) {
						if (crfQuestionEnt.getQuestionId() == 350) {
							if (Integer.parseInt(queryModel.getModifiedAnswer()) < 90
									|| Integer.parseInt(queryModel.getModifiedAnswer()) > 160) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						if (crfQuestionEnt.getQuestionId() == 353) {
							if (Integer.parseInt(queryModel.getModifiedAnswer()) < 60
									|| Integer.parseInt(queryModel.getModifiedAnswer()) > 90) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						if (crfQuestionEnt.getQuestionId() == 356) {
							if (Integer.parseInt(queryModel.getModifiedAnswer()) < 60
									|| Integer.parseInt(queryModel.getModifiedAnswer()) > 100) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						if (crfQuestionEnt.getQuestionId() == 359) {
							if (Integer.parseInt(queryModel.getModifiedAnswer()) < 8
									|| Integer.parseInt(queryModel.getModifiedAnswer()) > 16) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						if (crfQuestionEnt.getQuestionId() == 362) {
							if (Integer.parseInt(queryModel.getModifiedAnswer()) < 88
									|| Integer.parseInt(queryModel.getModifiedAnswer()) > 92) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						if (crfQuestionEnt.getQuestionId() == 365) {
							double answerVal = Float.parseFloat(queryModel.getModifiedAnswer());
							if (answerVal < 95.5 || answerVal > 100.0) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
					}
//					else if (crfQuestionEnt.getSectionId() == 14) {
//						if (Integer.parseInt(queryModel.getModifiedAnswer()) > 10) {
//							newEnt.setStatus("OPEN");
//							queryEnt.setStatus("ANSWERED");
//						} else {
//							newEnt.setStatus("CLOSED");
//							queryEnt.setStatus("CLOSED");
//						}
//					} 
					else if (crfQuestionEnt.getSectionId() == 13) {
						if (queryModel.getModifiedAnswer().equals("Unclear or indeterminate UPT")) {
							newEnt.setStatus("OPEN");
							queryEnt.setStatus("ANSWERED");
						} else {
							newEnt.setStatus("CLOSED");
							queryEnt.setStatus("CLOSED");
						}
					} else if (crfQuestionEnt.getSectionId() == 16) {
						if (Integer.parseInt(queryModel.getModifiedAnswer()) > 100) {
							newEnt.setStatus("OPEN");
							queryEnt.setStatus("ANSWERED");
						} else {
							newEnt.setStatus("CLOSED");
							queryEnt.setStatus("CLOSED");
						}
					} else if (crfQuestionEnt.getQuestionId() == 119 || crfQuestionEnt.getQuestionId() == 660) {
						if (Integer.parseInt(queryModel.getModifiedAnswer()) > 100) {
							newEnt.setStatus("OPEN");
							queryEnt.setStatus("ANSWERED");
						} else {
							newEnt.setStatus("CLOSED");
							queryEnt.setStatus("CLOSED");
						}
					} else if (crfQuestionEnt.getSectionId() == 21) {
						if (crfQuestionEnt.getQuestionId() == 455) {
							if (Integer.parseInt(queryModel.getModifiedAnswer()) < 60
									|| Integer.parseInt(queryModel.getModifiedAnswer()) > 100) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						if (crfQuestionEnt.getQuestionId() == 458) {
							if (Integer.parseInt(queryModel.getModifiedAnswer()) < 120
									|| Integer.parseInt(queryModel.getModifiedAnswer()) > 200) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						if (crfQuestionEnt.getQuestionId() == 461) {
							if (Integer.parseInt(queryModel.getModifiedAnswer()) < 70
									|| Integer.parseInt(queryModel.getModifiedAnswer()) > 100) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
					} else if (crfQuestionEnt.getSectionId() == 22) {
						if (crfQuestionEnt.getQuestionId() == 148) {
							List<CRFSectionsEntity> crfSects = crfSectionDAO
									.findByVisitSectionAndPatient(queryEnt.getVisitId(), 27, queryEnt.getPatientId());
							if (crfSects.size() > 0) {
								List<CRFQuestionsEntity> crfquests = crfQuestionDAO
										.findByCategoryId(crfSects.get(0).getSectionId());
								if (crfquests.get(5).getAnswer().length() > 0) {
									SimpleDateFormat format = new SimpleDateFormat("HH:mm");
									try {
										Date date1 = format.parse(queryModel.getModifiedAnswer());
										Date date2 = format.parse(crfquests.get(5).getAnswer());
										long diffMs = date2.getTime() - date1.getTime();
										long diffMinutes = (diffMs / 1000) / 60;
										long hours = diffMinutes / 60;
										System.out.print("Hours:" + hours);
										if (hours < 1) {
											newEnt.setStatus("OPEN");
											queryEnt.setStatus("ANSWERED");
										} else {
											newEnt.setStatus("CLOSED");
											queryEnt.setStatus("CLOSED");
										}
									} catch (ParseException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}

								}
							}
						}
						if (crfQuestionEnt.getQuestionId() == 150) {
							List<CRFSectionsEntity> crfSects = crfSectionDAO
									.findByVisitSectionAndPatient(queryEnt.getVisitId(), 27, queryEnt.getPatientId());
							if (crfSects.size() > 0) {
								List<CRFQuestionsEntity> crfquests = crfQuestionDAO
										.findByCategoryId(crfSects.get(0).getSectionId());
								if (crfquests.get(5).getAnswer().length() > 0) {
									SimpleDateFormat format = new SimpleDateFormat("HH:mm");
									try {
										Date date1 = format.parse(queryModel.getModifiedAnswer());
										Date date2 = format.parse(crfquests.get(5).getAnswer());
										long diffMs = date2.getTime() - date1.getTime();
										long diffMinutes = (diffMs / 1000) / 60;
										long hours = diffMinutes / 60;
										System.out.print("Hours:" + hours);
										if (hours < 5) {
											newEnt.setStatus("OPEN");
											queryEnt.setStatus("ANSWERED");
										} else {
											newEnt.setStatus("CLOSED");
											queryEnt.setStatus("CLOSED");
										}
									} catch (ParseException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}

								}
							}
						}
					} else if (crfQuestionEnt.getSectionId() == 29) {
						if (crfQuestionEnt.getQuestionId() == 224) {
							if (Integer.parseInt(queryModel.getModifiedAnswer()) > 100) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						} else if (crfQuestionEnt.getQuestionId() == 225) {
							if (queryModel.getModifiedAnswer().equals("No")) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
					} else if (crfQuestionEnt.getSectionId() == 59) {
						if (crfQuestionEnt.getQuestionId() == 533) {
							if (queryModel.getModifiedAnswer().equals("No")) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						if (crfQuestionEnt.getQuestionId() == 534) {
							if (queryModel.getModifiedAnswer().contains(",")) {
								String[] dataArr = queryModel.getModifiedAnswer().split(",");
								if (dataArr.length > 2) {
									newEnt.setStatus("OPEN");
									queryEnt.setStatus("ANSWERED");
								} else {
									newEnt.setStatus("CLOSED");
									queryEnt.setStatus("CLOSED");
								}
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
					} else if (crfQuestionEnt.getSectionId() == 60) {
						if (crfQuestionEnt.getQuestionId() == 535) {
							if (queryModel.getModifiedAnswer().equals("Not Confirmed")) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						if (crfQuestionEnt.getQuestionId() == 537) {
							if (queryModel.getModifiedAnswer().contains(",")) {
								String[] dataArr = queryModel.getModifiedAnswer().split(",");
								if (dataArr.length > 2) {
									newEnt.setStatus("OPEN");
									queryEnt.setStatus("ANSWERED");
								} else {
									newEnt.setStatus("CLOSED");
									queryEnt.setStatus("CLOSED");
								}
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
					} else if (crfQuestionEnt.getSectionId() == 68) {
						if (crfQuestionEnt.getQuestionId() == 626) {
							if (queryModel.getModifiedAnswer().contains(",")) {
								String[] dataArr = queryModel.getModifiedAnswer().split(",");
								if (dataArr.length > 2) {
									newEnt.setStatus("OPEN");
									queryEnt.setStatus("ANSWERED");
								} else {
									newEnt.setStatus("CLOSED");
									queryEnt.setStatus("CLOSED");
								}
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
					}
					else if (crfQuestionEnt.getSectionId() == 70) {
						if (crfQuestionEnt.getQuestionId() == 633 || crfQuestionEnt.getQuestionId() == 635 
								|| crfQuestionEnt.getQuestionId() == 637 || crfQuestionEnt.getQuestionId() == 640 
								|| crfQuestionEnt.getQuestionId() == 642 || crfQuestionEnt.getQuestionId() == 644) {
							if (queryModel.getModifiedAnswer().equals("Abnormal CS")) {
								newEnt.setStatus("OPEN");
								queryEnt.setStatus("ANSWERED");
							} else {
								newEnt.setStatus("CLOSED");
								queryEnt.setStatus("CLOSED");
							}
						}
						else {
							newEnt.setStatus("OPEN");
							queryEnt.setStatus("ANSWERED");
						}
					}
//					if (crfQuestionEnt.getSectionId() == 19) {
//						if (crfQuestionEnt.getQuestionId() == 133) {
//							double val = Double.parseDouble(queryModel.getModifiedAnswer());
//							if (val < 4 || val > 15) {
//								newEnt.setStatus("OPEN");
//								queryEnt.setStatus("ANSWERED");
//							} else {
//								newEnt.setStatus("CLOSED");
//								queryEnt.setStatus("CLOSED");
//							}
//						}
//						if (crfQuestionEnt.getQuestionId() == 136) {
//							double val = Double.parseDouble(queryModel.getModifiedAnswer());
//							if (val < 0.2 || val > 15.0) {
//								newEnt.setStatus("OPEN");
//								queryEnt.setStatus("ANSWERED");
//							} else {
//								newEnt.setStatus("CLOSED");
//								queryEnt.setStatus("CLOSED");
//							}
//						}
//					}
				} else {
					newEnt.setStatus("OPEN");
					queryEnt.setStatus("ANSWERED");
				}
			} else {
				newEnt.setStatus("OPEN");
				queryEnt.setStatus("ANSWERED");
			}
			queryDetailsDAO.persist(newEnt);
			queryDAO.merge(queryEnt);

			QuestionsEntity questionEnt = questionDAO.findByQuestionId(queryEnt.getQuestionId());
			LogReportEntity entity = new LogReportEntity();
			entity.setActivity("FIELD UPDATED - " + questionEnt.getQuestionTitle());
			entity.setDescription("Update Value From " + oldAnswer + " - To " + queryModel.getModifiedAnswer());
			entity.setUserId(queryModel.getUpdatedUserId());
			entity.setCategoryId(crfQuestionEnt.getCategoryId());
			entity.setCreatedDate(Calendar.getInstance().getTime());
			entity.setTrialParticipant(queryEnt.getPatientId());
			entity.setQuestionId(queryEnt.getQuestionId());
			entity.setOriginalAnswer(oldAnswer);
			entity.setModifiedAnswer(queryModel.getModifiedAnswer());
			logReportDAO.persist(entity);

			LogReportEntity entity2 = new LogReportEntity();
			entity2.setActivity("QUERY STATUS UPDATED- " + questionEnt.getQuestionTitle());
			entity2.setDescription("Update query status: " + queryEnt.getStatus());
			entity2.setUserId(queryModel.getUpdatedUserId());
			entity2.setCategoryId(crfQuestionEnt.getCategoryId());
			entity2.setCreatedDate(Calendar.getInstance().getTime());
			entity2.setTrialParticipant(queryEnt.getPatientId());
			entity2.setQuestionId(queryEnt.getQuestionId());
			entity2.setOriginalAnswer(oldAnswer);
			entity2.setModifiedAnswer(queryModel.getModifiedAnswer());
			logReportDAO.persist(entity2);

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void updateQueryStatus(QueryDetailsModel queryModel, Integer roleId, String status, Integer userId)
			throws IOException {
		try {
			QueryDetailsEntity queryDetailEntity = queryDetailsDAO.findByDetailId(queryModel.getDetailId());
			QueriesEntity queryEnt = queryDAO.findByQueryId(queryModel.getQueryId());

			// New Query If Status is OPEN
			QueryDetailsEntity newEnt = new QueryDetailsEntity();
			newEnt.setCreatedDate(Calendar.getInstance().getTime());
			newEnt.setComments("Query Not Closed!");
			newEnt.setQuestionId(queryDetailEntity.getQuestionId());
			newEnt.setUpdatedUserId(userId);
			RoleEntity roleEnt = roleDAO.findByRoleId(roleId);
			newEnt.setUpdatedFrom(roleEnt.getRoleName());
			newEnt.setQueryEnt(queryEnt);
			newEnt.setOriginalAnswer(queryDetailEntity.getModifiedAnswer());

			if (!status.equals("CLOSED")) {
				queryEnt.setStatus("REQUERY");
				queryDAO.merge(queryEnt);
				newEnt.setStatus("OPEN");
				queryDetailsDAO.persist(newEnt);
				queryDetailEntity.setStatus("CLOSED");
				queryDetailEntity.setComments("New Query Raised");
				queryDetailsDAO.merge(queryDetailEntity);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("UPDATED QUERY STATUS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(queryEnt.getPatientId());
				logModel.setQuestionId(queryEnt.getQuestionId());
				logModel.setCategoryId(String.valueOf(queryEnt.getCategoryId()));
				logModel.setDescription("Updated query status as " + queryEnt.getStatus() + " with "
						+ queryModel.getComments() + " QID: " + queryModel.getQueryId());
				masterDataService.createLogReport(logModel);
			} else {
				queryDetailEntity.setStatus(status);
				queryDetailEntity.setComments(queryModel.getComments());
				queryDetailsDAO.merge(queryDetailEntity);
				queryEnt.setStatus("CLOSED");
				queryDAO.merge(queryEnt);
				LogReportModel logModel = new LogReportModel();
				logModel.setActivity("UPDATED QUERY STATUS");
				logModel.setCreatedDate(Calendar.getInstance().getTime());
				logModel.setUserId(userId);
				logModel.setTrailParticipant(queryEnt.getPatientId());
				logModel.setQuestionId(queryEnt.getQuestionId());
				logModel.setCategoryId(String.valueOf(queryEnt.getCategoryId()));
				logModel.setDescription("Updated query status as " + queryEnt.getStatus() + " with "
						+ queryModel.getComments() + " QID: " + queryModel.getQueryId());
				masterDataService.createLogReport(logModel);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void updateQuerySystem(QueriesEntity queryModel, Integer roleId, String modifiedAnswer) throws IOException {
		try {
			String oldAnswer = "";
			QueryDetailsEntity queryDetailEntity = queryDetailsDAO.findByQueryId(queryModel.getId()).get(0);
			QueryDetailsEntity newEnt = new QueryDetailsEntity();
			newEnt.setCreatedDate(Calendar.getInstance().getTime());
			newEnt.setComments("Updated Reponse");
			newEnt.setQuestionId(queryDetailEntity.getQuestionId());
			newEnt.setUpdatedUserId(0);
			
			newEnt.setUpdatedFrom("ROLE_SYSTEM");
			newEnt.setQueryEnt(queryModel);
			newEnt.setOriginalAnswer(queryDetailEntity.getOriginalAnswer());
			newEnt.setModifiedAnswer(modifiedAnswer);
			CRFQuestionsEntity crfQuestionEnt = crfQuestionDAO.findBySectionQuestionAndCategory(
					queryModel.getPatientId(), queryModel.getQuestionId(), queryModel.getCategoryId());
			oldAnswer = crfQuestionEnt.getAnswer();
			crfQuestionEnt.setAnswer(modifiedAnswer);
			crfQuestionDAO.merge(crfQuestionEnt);

			queryDetailEntity.setStatus("CLOSED");
			queryDetailsDAO.merge(queryDetailEntity);

			// Auto Closing
//			newEnt.setStatus("CLOSED");
//			queryDetailsDAO.persist(newEnt);

//			queryModel.setStatus("CLOSED");
//			queryDAO.merge(queryModel);

			newEnt.setStatus("OPEN");
			queryDetailsDAO.persist(newEnt);

			queryModel.setStatus("ANSWERED");
			queryDAO.merge(queryModel);

			QuestionsEntity questionEnt = questionDAO.findByQuestionId(queryModel.getQuestionId());
			LogReportEntity entity2 = new LogReportEntity();
			entity2.setActivity("QUERY STATUS UPDATED- " + questionEnt.getQuestionTitle());
			entity2.setDescription("Update query status: " + queryModel.getStatus());
			entity2.setUserId(0);
			entity2.setCategoryId(crfQuestionEnt.getCategoryId());
			entity2.setCreatedDate(Calendar.getInstance().getTime());
			entity2.setTrialParticipant(queryModel.getPatientId());
			entity2.setQuestionId(queryModel.getQuestionId());
			entity2.setOriginalAnswer(oldAnswer);
			entity2.setModifiedAnswer(modifiedAnswer);
			logReportDAO.persist(entity2);

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void updateQuerySystemAutoClose(QueriesEntity queryModel, Integer roleId, String modifiedAnswer)
			throws IOException {
		try {
			String oldAnswer = "";
			QueryDetailsEntity queryDetailEntity = queryDetailsDAO.findByQueryId(queryModel.getId()).get(0);
			QueryDetailsEntity newEnt = new QueryDetailsEntity();
			newEnt.setCreatedDate(Calendar.getInstance().getTime());
			newEnt.setComments("Updated Reponse");
			newEnt.setQuestionId(queryDetailEntity.getQuestionId());
			newEnt.setUpdatedUserId(0);
//			RoleEntity roleEnt = roleDAO.findByRoleId(roleId);
			newEnt.setUpdatedFrom("ROLE_SYSTEM");
			newEnt.setQueryEnt(queryModel);
			newEnt.setOriginalAnswer(queryDetailEntity.getOriginalAnswer());
			newEnt.setModifiedAnswer(modifiedAnswer);
			CRFQuestionsEntity crfQuestionEnt = crfQuestionDAO.findBySectionQuestionAndCategory(
					queryModel.getPatientId(), queryModel.getQuestionId(), queryModel.getCategoryId());
			oldAnswer = crfQuestionEnt.getAnswer();
			crfQuestionEnt.setAnswer(modifiedAnswer);
			crfQuestionDAO.merge(crfQuestionEnt);

			queryDetailEntity.setStatus("CLOSED");
			queryDetailsDAO.merge(queryDetailEntity);

			newEnt.setStatus("CLOSED");
			queryDetailsDAO.persist(newEnt);
//			
			queryModel.setStatus("CLOSED");
			queryDAO.merge(queryModel);

			QuestionsEntity questionEnt = questionDAO.findByQuestionId(queryModel.getQuestionId());
			LogReportEntity entity2 = new LogReportEntity();
			entity2.setActivity("QUERY STATUS UPDATED- " + questionEnt.getQuestionTitle());
			entity2.setDescription("Update query status: " + queryModel.getStatus());
			entity2.setUserId(0);
			entity2.setCategoryId(crfQuestionEnt.getCategoryId());
			entity2.setCreatedDate(Calendar.getInstance().getTime());
			entity2.setTrialParticipant(queryModel.getPatientId());
			entity2.setQuestionId(queryModel.getQuestionId());
			entity2.setOriginalAnswer(oldAnswer);
			entity2.setModifiedAnswer(modifiedAnswer);
			logReportDAO.persist(entity2);

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void deleteQueryStatus(Integer queryId, String comments, Integer userId) throws IOException {
		try {
			QueriesEntity queryEnt = queryDAO.findByQueryId(queryId);
			queryEnt.setComments(comments);
			queryEnt.setStatus("CANCELLED");
			queryDAO.merge(queryEnt);
			List<QueryDetailsEntity> queryDetails = queryDetailsDAO.findByQueryId(queryId);
			for (QueryDetailsEntity queryDetailsEntity : queryDetails) {
				queryDetailsEntity.setStatus("CANCELLED");
				queryDetailsDAO.merge(queryDetailsEntity);
			}
			LogReportModel logModel = new LogReportModel();
			logModel.setActivity("DELETE Query");
			logModel.setCreatedDate(Calendar.getInstance().getTime());
			logModel.setUserId(userId);
			logModel.setTrailParticipant(queryEnt.getPatientId());
			logModel.setCategoryId(queryEnt.getCategoryId().toString());
			logModel.setQuestionId(queryEnt.getQuestionId());
			logModel.setDescription(
					"Updated Query Status as Deleted for Query Id:" + queryId + " With comments " + comments);
			masterDataService.createLogReport(logModel);
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
