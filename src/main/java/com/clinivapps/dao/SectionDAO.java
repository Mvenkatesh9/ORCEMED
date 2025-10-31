package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.SectionEntity;

@Repository
public class SectionDAO extends ClinIVDAO<SectionEntity>{
	
	public List<SectionEntity> findAll(){
		List<SectionEntity> entities = new ArrayList<SectionEntity>();
		try {
			entities = entityManager.createQuery("select d from SectionEntity d order by d.createdDate desc",SectionEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public SectionEntity findBySectionId(Integer sectionId){
		SectionEntity entities = new SectionEntity();
		try {
			entities = entityManager.createQuery("select d from SectionEntity d where d.sectionId=:sectionId",SectionEntity.class).setParameter("sectionId", sectionId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<SectionEntity> findBySectionIds(List<Integer> sectionIds) {
	    if (sectionIds == null || sectionIds.isEmpty()) {
	        return Collections.emptyList();
	    }
	    return entityManager.createQuery(
	            "SELECT d FROM SectionEntity d WHERE d.sectionId IN :ids",
	            SectionEntity.class)
	        .setParameter("ids", sectionIds)
	        .getResultList();
	}
	public List<SectionEntity> findByVisitId(Integer visitId){
		List<SectionEntity> entities = new ArrayList<SectionEntity>();
		try {
			entities = entityManager.createQuery("select d from SectionEntity d where d.visitId like :visitId order by d.position asc",SectionEntity.class)
					.setParameter("visitId", "%" + visitId + "%").getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<Object[]> findByVisitIdS(Integer visitIdInt){
		String visitId = visitIdInt.toString();
		List<Object[]> entitiesObj = new ArrayList<Object[]>();
		try {
//			entities = entityManager.createQuery("select d from SectionEntity d where d.studyId=:studyId and find_in_set(:visitId, d.visitId)",SectionEntity.class)
//					.setParameter("studyId", studyId).setParameter("visitId", visitId).getResultList();
//			
			entitiesObj = entityManager.createNativeQuery("SELECT * FROM c_section WHERE FIND_IN_SET(:visitId, VISIT_ID) order by position asc")
					.setParameter("visitId", visitId).getResultList();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entitiesObj;
	}
	public List<SectionEntity> findByStudyIdAndDays(Integer displayDay){
		List<SectionEntity> entities = new ArrayList<SectionEntity>();
		try {
			entities = entityManager.createQuery("select d from SectionEntity d where d.studyId=:studyId and d.displayDay >= :displayDay",SectionEntity.class)
					.setParameter("displayDay", displayDay).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	

}

