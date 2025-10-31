package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.SponsorTrailSiteEntity;

@Repository
public class SponsorTrailSiteDAO extends ClinIVDAO<SponsorTrailSiteEntity>{
	
	public List<SponsorTrailSiteEntity> findAll(){
		List<SponsorTrailSiteEntity> entities = new ArrayList<SponsorTrailSiteEntity>();
		try {
			entities = entityManager.createQuery("select d from SponsorTrailSiteEntity d",SponsorTrailSiteEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public SponsorTrailSiteEntity findBySiteCode(String siteCode){
		SponsorTrailSiteEntity entities = new SponsorTrailSiteEntity();
		try {
			entities = entityManager.createQuery("select d from SponsorTrailSiteEntity d where d.siteCode=:siteCode",SponsorTrailSiteEntity.class)
					.setParameter("siteCode", siteCode).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<SponsorTrailSiteEntity> findByZonename(String zone){
		List<SponsorTrailSiteEntity> entities = new ArrayList<SponsorTrailSiteEntity>();
		try {
			entities = entityManager.createQuery("select d from SponsorTrailSiteEntity d where d.zone=:zone",SponsorTrailSiteEntity.class)
					.setParameter("zone", zone).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public Integer findByState(String state){
		List<SponsorTrailSiteEntity> entities = new ArrayList<SponsorTrailSiteEntity>();
		try {
			entities = entityManager.createQuery("select d from SponsorTrailSiteEntity d where d.state=:state",SponsorTrailSiteEntity.class)
					.setParameter("state", state).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities.size();
	}
	
}
