package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.QueriesEntity;

@Repository
public class QueryDAO extends ClinIVDAO<QueriesEntity>{
	
	public List<QueriesEntity> findAll(){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d order by d.createdDate desc",QueriesEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public List<QueriesEntity> findByVisitId(Integer visitId){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.visitId=:visitId order by d.createdDate desc",QueriesEntity.class)
					.setParameter("visitId", visitId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByVisitAndPatient(Integer visitId, String patientId, String status){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.visitId=:visitId and d.patientId=:patientId and d.status=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("visitId", visitId)
					.setParameter("patientId", patientId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientId(String patientId){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.patientId=:patientId order by d.createdDate desc",QueriesEntity.class)
					.setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientStatusNot(String patientId, String status){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.patientId=:patientId and d.status!=:status  order by d.createdDate desc",QueriesEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientStatus(String patientId, String status){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.patientId=:patientId and d.status=:status  order by d.createdDate desc",QueriesEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientQuestionId(Integer questionId, String patientId){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.questionId=:questionId and d.patientId=:patientId order by d.createdDate desc",QueriesEntity.class)
					.setParameter("questionId", questionId).setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public QueriesEntity findByQueryId(Integer id){
		QueriesEntity entities = new QueriesEntity();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.id=:id order by d.createdDate desc",QueriesEntity.class)
					.setParameter("id", id).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByAssignedId(Integer assigneduserId){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.assigneduserId=:assigneduserId order by d.createdDate desc",QueriesEntity.class)
					.setParameter("assigneduserId", assigneduserId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public List<QueriesEntity> findByAssignedIdAndCategory(Integer assigneduserId, Integer categoryId){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.assigneduserId=:assigneduserId and d.categoryId=:categoryId order by d.createdDate desc",QueriesEntity.class)
					.setParameter("assigneduserId", assigneduserId)
					.setParameter("categoryId", categoryId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByAssignedIdStatus(Integer assigneduserId, String status){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.assigneduserId=:assigneduserId and d.status=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("assigneduserId", assigneduserId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientVisitQuestionId(Integer categoryId,Integer questionId,String patientId, String status){
		List<QueriesEntity> entities = new ArrayList<>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.categoryId=:categoryId and d.questionId=:questionId "
					+ "and d.patientId=:patientId and d.status !=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("categoryId", categoryId).setParameter("questionId", questionId).setParameter("patientId", patientId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientVisitQuestionIdStatus(Integer categoryId,Integer questionId,String patientId, String status){
		List<QueriesEntity> entities = new ArrayList<>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.categoryId=:categoryId and d.questionId=:questionId "
					+ "and d.patientId=:patientId and d.status =:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("categoryId", categoryId).setParameter("questionId", questionId).setParameter("patientId", patientId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientCategory(Integer categoryId,String patientId, String status){
		List<QueriesEntity> entities = new ArrayList<>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.categoryId=:categoryId "
					+ "and d.patientId=:patientId and d.status !=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("categoryId", categoryId).setParameter("patientId", patientId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientCategoryStatus(Integer categoryId,String patientId, String status){
		List<QueriesEntity> entities = new ArrayList<>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.categoryId=:categoryId "
					+ "and d.patientId=:patientId and d.status=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("categoryId", categoryId).setParameter("patientId", patientId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public QueriesEntity findByPatientSection(Integer sectionId,String patientId, String status){
		QueriesEntity entities = new QueriesEntity();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.sectionId=:sectionId "
					+ "and d.patientId=:patientId and d.status !=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("sectionId", sectionId).setParameter("patientId", patientId).setParameter("status", status).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientVisitStatusN(Integer visitId, String patientId, String status){
		List<QueriesEntity> entities = new ArrayList<>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.visitId=:visitId "
					+ "and d.patientId=:patientId and d.status=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("visitId", visitId).setParameter("patientId", patientId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientVisitSectionStatus(Integer visitId, Integer sectionId, String patientId, String status){
		List<QueriesEntity> entities = new ArrayList<>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.visitId=:visitId "
					+ "and d.patientId=:patientId and d.sectionId=:sectionId and d.status=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("visitId", visitId).setParameter("patientId", patientId).setParameter("sectionId", sectionId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientIdVisitIdSectionIdQuestionStatus(String patientId, Integer visitId,  Integer sectionId,  Integer questionId, String status){
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.patientId=:patientId and d.visitId=:visitId and d.sectionId=:sectionId and d.questionId=:questionId and d.status=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("visitId", visitId)
					.setParameter("sectionId", sectionId)
					.setParameter("questionId", questionId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientVisitQuestionIdRaised(Integer categoryId,Integer questionId,String patientId, String status, Integer raiseduserId){
		List<QueriesEntity> entities = new ArrayList<>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.categoryId=:categoryId and d.questionId=:questionId "
					+ "and d.patientId=:patientId and d.raiseduserId=:raiseduserId and d.status !=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("categoryId", categoryId)
					.setParameter("questionId", questionId)
					.setParameter("patientId", patientId)
					.setParameter("raiseduserId", raiseduserId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByAssignedIdAndSt(Integer assigneduserId){
		String status = "CANCELLED";
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.assigneduserId=:assigneduserId and d.status!=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("assigneduserId", assigneduserId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientIdSt(String patientId){
		String status = "CANCELLED";
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.patientId=:patientId and d.status!=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientIdVisitIdSt(String patientId, Integer visitId){
		String status = "CANCELLED";
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.patientId=:patientId and d.visitId=:visitId and d.status!=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("visitId", visitId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientIdVisitIdSectionIdSt(String patientId, Integer visitId,  Integer sectionId){
		String status = "CANCELLED";
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.patientId=:patientId and d.visitId=:visitId and d.sectionId=:sectionId and d.status!=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("visitId", visitId)
					.setParameter("sectionId", sectionId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<QueriesEntity> findByPatientIdVisitIdSectionIdQuestionSt(String patientId, Integer visitId,  Integer sectionId,  Integer questionId){
		String status = "CANCELLED";
		List<QueriesEntity> entities = new ArrayList<QueriesEntity>();
		try {
			entities = entityManager.createQuery("select d from QueriesEntity d where d.patientId=:patientId and d.visitId=:visitId and d.sectionId=:sectionId and d.questionId=:questionId and d.status!=:status order by d.createdDate desc",QueriesEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("visitId", visitId)
					.setParameter("sectionId", sectionId)
					.setParameter("questionId", questionId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
}

