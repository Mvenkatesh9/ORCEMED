package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.TrailSiteEntity;

@Repository
public class TrailSiteDAO extends ClinIVDAO<TrailSiteEntity>{
	
	String sitecode = "000";
	public List<TrailSiteEntity> findAll(){
		
		List<TrailSiteEntity> entities = new ArrayList<TrailSiteEntity>();
		try {
			entities = entityManager.createQuery("select d from TrailSiteEntity d order by d.siteCode asc",TrailSiteEntity.class)
					.getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public List<TrailSiteEntity> findByZonename(String zone){
		List<TrailSiteEntity> entities = new ArrayList<TrailSiteEntity>();
		try {
			entities = entityManager.createQuery("select d from TrailSiteEntity d where d.zone=:zone and d.siteCode!=:sitecode",TrailSiteEntity.class)
					.setParameter("zone", zone)
					.setParameter("sitecode", sitecode).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public Integer findByState(String state){
		List<TrailSiteEntity> entities = new ArrayList<TrailSiteEntity>();
		try {
			entities = entityManager.createQuery("select d from TrailSiteEntity d where d.state=:state and d.siteCode!=:sitecode",TrailSiteEntity.class)
					.setParameter("state", state)
					.setParameter("sitecode", sitecode).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities.size();
	}
	
	public TrailSiteEntity findBySiteId(Integer id){
		TrailSiteEntity entities = new TrailSiteEntity();
		try {
			entities = entityManager.createQuery("select d from TrailSiteEntity d where d.id=:id",TrailSiteEntity.class)
					.setParameter("id", id).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public TrailSiteEntity findBySiteCode(String siteCode){
		TrailSiteEntity entities = new TrailSiteEntity();
		try {
			entities = entityManager.createQuery("select d from TrailSiteEntity d where d.siteCode=:siteCode",TrailSiteEntity.class)
					.setParameter("siteCode", siteCode).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
}
