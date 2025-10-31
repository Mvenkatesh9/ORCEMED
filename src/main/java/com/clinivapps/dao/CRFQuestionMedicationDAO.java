package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.clinivapps.entity.CRFQuestionsMedicationEntity;

@Repository
public class CRFQuestionMedicationDAO extends ClinIVDAO<CRFQuestionsMedicationEntity>{
	
	public List<CRFQuestionsMedicationEntity> findAll(){
		List<CRFQuestionsMedicationEntity> entities = new ArrayList<CRFQuestionsMedicationEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d",CRFQuestionsMedicationEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public List<CRFQuestionsMedicationEntity> findByCompanyId(Integer companyId){
		List<CRFQuestionsMedicationEntity> entities = new ArrayList<CRFQuestionsMedicationEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.companyId=:companyId",CRFQuestionsMedicationEntity.class).setParameter("companyId", companyId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsMedicationEntity> findByStudyId(Integer studyId){
		List<CRFQuestionsMedicationEntity> entities = new ArrayList<CRFQuestionsMedicationEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.studyId=:studyId",CRFQuestionsMedicationEntity.class)
					.setParameter("studyId", studyId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public List<CRFQuestionsMedicationEntity> findBySectionId(Integer sectionId){
		List<CRFQuestionsMedicationEntity> entities = new ArrayList<CRFQuestionsMedicationEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.sectionId=:sectionId",CRFQuestionsMedicationEntity.class)
					.setParameter("sectionId", sectionId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsMedicationEntity> findByCategory(String category){
		List<CRFQuestionsMedicationEntity> entities = new ArrayList<CRFQuestionsMedicationEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.category=:category",CRFQuestionsMedicationEntity.class)
					.setParameter("category", category).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
//	public List<CRFQuestionsMedicationEntity> findByCategoryAndPatient(String category, String patientId){
//		List<CRFQuestionsMedicationEntity> entities = new ArrayList<CRFQuestionsMedicationEntity>();
//		try {
//			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.category=:category and d.patientId=:patientId",CRFQuestionsMedicationEntity.class)
//					.setParameter("category", category)
//					.setParameter("patientId", patientId).getResultList();
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//		return entities;
//	}
	public List<CRFQuestionsMedicationEntity> findByCategoryAndPatient(String category, String patientId, Integer categoryId){
		List<CRFQuestionsMedicationEntity> entities = new ArrayList<CRFQuestionsMedicationEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.category=:category and d.patientId=:patientId and d.categoryId=:categoryId",CRFQuestionsMedicationEntity.class)
					.setParameter("category", category)
					.setParameter("categoryId", categoryId)
					.setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public CRFQuestionsMedicationEntity findById(Integer id){
		CRFQuestionsMedicationEntity entities = new CRFQuestionsMedicationEntity();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.id=:id",CRFQuestionsMedicationEntity.class)
					.setParameter("id", id).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsMedicationEntity> findBySectionAndPatient(Integer sectionId, String patientId){
		List<CRFQuestionsMedicationEntity> entities = new ArrayList<CRFQuestionsMedicationEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.sectionId=:sectionId and d.patientId=:patientId",CRFQuestionsMedicationEntity.class)
					.setParameter("sectionId", sectionId).setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFQuestionsMedicationEntity> findByQuestionAndPatient(Integer questionId, String patientId){
		List<CRFQuestionsMedicationEntity> entities = new ArrayList<CRFQuestionsMedicationEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.questionId=:questionId and d.patientId=:patientId",CRFQuestionsMedicationEntity.class)
					.setParameter("questionId", questionId).setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public CRFQuestionsMedicationEntity findBySectionQuestionAndCategory(String patientId, Integer questionId, Integer categoryId){
		CRFQuestionsMedicationEntity entities = new CRFQuestionsMedicationEntity();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.patientId=:patientId and d.questionId=:questionId and d.categoryId=:categoryId",CRFQuestionsMedicationEntity.class)
					.setParameter("patientId", patientId).setParameter("questionId", questionId).setParameter("categoryId", categoryId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public CRFQuestionsMedicationEntity findBySectionQuestionAndSection(String patientId, Integer questionId, Integer sectionId){
		CRFQuestionsMedicationEntity entities = new CRFQuestionsMedicationEntity();
		try {
			entities = entityManager.createQuery("select d from CRFQuestionsMedicationEntity d where d.patientId=:patientId and d.questionId=:questionId and d.sectionId=:sectionId",CRFQuestionsMedicationEntity.class)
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
	public void deleteMedication(Integer id){
		try {
			entityManager
		    .createNativeQuery("DELETE FROM c_crf_questions_medication WHERE ID = :id")
		    .setParameter("id", id)
		    .executeUpdate();
			entityManager.clear();	
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	@SuppressWarnings("unchecked")
	public List<String> findByQuestionAndAnswerDS(){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT PATIENT_ID FROM c_crf_questions_medication t1 JOIN c_crf_questions t2 USING(PATIENT_ID) WHERE t1.QUESTION_ID = '3' AND t1.ANSWER = 'Yes' AND t2.QUESTION_ID = '9' AND t2.ANSWER = 'Yes'").getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findByQuestionAndAnswerDM(){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT PATIENT_ID FROM c_crf_questions_medication t1 JOIN c_crf_questions t2 USING(PATIENT_ID) WHERE t1.QUESTION_ID = '3' AND t1.ANSWER = 'Yes' AND t2.QUESTION_ID = '6' AND t2.ANSWER = 'Yes'").getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findByQuestionAndAnswerDSM(){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT PATIENT_ID FROM c_crf_questions_medication t1 JOIN c_crf_questions t2 USING(PATIENT_ID) JOIN c_crf_questions t3 USING(PATIENT_ID) WHERE t1.QUESTION_ID = '3' AND t1.ANSWER = 'Yes' AND t2.QUESTION_ID = '6' AND t2.ANSWER = 'Yes' AND t3.QUESTION_ID = '9' AND t3.ANSWER = 'Yes'").getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findByQuestionAndAnswerDGM(){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT PATIENT_ID FROM c_crf_questions_medication t1 JOIN c_crf_questions t2 USING(PATIENT_ID) JOIN c_crf_questions t3 USING(PATIENT_ID) WHERE t1.QUESTION_ID = '3' AND t1.ANSWER = 'Yes' AND t2.QUESTION_ID = '6' AND t2.ANSWER = 'Yes' AND t3.QUESTION_ID = '12' AND t3.ANSWER = 'Yes'").getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

//	@SuppressWarnings("unchecked")
//	public List<String> findByQuestionAnswerPatient(Integer questionId, String patientId){
//		List<String> entities = new ArrayList<String>();
//		try {
//			entities = entityManager.createNativeQuery("SELECT ANSWER FROM c_crf_questions WHERE PATIENT_ID = :patientId AND QUESTION_ID = :questionId",CRFQuestionsMedicationEntity.class)
//					.setParameter("questionId", questionId)
//					.setParameter("patientId", patientId).getResultList();
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//		return entities;
//	}
}

