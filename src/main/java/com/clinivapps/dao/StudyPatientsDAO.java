package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.clinivapps.entity.StudyPatientsEntity;

@Repository
public class StudyPatientsDAO extends ClinIVDAO<StudyPatientsEntity>{	
	
	public List<StudyPatientsEntity> findAll(){
		String status = "SEMI-SUBMITTED";
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.status!=:status order by d.registeredDate desc",StudyPatientsEntity.class)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByCompanyId(Integer companyId){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.companyId=:companyId",StudyPatientsEntity.class).setParameter("companyId", companyId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByNurse(Integer enrolledUserId){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.enrolledUserId=:enrolledUserId",StudyPatientsEntity.class)
					.setParameter("enrolledUserId", enrolledUserId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findBySite(Integer trailSiteId){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.trailSiteId=:trailSiteId",StudyPatientsEntity.class)
					.setParameter("trailSiteId", trailSiteId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByStatusSiteId(String status, Integer trailSiteId){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.status=:status and d.trailSiteId=:trailSiteId",StudyPatientsEntity.class)
					.setParameter("status", status).setParameter("trailSiteId", trailSiteId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public List<StudyPatientsEntity> findByStatusNotSemi(String status){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.status!=:status",StudyPatientsEntity.class)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByStatus(String status){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.status=:status",StudyPatientsEntity.class)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByRandomZero(String randNumber){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.randNumber!=:randNumber",StudyPatientsEntity.class)
					.setParameter("randNumber", randNumber).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByStatusAndState(String status, String state){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.status=:status and d.state=:state order by d.registeredDate desc",StudyPatientsEntity.class)
					.setParameter("status", status).setParameter("state", state).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public StudyPatientsEntity findByPatientAndSiteId(Integer trailSiteId, String mobile){
		StudyPatientsEntity entities = new StudyPatientsEntity();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.trailSiteId=:trailSiteId and d.mobile=:mobile",StudyPatientsEntity.class)
					.setParameter("trailSiteId", trailSiteId).setParameter("mobile", mobile).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByPatientAndSiteAndStatus(Integer trailSiteId, String serialNumber){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.trailSiteId=:trailSiteId and d.serialNumber=:serialNumber",StudyPatientsEntity.class)
					.setParameter("trailSiteId", trailSiteId).setParameter("serialNumber", serialNumber).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findBySiteId(Integer trailSiteId){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.trailSiteId=:trailSiteId order by d.registeredDate desc",StudyPatientsEntity.class)
					.setParameter("trailSiteId", trailSiteId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByStatusWeb(){
		String status = "SEMI-SUBMITTED";
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.status!=:status order by d.registeredDate desc",StudyPatientsEntity.class)
					.setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findBySiteAndStatusWeb(Integer trailSiteId){
		String status = "SEMI-SUBMITTED";
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.trailSiteId=:trailSiteId and d.status!=:status order by d.registeredDate desc",StudyPatientsEntity.class)
					.setParameter("trailSiteId", trailSiteId).setParameter("status", status).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByStatusAndSiteId(String status, Integer trailSiteId){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.status=:status and d.trailSiteId=:trailSiteId order by d.registeredDate desc",StudyPatientsEntity.class)
					.setParameter("status", status).setParameter("trailSiteId", trailSiteId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<StudyPatientsEntity> findByStatusAndSiteIdAndUserId(String status, Integer trailSiteId, Integer enrolledUserId){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.status=:status and d.trailSiteId=:trailSiteId and d.enrolledUserId=:enrolledUserId order by d.registeredDate desc",StudyPatientsEntity.class)
					.setParameter("status", status).setParameter("trailSiteId", trailSiteId).setParameter("enrolledUserId", enrolledUserId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public StudyPatientsEntity findByMobileNumber(String mobile){
		StudyPatientsEntity entities = new StudyPatientsEntity();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.mobile=:mobile",StudyPatientsEntity.class)
					.setParameter("mobile", mobile).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public StudyPatientsEntity findByMobileNumberAndPatientId(String mobileNumber, String patientId){
		StudyPatientsEntity entities = new StudyPatientsEntity();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.mobileNumber=:mobileNumber and d.patientId=:patientId",StudyPatientsEntity.class)
					.setParameter("mobileNumber", mobileNumber).setParameter("patientId", patientId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public StudyPatientsEntity findByPatientId(String patientId){
		StudyPatientsEntity entities = new StudyPatientsEntity();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.patientId=:patientId",StudyPatientsEntity.class)
					.setParameter("patientId", patientId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public StudyPatientsEntity findBySystemPatId(String systemPatId){
		StudyPatientsEntity entities = new StudyPatientsEntity();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.systemPatId=:systemPatId",StudyPatientsEntity.class)
					.setParameter("systemPatId", systemPatId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public StudyPatientsEntity findByPatientMobile(String mobileNumber){
		StudyPatientsEntity entities = new StudyPatientsEntity();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.mobileNumber=:mobileNumber",StudyPatientsEntity.class)
					.setParameter("mobileNumber", mobileNumber).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<String> findBMIData(){
		List<String> entities = new ArrayList<String>();
		try {
			entities = entityManager.createNativeQuery("SELECT PATIENT_ID FROM c_study_patients WHERE BMI > 25 AND STATUS!='SEMI-SUBMITTED'").getResultList();

		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public Integer findByState(String state){
		List<StudyPatientsEntity> entities = new ArrayList<StudyPatientsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyPatientsEntity d where d.state=:state",StudyPatientsEntity.class)
					.setParameter("state", state).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities.size();
	}
	public List<StudyPatientsEntity> findByDate(Date startDate, Date endDate) {
		String status = "SEMI-SUBMITTED";
		List<StudyPatientsEntity> instance = new ArrayList<StudyPatientsEntity>();
		try {
			instance = entityManager.createQuery("select d from StudyPatientsEntity d where d.status!=:status and DATE(d.registeredDate) BETWEEN :startDate and :endDate",StudyPatientsEntity.class)
					.setParameter("startDate", startDate).setParameter("endDate", endDate).setParameter("status", status).getResultList();	
			System.out.println(instance);

		} catch (RuntimeException re) {
			System.out.println(re.getMessage());
		}
		return instance;
	}
	public List<StudyPatientsEntity> findBySiteDate(Date startDate, Date endDate, Integer trailSiteId) {
		List<StudyPatientsEntity> instance = new ArrayList<StudyPatientsEntity>();
		try {
			instance = entityManager.createQuery("select d from StudyPatientsEntity d where d.trailSiteId=:trailSiteId and DATE(d.registeredDate) BETWEEN :startDate and :endDate",StudyPatientsEntity.class)
					.setParameter("startDate", startDate).setParameter("endDate", endDate).setParameter("trailSiteId", trailSiteId).getResultList();	
		} catch (RuntimeException re) {
			System.out.println(re.getMessage());
		}
		return instance;
	}
}
