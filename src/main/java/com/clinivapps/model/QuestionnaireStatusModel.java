package com.clinivapps.model;

public class QuestionnaireStatusModel {
	private String formName;
	private String systemPatientId;
	private String siteName;
	private String submittedUser;
	private String submittedRole;
	private String submittedDate;
	
	public String getFormName() {
		return formName;
	}
	public void setFormName(String formName) {
		this.formName = formName;
	}
	public String getSystemPatientId() {
		return systemPatientId;
	}
	public void setSystemPatientId(String systemPatientId) {
		this.systemPatientId = systemPatientId;
	}
	public String getSiteName() {
		return siteName;
	}
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	public String getSubmittedUser() {
		return submittedUser;
	}
	public void setSubmittedUser(String submittedUser) {
		this.submittedUser = submittedUser;
	}
	public String getSubmittedDate() {
		return submittedDate;
	}
	public void setSubmittedDate(String submittedDate) {
		this.submittedDate = submittedDate;
	}
	public String getSubmittedRole() {
		return submittedRole;
	}
	public void setSubmittedRole(String submittedRole) {
		this.submittedRole = submittedRole;
	}
}
