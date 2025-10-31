package com.clinivapps.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.stereotype.Repository;

import com.clinivapps.entity.CRFSectionsEntity;
import com.clinivapps.entity.DownloadLogsEntity;

@Repository
public class DownloadLogsDAO extends ClinIVDAO<DownloadLogsEntity>{
	
	public List<DownloadLogsEntity> findAll(){
		List<DownloadLogsEntity> entities = new ArrayList<DownloadLogsEntity>();
		try {
			entities = entityManager.createQuery("select d from DownloadLogsEntity d order by d.createdDate desc",DownloadLogsEntity.class).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	@SuppressWarnings("unchecked")
	public List<DownloadLogsEntity> findAllFilter(){
		List<DownloadLogsEntity> entities = new ArrayList<DownloadLogsEntity>();
		try {
			entities = entityManager.createNativeQuery(
				    "SELECT * FROM (" +
				    "   SELECT d.*, " +
				    "          ROW_NUMBER() OVER (PARTITION BY d.file_code " +
				    "                             ORDER BY CASE WHEN d.status = 'Completed' THEN 1 ELSE 2 END) rn " +
				    "   FROM c_download_logs d" +
				    ") x " +
				    "WHERE rn = 1 " +
				    "ORDER BY created_date DESC",
				    DownloadLogsEntity.class
				).getResultList();

		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	
	public DownloadLogsEntity findById(Integer id){
		DownloadLogsEntity entities = new DownloadLogsEntity();
		try {
			entities = entityManager.createQuery("select d from DownloadLogsEntity d where d.id=:id",DownloadLogsEntity.class)
					.setParameter("id", id).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<DownloadLogsEntity> findByCategory(String category){
		List<DownloadLogsEntity> entities = new ArrayList<DownloadLogsEntity>();
		try {
			entities = entityManager.createQuery("select d from DownloadLogsEntity d where d.category=:category order by d.createdDate desc",DownloadLogsEntity.class)
					.setParameter("category", category).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public DownloadLogsEntity findByFileCode(String fileCode){
		DownloadLogsEntity entities = new DownloadLogsEntity();
		try {
			entities = entityManager.createQuery("select d from DownloadLogsEntity d where d.fileCode=:fileCode",DownloadLogsEntity.class)
					.setParameter("fileCode", fileCode).getSingleResult();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public List<DownloadLogsEntity> findByDate(Date startDate, Date endDate){
		List<DownloadLogsEntity> entities = new ArrayList<DownloadLogsEntity>();
		try {
			entities = entityManager.createQuery("select d from DownloadLogsEntity d where DATE(d.createdDate) BETWEEN :startDate and :endDate order by d.createdDate desc",DownloadLogsEntity.class)
					.setParameter("startDate", startDate).setParameter("endDate", endDate).getResultList();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entities;
	}
	public void flush() {
    entityManager.flush();
}

	
}
