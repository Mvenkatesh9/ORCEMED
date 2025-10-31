package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.clinivapps.entity.StudyDocumentsEntity;

@Repository
public class StudyDocumentsDAO extends ClinIVDAO<StudyDocumentsEntity>{	
	public List<StudyDocumentsEntity> findAll(){
		List<StudyDocumentsEntity> entities = new ArrayList<StudyDocumentsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyDocumentsEntity d",StudyDocumentsEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public List<StudyDocumentsEntity> findByTitle(String title){
		List<StudyDocumentsEntity> entities = new ArrayList<StudyDocumentsEntity>();
		try {
			entities = entityManager.createQuery("select d from StudyDocumentsEntity d where d.title=:title",StudyDocumentsEntity.class)
					.setParameter("title", title).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
}
