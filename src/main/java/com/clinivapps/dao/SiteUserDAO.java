package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.SiteUsersEntity;

@Repository
public class SiteUserDAO extends ClinIVDAO<SiteUsersEntity>{	
	public List<SiteUsersEntity> findAll(){
		List<SiteUsersEntity> entities = new ArrayList<SiteUsersEntity>();
		try {
			entities = entityManager.createQuery("select d from SiteUsersEntity d",SiteUsersEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public List<SiteUsersEntity> findBySiteId(Integer siteId){
		List<SiteUsersEntity> entities = new ArrayList<SiteUsersEntity>();
		try {
			entities = entityManager.createQuery("select d from SiteUsersEntity d where d.siteId=:siteId",SiteUsersEntity.class).setParameter("siteId", siteId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public List<SiteUsersEntity> findBySiteAndUserId(Integer siteId, Integer userId){
		List<SiteUsersEntity> entities = new ArrayList<SiteUsersEntity>();
		try {
			entities = entityManager.createQuery("select d from SiteUsersEntity d where d.siteId=:siteId and d.userId=:userId",SiteUsersEntity.class)
					.setParameter("siteId", siteId)
					.setParameter("userId", userId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<SiteUsersEntity> findBySiteAndQualification(Integer siteId, String qualification){
		List<SiteUsersEntity> entities = new ArrayList<SiteUsersEntity>();
		try {
			entities = entityManager.createQuery("select d from SiteUsersEntity d where d.siteId=:siteId and d.qualification=:qualification",SiteUsersEntity.class)
					.setParameter("siteId", siteId)
					.setParameter("qualification", qualification).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public  List<SiteUsersEntity> findByUserId(Integer userId){
		List<SiteUsersEntity> entities = new ArrayList<SiteUsersEntity>();
		try {
			entities = entityManager.createQuery("select d from SiteUsersEntity d where d.userId=:userId",SiteUsersEntity.class)
					.setParameter("userId", userId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public SiteUsersEntity findBySiteIdAndQualification(Integer siteId, String qualification){
		SiteUsersEntity entities = new SiteUsersEntity();
		try {
			entities = entityManager.createQuery("select d from SiteUsersEntity d where d.siteId=:siteId and d.qualification=:qualification",SiteUsersEntity.class)
					.setParameter("siteId", siteId).setParameter("qualification", qualification).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
}
