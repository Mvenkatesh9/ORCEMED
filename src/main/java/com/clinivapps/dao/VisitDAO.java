package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.VisitEntity;
import com.clinivapps.entity.VisitEntity;

@Repository
public class VisitDAO extends ClinIVDAO<VisitEntity>{
	
	public List<VisitEntity> findAll(){
		List<VisitEntity> entities = new ArrayList<VisitEntity>();
		try {
			entities = entityManager.createQuery("select d from VisitEntity d order by d.visitId asc",VisitEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public List<VisitEntity> findAllByVisit(Integer visitId){
		List<VisitEntity> entities = new ArrayList<VisitEntity>();
		try {
			entities = entityManager.createQuery("select d from VisitEntity d where d.visitId=:visitId order by d.visitId asc",VisitEntity.class)
					.setParameter("visitId", visitId).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}

	public VisitEntity findByVisitId(Integer visitId){
		VisitEntity entities = new VisitEntity();
		try {
			entities = entityManager.createQuery("select d from VisitEntity d where d.visitId=:visitId",VisitEntity.class)
					.setParameter("visitId", visitId).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	
	@SuppressWarnings("unchecked")
	public List<Object[]> findByVisitIds(Integer visitIdInt){
		String visitId = visitIdInt.toString();
		List<Object[]> entitiesObj = new ArrayList<Object[]>();
		try {
//			entities = entityManager.createQuery("select d from VisitEntity d where d.studyId=:studyId and find_in_set(:visitId, d.visitId)",VisitEntity.class)
//					.setParameter("studyId", studyId).setParameter("visitId", visitId).getResultList();
//			
			entitiesObj = entityManager.createNativeQuery("SELECT * FROM c_section WHERE FIND_IN_SET(:visitId, VISIT_ID)")
					.setParameter("visitId", visitId).getResultList();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entitiesObj;
	}
	
}

