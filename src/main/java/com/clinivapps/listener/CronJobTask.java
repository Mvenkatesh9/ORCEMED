package com.clinivapps.listener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.clinivapps.service.StudyPatientsService;

@Component
public class CronJobTask {

	@Autowired
	private StudyPatientsService studyPatService;
	
	public void sendEmailtoRoles(){
//		studyPatService.sendVisitFollowup();
    }	
}