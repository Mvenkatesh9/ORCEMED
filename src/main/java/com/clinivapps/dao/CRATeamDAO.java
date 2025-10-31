package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.CRATeamEntity;

@Repository
public class CRATeamDAO extends ClinIVDAO<CRATeamEntity>{
	
	public List<CRATeamEntity> findAll(){
		List<CRATeamEntity> entities = new ArrayList<CRATeamEntity>();
		try {
			entities = entityManager.createQuery("select d from CRATeamEntity d",CRATeamEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<CRATeamEntity> findByCompanyId(Integer companyId){
		List<CRATeamEntity> entities = new ArrayList<CRATeamEntity>();
		try {
			entities = entityManager.createQuery("select d from CRATeamEntity d where d.companyId=:companyId",CRATeamEntity.class).setParameter("companyId", companyId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public CRATeamEntity findByManagerId(Integer id){
		CRATeamEntity entities = new CRATeamEntity();
		try {
			entities = entityManager.createQuery("select d from CRATeamEntity d where d.id=:id",CRATeamEntity.class).setParameter("id", id).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
}
