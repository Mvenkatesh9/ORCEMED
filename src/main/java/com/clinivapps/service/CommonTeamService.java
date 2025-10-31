package com.clinivapps.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.clinivapps.dao.CRATeamDAO;
import com.clinivapps.dao.MedicalTeamDAO;
import com.clinivapps.dao.UserDAO;
import com.clinivapps.entity.CRATeamEntity;
import com.clinivapps.entity.MedicalTeamEntity;
import com.clinivapps.model.CommonTeamsModel;


@Service("commonTeamService")
@Transactional

public class CommonTeamService {

	@Autowired
	CRATeamDAO marketingTeamDAO;
	
	@Autowired
	MedicalTeamDAO medicalTeamDAO;

	@Autowired
	UserDAO userDAO;


	public List<CommonTeamsModel> findAllMarketingTeam(){
		List<CommonTeamsModel> companyList = new ArrayList<CommonTeamsModel>();
		try {
			List<CRATeamEntity> entities = marketingTeamDAO.findAll();
			if(entities != null)
				for(CRATeamEntity e : entities) {
					CommonTeamsModel model = new CommonTeamsModel();
					model.setId(e.getId());
					model.setUser(e.getUser());
					model.setFullName(e.getUser().getFullName());
					model.setMobileNumber(e.getUser().getMobileNo());
					model.setEmailId(e.getUser().getEmailId());
					model.setLocation(e.getLocation());
					model.setStatus(e.getUser().getStatus());
					model.setDesignation(e.getDesignation());
					model.setCreatedDate(e.getCreatedDate());
					companyList.add(model);
				}
		}catch(Exception e)
		{
			e.printStackTrace();	
		}
		return companyList;
	} 
	public List<CommonTeamsModel> findAllMedicalTeam(){
		List<CommonTeamsModel> companyList = new ArrayList<CommonTeamsModel>();
		try {
			List<MedicalTeamEntity> entities = medicalTeamDAO.findAll();
			if(entities != null)
				for(MedicalTeamEntity e : entities) {
					CommonTeamsModel model = new CommonTeamsModel();
					model.setId(e.getId());
					model.setUser(e.getUser());
					model.setFullName(e.getUser().getFullName());
					model.setMobileNumber(e.getUser().getMobileNo());
					model.setEmailId(e.getUser().getEmailId());
					model.setLocation(e.getLocation());
					model.setStatus(e.getUser().getStatus());
					model.setDesignation(e.getDesignation());
					model.setCreatedDate(e.getCreatedDate());
					companyList.add(model);
				}
		}catch(Exception e)
		{
			e.printStackTrace();	
		}
		return companyList;
	} 
	
}

