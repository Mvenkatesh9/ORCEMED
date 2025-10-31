package com.clinivapps.service;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import com.clinivapps.dao.StudyDAO;
import com.clinivapps.dao.StudyPatientsDAO;
import com.clinivapps.dao.CRFQuestionDAO;
import com.clinivapps.dao.CRFSectionDAO;
import com.clinivapps.dao.QuestionDAO;
import com.clinivapps.dao.SectionDAO;
import com.clinivapps.entity.CRFQuestionsEntity;
import com.clinivapps.entity.CRFSectionsEntity;
import com.clinivapps.entity.QuestionsEntity;
import com.clinivapps.entity.StudyPatientsEntity;
import com.clinivapps.model.QuestionModel;

@Service("questionService")
@Transactional
public class QuestionService {

	@Autowired
	SectionDAO sectionDAO;

	@Autowired
	QuestionDAO questionDAO;

	@Autowired
	StudyDAO studyDAO;

	@Autowired
	CRFQuestionDAO crfQuestionDAO;

	@Autowired
	CRFSectionDAO crfSectionDAO;

	@Autowired
	SectionService sectionService;
	
	@Autowired
	StudyPatientsDAO patDAO;

	DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	DateFormat dmyformatter = new SimpleDateFormat("yyyy-MM-dd");

	public List<QuestionModel> findAll() {
		List<QuestionModel> sectionList = new ArrayList<QuestionModel>();
		try {
			List<QuestionsEntity> entities = questionDAO.findAll();
			if (entities != null)
				for (QuestionsEntity e : entities) {
					QuestionModel model = new QuestionModel();
					model.setSectionId(e.getSectionId());
					model.setQuestionId(e.getQuestionId());
					model.setQuestionTitle(e.getQuestionTitle());
					model.setQuestionComments(e.getQuestionComments());
					model.setQuestionType(e.getQuestionType());
					model.setOptions(e.getOptions());
					model.setLength(e.getLength());
					model.setSectionId(e.getSectionId());
					model.setVisibility(e.getVisibility());
					model.setVisibleOptions(e.getVisibleOptions());
					model.setRequiredOptions(e.getReqOptions());
					model.setPosition(e.getPosition());
					model.setHeaderTitle("");
					if (!e.getHeaderTitle().equals("TITLE")) {
						model.setHeaderTitle(e.getHeaderTitle());
					}
					model.setHeader(e.getHeader());
					model.setSdtm(e.getSdtm());
					model.setCreatedDate(formatter.format(e.getCreatedDate()));
					sectionList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sectionList;
	}

	public List<QuestionModel> findBySectionAndPatientId(Integer sectionId, Integer visitId, String patientId) {
		List<QuestionModel> questionList = new ArrayList<QuestionModel>();
		try {
			List<QuestionsEntity> entities = questionDAO.findBySectionId(sectionId);
			String answer444 = "";
			String answer154 = "";
			String answer155 = "";
			if (entities != null)
				for (QuestionsEntity e : entities) {
					QuestionModel model = new QuestionModel();
					model.setSectionId(e.getSectionId());
					model.setQuestionId(e.getQuestionId());
					model.setQuestionTitle(e.getQuestionTitle());
					model.setQuestionComments(e.getQuestionComments());
					model.setQuestionType(e.getQuestionType());
					model.setOptions(e.getOptions());
					model.setLength(e.getLength());
					model.setRequired(e.getRequired());
					model.setSectionId(e.getSectionId());
					model.setVisibility(e.getVisibility());
					model.setVisibleOptions(e.getVisibleOptions());
					model.setHeaderTitle("");
					model.setRequiredOptions(e.getReqOptions());
					model.setHeader(e.getHeader());
					model.setSdtm(e.getSdtm());
					model.setPosition(e.getPosition());
					model.setNoteText(e.getNoteText());
					model.setAnswer("");
					BeanUtils.copyProperties(e, model);
					if (!e.getHeaderTitle().equals("TITLE")) {
						model.setHeaderTitle(e.getHeaderTitle());
					}
					model.setCreatedDate(formatter.format(e.getCreatedDate()));
					model.setAnswer("");
					if (e.getSectionId() == 23) {
						List<CRFQuestionsEntity> crfQuests = crfQuestionDAO.findByQuestionAndPatient(444, patientId);
						if (crfQuests.size() > 0) {
							if (crfQuests.get(0).getAnswer() != null) {
								answer444 = crfQuests.get(0).getAnswer();
							}
						}
						List<CRFSectionsEntity> crfSect = crfSectionDAO.findByVisitSectionAndPatient(1, 25, patientId);
						if (crfSect.size() > 0) {
							List<CRFQuestionsEntity> crfQuests2 = crfQuestionDAO.findByCategoryId(crfSect.get(0).getSectionId());
							if (crfQuests2.size() > 0) {
								if (crfQuests2.get(2).getAnswer() != null) {
									answer154 = crfQuests2.get(2).getAnswer();
								}
							}
						}
//						List<CRFSectionsEntity> crfSectN = crfSectionDAO.findByVisitSectionAndPatient(visitId, 1, patientId);
//						if (crfSectN.size() > 0) {
//							List<CRFQuestionsEntity> crfQuests2 = crfQuestionDAO.findByCategoryId(crfSectN.get(0).getSectionId());
//							if (crfQuests2.size() > 0) {
//								if (crfQuests2.get(1).getAnswer() != null) {
//									answer155 = crfQuests2.get(1).getAnswer();
//								}
//							}
//						}
						if (e.getQuestionId() == 153) {
							model.setAnswer(answer444);
						}
						if (e.getQuestionId() == 154) {
							model.setAnswer(answer154);
						}
						if (e.getQuestionId() == 155) {
							StudyPatientsEntity patEnt = patDAO.findByPatientId(patientId);
							Calendar calendar = Calendar.getInstance();
					        calendar.setTime(patEnt.getRegisteredDate());	
					        calendar.add(Calendar.DATE, 10); // add 7 days
					        Date newDate = calendar.getTime();
							answer155 = dmyformatter.format(newDate);
							model.setAnswer(answer155);
						}
					}
					if (e.getSectionId() == 41) {
						List<CRFQuestionsEntity> crfQuests = crfQuestionDAO.findByQuestionAndPatient(444, patientId);
						if (crfQuests.size() > 0) {
							if (crfQuests.get(0).getAnswer() != null) {
								answer444 = crfQuests.get(0).getAnswer();
							}
						}
						if (e.getQuestionId() == 186) {
							model.setSupportAns(answer444);
						}
					}
					if (e.getSectionId() == 42) {
						List<CRFQuestionsEntity> crfQuests = crfQuestionDAO.findByQuestionAndPatient(444, patientId);
						if (crfQuests.size() > 0) {
							if (crfQuests.get(0).getAnswer() != null) {
								answer444 = crfQuests.get(0).getAnswer();
							}
						}
						if (e.getQuestionId() == 348) {
							model.setSupportAns(answer444);
						}
					}
					questionList.add(model);
				}
		} catch (

		Exception e) {
			e.printStackTrace();
		}
		return questionList;
	}

	public List<QuestionModel> findBySectionId(Integer sectionId) {
		List<QuestionModel> questionList = new ArrayList<QuestionModel>();
		try {
			List<QuestionsEntity> entities = questionDAO.findBySectionId(sectionId);
			if (entities != null)
				for (QuestionsEntity e : entities) {
					QuestionModel model = new QuestionModel();
					model.setSectionId(e.getSectionId());
					model.setQuestionId(e.getQuestionId());
					model.setQuestionTitle(e.getQuestionTitle());
					model.setQuestionComments(e.getQuestionComments());
					model.setQuestionType(e.getQuestionType());
					model.setOptions(e.getOptions());
					model.setLength(e.getLength());
					model.setRequired(e.getRequired());
					model.setSectionId(e.getSectionId());
					model.setVisibility(e.getVisibility());
					model.setVisibleOptions(e.getVisibleOptions());
					model.setRequiredOptions(e.getReqOptions());
					model.setHeader(e.getHeader());
					model.setSdtm(e.getSdtm());
					model.setPosition(e.getPosition());
					BeanUtils.copyProperties(e, model);
					model.setHeaderTitle("");
					if (!e.getHeaderTitle().equals("TITLE")) {
						model.setHeaderTitle(e.getHeaderTitle());
					}
					model.setCreatedDate(formatter.format(e.getCreatedDate()));
					questionList.add(model);
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return questionList;
	}

	public QuestionModel findByQuestionId(Integer questionId) {
		QuestionModel model = new QuestionModel();
		try {
			QuestionsEntity e = questionDAO.findByQuestionId(questionId);
			if (e != null) {
				model.setSectionId(e.getSectionId());
				model.setQuestionId(e.getQuestionId());
				model.setQuestionTitle(e.getQuestionTitle());
				model.setQuestionComments(e.getQuestionComments());
				model.setQuestionType(e.getQuestionType());
				model.setOptions(e.getOptions());
				model.setLength(e.getLength());
				model.setRequired(e.getRequired());
				model.setSectionId(e.getSectionId());
				model.setVisibility(e.getVisibility());
				model.setVisibleOptions(e.getVisibleOptions());
				model.setRequiredOptions(e.getReqOptions());
				model.setPosition(e.getPosition());
				model.setHeaderTitle("");
				if (!e.getHeaderTitle().equals("TITLE")) {
					model.setHeaderTitle(e.getHeaderTitle());
				}
				model.setHeader(e.getHeader());
				model.setSdtm(e.getSdtm());
				model.setCreatedDate(formatter.format(e.getCreatedDate()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return model;
	}

	public void createQuestion(Model model) throws IOException {
		QuestionModel questionModel = (QuestionModel) model.asMap().get("question");
		try {
			QuestionsEntity questionEntity = new QuestionsEntity();
			questionEntity.setQuestionTitle(questionModel.getQuestionTitle());
			questionEntity.setQuestionType(questionModel.getQuestionType());
			questionEntity.setOptions(questionModel.getOptions());
			questionEntity.setSectionId(questionModel.getSectionId());
			questionEntity.setCreatedDate(Calendar.getInstance().getTime());
			questionDAO.persist(questionEntity);
		} catch (Exception e) {
			System.out.println(e);

		}
	}
}
