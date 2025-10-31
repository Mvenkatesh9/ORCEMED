package com.clinivapps.service;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.clinivapps.dao.SiteUserDAO;
import com.clinivapps.dao.StudyDAO;
import com.clinivapps.dao.StudyDocumentsDAO;
import com.clinivapps.dao.TrailSiteDAO;
import com.clinivapps.entity.SiteUsersEntity;
import com.clinivapps.entity.StudyEntity;
import com.clinivapps.model.StudyDoctorModel;
import com.clinivapps.model.StudyModel;
import com.clinivapps.util.ClinIVProperty;
import com.clinivapps.util.FileUtil;

@Service("studyDoctorsService")
@Transactional
public class StudyDoctorsService {

	private static final Log log = LogFactory.getLog(StudyDoctorsService.class);

	@Autowired
	StudyDAO studyDAO;

	@Autowired
	StudyDocumentsDAO ethicsDAO;

	@Autowired
	TrailSiteDAO trailSiteDAO;
	
	@Autowired
	SiteUserDAO siteUserDAO;


	public List<StudyModel> findAll(){
		List<StudyModel> drugList = new ArrayList<StudyModel>();
		try {
			List<StudyEntity> entities = studyDAO.findAll();
			if(entities != null)
				for(StudyEntity e : entities) {
					StudyModel model = new StudyModel();
					model.setStudyId(e.getStudyId());
					model.setStudyName(e.getStudyName());
					model.setStartDate(e.getStartDate().toString());
					model.setEndDate(e.getEndDate().toString());
					model.setCreatedDate(e.getCreatedDate());
					drugList.add(model);
				}
		}catch(Exception e)
		{
			e.printStackTrace();	
		}
		return drugList;
	} 
	
	
}
