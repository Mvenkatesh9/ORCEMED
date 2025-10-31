package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.SourceDocumentsEntity;

@Repository
public class SourceDocumentDAO extends ClinIVDAO<SourceDocumentsEntity>{	
	public List<SourceDocumentsEntity> findAll(){
		List<SourceDocumentsEntity> entities = new ArrayList<SourceDocumentsEntity>();
		try {
			entities = entityManager.createQuery("select d from SourceDocumentsEntity d",SourceDocumentsEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public List<SourceDocumentsEntity> findByVisitpatient(String patientId, Integer visitId){
		String status = "DELETED";
		List<SourceDocumentsEntity> entities = new ArrayList<SourceDocumentsEntity>();
		try {
			entities = entityManager.createQuery("select d from SourceDocumentsEntity d where d.patientId=:patientId and d.visitId =:visitId and d.status!=:status",SourceDocumentsEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("visitId", visitId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<SourceDocumentsEntity> findBySectionPatientVisit(String patientId, Integer sectionId, Integer visitId){
		String status = "DELETED";
		List<SourceDocumentsEntity> entities = new ArrayList<SourceDocumentsEntity>();
		try {
			entities = entityManager.createQuery("select d from SourceDocumentsEntity d where d.patientId=:patientId and d.visitId=:visitId and d.sectionId=:sectionId and d.status!=:status",SourceDocumentsEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("visitId", visitId)
					.setParameter("sectionId", sectionId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<SourceDocumentsEntity> findByPatientVisit(String patientId, Integer visitId){
		String status = "DELETED";
		List<SourceDocumentsEntity> entities = new ArrayList<SourceDocumentsEntity>();
		try {
			entities = entityManager.createQuery("select d from SourceDocumentsEntity d where d.patientId=:patientId and d.visitId=:visitId and d.status!=:status",SourceDocumentsEntity.class)
					.setParameter("patientId", patientId).setParameter("visitId", visitId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<SourceDocumentsEntity> findByPatient(String patientId){
		String status = "DELETED";
		List<SourceDocumentsEntity> entities = new ArrayList<SourceDocumentsEntity>();
		try {
			entities = entityManager.createQuery("select d from SourceDocumentsEntity d where d.patientId=:patientId and d.status!=:status",SourceDocumentsEntity.class)
					.setParameter("patientId", patientId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public SourceDocumentsEntity findByDocId(Integer docId){
		SourceDocumentsEntity entities = new SourceDocumentsEntity();
		try {
			entities = entityManager.createQuery("select d from SourceDocumentsEntity d where d.docId=:docId",SourceDocumentsEntity.class)
					.setParameter("docId", docId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<SourceDocumentsEntity> findByUserId(Integer userId){
		List<SourceDocumentsEntity> entities = new ArrayList<SourceDocumentsEntity>();
		try {
			entities = entityManager.createQuery("select d from SourceDocumentsEntity d where d.userId=:userId",SourceDocumentsEntity.class)
					.setParameter("userId", userId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<String> findDistinctDatawithPatient(String category, String patientId){
		String status = "DELETED";
		List<String> entities = new ArrayList<String>();
		try {
			 entities = entityManager.createQuery("select DISTINCT patientId from SourceDocumentsEntity d where d.status!=:status and d.patientId=:patientId and d.category like :category",String.class)
					.setParameter("patientId", patientId).setParameter("status", status).setParameter("category", category + "%").getResultList();
				
			System.out.print("Count" + entities.size());
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<String> findDistinctData(String category){
		String status = "DELETED";
		List<String> entities = new ArrayList<String>();
		try {
			 entities = entityManager.createQuery("select DISTINCT patientId from SourceDocumentsEntity d where d.status!=:status and d.category like :category",String.class)
					.setParameter("status", status).setParameter("category", category + "%").getResultList();
				
			System.out.print("Count" + entities.size());
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<Object[]> findDistinctPatientData(){
		String status = "DELETED";
		List<Object[]> entities = new ArrayList<Object[]>();
		try {
			 entities = entityManager.createQuery("select DISTINCT patientId, category from SourceDocumentsEntity d where d.status!=:status",Object[].class)
					.setParameter("status", status).getResultList();
				
			System.out.print("Count" + entities.size());
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
}
