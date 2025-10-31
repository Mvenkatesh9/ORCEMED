package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.PatientVisitEntity;

@Repository
public class PatientVisitDAO extends ClinIVDAO<PatientVisitEntity>{
	
	public List<PatientVisitEntity> findAll(){
		List<PatientVisitEntity> entities = new ArrayList<PatientVisitEntity>();
		try {
			entities = entityManager.createQuery("select d from PatientVisitEntity d order by d.visitId asc",PatientVisitEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public List<PatientVisitEntity> findByPatientId(String patientId){
		List<PatientVisitEntity> entities = new ArrayList<PatientVisitEntity>();
		try {
			entities = entityManager.createQuery("select d from PatientVisitEntity d where d.patientId=:patientId order by d.visitId asc",PatientVisitEntity.class)
					.setParameter("patientId", patientId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<PatientVisitEntity> findByCompleted(String status){
		List<PatientVisitEntity> entities = new ArrayList<PatientVisitEntity>();
		try {
			entities = entityManager.createQuery("select d from PatientVisitEntity d where d.status=:status order by d.visitId asc",PatientVisitEntity.class)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public PatientVisitEntity findByPatientAndVisitId(String patientId, Integer visitId){
		PatientVisitEntity entities = new PatientVisitEntity();
		try {
			entities = entityManager.createQuery("select d from PatientVisitEntity d where d.patientId=:patientId and d.visitId=:visitId",PatientVisitEntity.class)
					.setParameter("patientId", patientId).setParameter("visitId", visitId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<PatientVisitEntity> findByPatientAndStatus(String patientId,String status){
		List<PatientVisitEntity> entities = new ArrayList<PatientVisitEntity>();
		try {
			entities = entityManager.createQuery("select d from PatientVisitEntity d where d.patientId=:patientId and d.status=:status order by d.visitId asc",PatientVisitEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<PatientVisitEntity> findByPatientAndVisitIdStatus(String patientId,String status, Integer visitId){
		List<PatientVisitEntity> entities = new ArrayList<PatientVisitEntity>();
		try {
			entities = entityManager.createQuery("select d from PatientVisitEntity d where d.patientId=:patientId and d.status=:status and d.visitId=:visitId",PatientVisitEntity.class)
					.setParameter("patientId", patientId)
					.setParameter("status", status)
					.setParameter("visitId", visitId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
}
