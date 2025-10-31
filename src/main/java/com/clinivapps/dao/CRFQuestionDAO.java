package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.clinivapps.entity.CRFQuestionsEntity;

@Repository
public class CRFQuestionDAO extends ClinIVDAO<CRFQuestionsEntity>{
	
	public List<CRFQuestionsEntity> findAll(){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d",CRFQuestionsEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public List<CRFQuestionsEntity> findByCompanyId(Integer companyId){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.companyId=:companyId",CRFQuestionsEntity.class).setParameter("companyId", companyId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsEntity> findByStudyId(Integer studyId){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.studyId=:studyId",CRFQuestionsEntity.class)
					.setParameter("studyId", studyId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public List<CRFQuestionsEntity> findBySectionId(Integer sectionId){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.sectionId=:sectionId",CRFQuestionsEntity.class)
					.setParameter("sectionId", sectionId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsEntity> findByCategoryId(Integer categoryId){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.categoryId=:categoryId",CRFQuestionsEntity.class)
					.setParameter("categoryId", categoryId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsEntity> findByCategoryQuestionId(Integer categoryId, Integer questionId){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.categoryId=:categoryId and d.questionId=:questionId",CRFQuestionsEntity.class)
					.setParameter("categoryId", categoryId)
					.setParameter("questionId", questionId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public CRFQuestionsEntity findBySectionQuestionAndUserIds(Integer sectionId, Integer questionId, Integer userId){
		CRFQuestionsEntity entities = new CRFQuestionsEntity();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.sectionId=:sectionId and d.questionId=:questionId and d.userId=:userId",CRFQuestionsEntity.class)
					.setParameter("sectionId", sectionId).setParameter("questionId", questionId).setParameter("userId", userId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsEntity> findByQuestionAndPatient(Integer questionId, String patientId){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.questionId=:questionId and d.patientId=:patientId order by d.createdDate asc",CRFQuestionsEntity.class)
					.setParameter("questionId", questionId).setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsEntity> findByQuestionId(Integer questionId){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.questionId=:questionId order by d.createdDate asc",CRFQuestionsEntity.class)
					.setParameter("questionId", questionId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsEntity> findByPatient(String patientId){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.patientId=:patientId",CRFQuestionsEntity.class)
					.setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsEntity> findBySectionAndPatient(Integer sectionId, String patientId){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.sectionId=:sectionId and d.patientId=:patientId",CRFQuestionsEntity.class)
					.setParameter("sectionId", sectionId).setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public CRFQuestionsEntity findBySectionQuestionAndCategory(String patientId, Integer questionId, Integer categoryId){
		CRFQuestionsEntity entities = new CRFQuestionsEntity();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.patientId=:patientId and d.questionId=:questionId and d.categoryId=:categoryId",CRFQuestionsEntity.class)
					.setParameter("patientId", patientId).setParameter("questionId", questionId).setParameter("categoryId", categoryId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public CRFQuestionsEntity findBySectionQuestionAndSection(String patientId, Integer questionId, Integer sectionId){
		CRFQuestionsEntity entities = new CRFQuestionsEntity();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.patientId=:patientId and d.questionId=:questionId and d.sectionId=:sectionId",CRFQuestionsEntity.class)
					.setParameter("patientId", patientId).setParameter("questionId", questionId).setParameter("sectionId", sectionId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findByQuestionAndAnswer(Integer questionId, String answer){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT PATIENT_ID FROM c_crf_questions WHERE ANSWER = :answer AND QUESTION_ID = :questionId")
					.setParameter("answer", answer).setParameter("questionId", questionId).getResultList();

		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findByhbA1cValue(Integer questionId, Integer answer){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT PATIENT_ID FROM c_crf_questions WHERE ANSWER > :answer AND QUESTION_ID = :questionId")
					.setParameter("answer", answer).setParameter("questionId", questionId).getResultList();

		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findByUrineAlbumValue(Integer questionId){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT PATIENT_ID FROM c_crf_questions WHERE ANSWER BETWEEN 30 AND 300 AND QUESTION_ID = :questionId")
					.setParameter("questionId", questionId).getResultList();

		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsEntity> findBySectAndDate(Integer sectionId, Date createdDate){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.sectionId=:sectionId and d.createdDate=:createdDate",CRFQuestionsEntity.class)
					.setParameter("sectionId", sectionId)
					.setParameter("createdDate", createdDate).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsEntity> findBySectAndModifiedAnswer(Integer sectionId, String answer){
		List<CRFQuestionsEntity> entities = new ArrayList<CRFQuestionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsEntity d where d.sectionId=:sectionId and d.answer=:answer",CRFQuestionsEntity.class)
					.setParameter("sectionId", sectionId)
					.setParameter("answer", answer).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
}

