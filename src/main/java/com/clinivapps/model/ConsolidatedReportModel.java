package com.clinivapps.model;

import java.util.List;

public class ConsolidatedReportModel {

	private String patientid;
	private String scrNumber;
	private String randomNumber;
	private String language;
	private List<CRFSectionModelN> sections;
	
	public String getPatientid() {
		return patientid;
	}
	public void setPatientid(String patientid) {
		this.patientid = patientid;
	}
	public List<CRFSectionModelN> getSections() {
		return sections;
	}
	public void setSections(List<CRFSectionModelN> sections) {
		this.sections = sections;
	}
	public String getScrNumber() {
		return scrNumber;
	}
	public void setScrNumber(String scrNumber) {
		this.scrNumber = scrNumber;
	}
	public String getRandomNumber() {
		return randomNumber;
	}
	public void setRandomNumber(String randomNumber) {
		this.randomNumber = randomNumber;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
}
