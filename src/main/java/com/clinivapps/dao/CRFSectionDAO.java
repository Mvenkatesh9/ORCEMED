package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.clinivapps.entity.CRFSectionsEntity;

@Repository
public class CRFSectionDAO extends ClinIVDAO<CRFSectionsEntity>{
	
	public List<CRFSectionsEntity> findAll(){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d",CRFSectionsEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public CRFSectionsEntity findByCategoryId(Integer sectionId){
		CRFSectionsEntity entities = new CRFSectionsEntity();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.sectionId=:sectionId",CRFSectionsEntity.class).setParameter("sectionId", sectionId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	
	public List<CRFSectionsEntity> findBySectionId(Integer studySectionId){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.studySectionId=:studySectionId",CRFSectionsEntity.class)
					.setParameter("studySectionId", studySectionId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public CRFSectionsEntity findBySectionQuestionAndUserIds(Integer studySectionId, Integer questionId, Integer userId){
		CRFSectionsEntity entities = new CRFSectionsEntity();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.studySectionId=:studySectionId and d.questionId=:questionId and d.userId=:userId",CRFSectionsEntity.class)
					.setParameter("studySectionId", studySectionId).setParameter("questionId", questionId).setParameter("userId", userId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public CRFSectionsEntity findByCategoryPatient(Integer sectionId, String patientId){
		CRFSectionsEntity entities = new CRFSectionsEntity();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.sectionId=:sectionId and d.patientId=:patientId",CRFSectionsEntity.class)
					.setParameter("sectionId", sectionId).setParameter("patientId", patientId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public List<CRFSectionsEntity> findBySectionAndPatient(Integer studySectionId, String patientId){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.studySectionId=:studySectionId and d.patientId=:patientId",CRFSectionsEntity.class)
					.setParameter("studySectionId", studySectionId).setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findByVisitSectionAndPatient(Integer visitId, Integer studySectionId, String patientId){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.visitId=:visitId and d.studySectionId=:studySectionId and d.patientId=:patientId",CRFSectionsEntity.class)
					.setParameter("visitId", visitId).setParameter("studySectionId", studySectionId).setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findByVisitSection(Integer visitId, Integer studySectionId){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.visitId=:visitId and d.studySectionId=:studySectionId",CRFSectionsEntity.class)
					.setParameter("visitId", visitId).setParameter("studySectionId", studySectionId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public CRFSectionsEntity findByVisitCategory(Integer sectionId, Integer visitId){
		CRFSectionsEntity entities = new CRFSectionsEntity();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.visitId=:visitId and d.sectionId=:sectionId",CRFSectionsEntity.class)
					.setParameter("visitId", visitId).setParameter("sectionId", sectionId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findByVisitAndPatient(Integer visitId, String patientId){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.visitId=:visitId and d.patientId=:patientId",CRFSectionsEntity.class)
					.setParameter("visitId", visitId).setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findByVisitAndPatientSdv(Integer visitId, String patientId, String sdvCheck){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.visitId=:visitId and d.patientId=:patientId and d.sdvCheck=:sdvCheck",CRFSectionsEntity.class)
					.setParameter("visitId", visitId)
					.setParameter("sdvCheck", sdvCheck)
					.setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findByVisit(Integer visitId){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.visitId=:visitId",CRFSectionsEntity.class)
					.setParameter("visitId", visitId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findBySectionAndPatientDate(Integer studySectionId, String patientId, Date startDate, Date endDate){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.studySectionId=:studySectionId and d.patientId=:patientId and DATE(d.createdDate) BETWEEN :startDate and :endDate",CRFSectionsEntity.class)
					.setParameter("studySectionId", studySectionId).setParameter("patientId", patientId).setParameter("startDate", startDate).setParameter("endDate", endDate).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findByPatientAndDate(String patientId, Date startDate, Date endDate){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.patientId=:patientId and DATE(d.createdDate) BETWEEN :startDate and :endDate",CRFSectionsEntity.class)
					.setParameter("startDate", startDate).setParameter("endDate", endDate).setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findByPatientId( String patientId){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.patientId=:patientId",CRFSectionsEntity.class)
					.setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findByStudySectionId(Integer studySectionId){
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.studySectionId=:studySectionId",CRFSectionsEntity.class)
					.setParameter("studySectionId", studySectionId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRFSectionsEntity> findByVisitSectionAndPatientDates(Integer visitId, Integer studySectionId, String patientId, Date startDate, Date endDate){
//		System.out.print("DateSie:" + visitId + ":" + studySectionId + ":" + patientId + ":" + startDate + ":" + endDate);
		List<CRFSectionsEntity> entities = new ArrayList<CRFSectionsEntity>();
		try {
			entities = entityManager.createQuery("select d from CRFSectionsEntity d where d.visitId=:visitId and d.studySectionId=:studySectionId and d.patientId=:patientId and DATE(d.createdDate) BETWEEN :startDate and :endDate",CRFSectionsEntity.class)
					.setParameter("visitId", visitId)
					.setParameter("studySectionId", studySectionId)
					.setParameter("patientId", patientId)
					.setParameter("startDate", startDate)
					.setParameter("endDate", endDate).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	@SuppressWarnings("unchecked")
	public List<String> findUniquePats(Integer studySectionId, Integer visitId){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT DISTINCT (PATIENT_ID) FROM c_crf_sections WHERE STUDY_SECTION_ID = :studySectionId AND VISIT_ID = :visitId")
					.setParameter("visitId", visitId)
					.setParameter("studySectionId", studySectionId).getResultList();

		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findUniquePatsSDV(Integer studySectionId, Integer visitId, String sdvCheck){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT DISTINCT (PATIENT_ID) FROM c_crf_sections WHERE STUDY_SECTION_ID = :studySectionId AND VISIT_ID = :visitId AND SDV_CHECK = :sdvCheck")
					.setParameter("visitId", visitId)
					.setParameter("studySectionId", studySectionId)
					.setParameter("sdvCheck", sdvCheck)
					.getResultList();

		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findUniquePatsReview(Integer studySectionId, Integer visitId, String reviewStatus){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT DISTINCT (PATIENT_ID) FROM c_crf_sections WHERE STUDY_SECTION_ID = :studySectionId AND VISIT_ID = :visitId AND REVIEW_STATUS = :reviewStatus")
					.setParameter("visitId", visitId)
					.setParameter("studySectionId", studySectionId)
					.setParameter("reviewStatus", reviewStatus)
					.getResultList();

		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findUniquePatsLock(Integer studySectionId, Integer visitId, String dataLock){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT DISTINCT (PATIENT_ID) FROM c_crf_sections WHERE STUDY_SECTION_ID = :studySectionId AND VISIT_ID = :visitId AND DATA_LOCK = :dataLock")
					.setParameter("visitId", visitId)
					.setParameter("studySectionId", studySectionId)
					.setParameter("dataLock", dataLock)
					.getResultList();

		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
}
