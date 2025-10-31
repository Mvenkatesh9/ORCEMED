package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.MedicalTeamEntity;

@Repository
public class MedicalTeamDAO extends ClinIVDAO<MedicalTeamEntity>{
	
	public List<MedicalTeamEntity> findAll(){
		List<MedicalTeamEntity> entities = new ArrayList<MedicalTeamEntity>();
		try {
			entities = entityManager.createQuery("select d from MedicalTeamEntity d",MedicalTeamEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<MedicalTeamEntity> findByCompanyId(Integer companyId){
		List<MedicalTeamEntity> entities = new ArrayList<MedicalTeamEntity>();
		try {
			entities = entityManager.createQuery("select d from SponsorUsersEntity d where d.companyId=:companyId",MedicalTeamEntity.class).setParameter("companyId", companyId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public MedicalTeamEntity findByManagerId(Integer id){
		MedicalTeamEntity entities = new MedicalTeamEntity();
		try {
			entities = entityManager.createQuery("select d from SponsorUsersEntity d where d.id=:id",MedicalTeamEntity.class).setParameter("id", id).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
}
