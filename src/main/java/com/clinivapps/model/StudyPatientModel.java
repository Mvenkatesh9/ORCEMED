package com.clinivapps.model;

import java.util.List;

public class StudyPatientModel {
	private String patientId;
	private String systemPatId;
	private String serialNumber;
	private String fullName;
	private String initials;
	private String studyName;
	private String mobileNumber;
	private String email;
	private String protocolId;
	private String status;
	private String registeredDate;
	private String completedDate;
	private String startDate;
	private String endDate;
	private Integer patientDuration;
	private Integer trailSiteId;
	private Integer enrolledUserId;
	private String remarks;
	private String studyStatus;
	private String language;
	private String scrNumber;
	private String crfUrl;
	private String randNumber;
	private String medicationDate;
	List<CRFQuestionModel> crfQuestionModel;
	
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getProtocolId() {
		return protocolId;
	}
	public void setProtocolId(String protocolId) {
		this.protocolId = protocolId;
	}

	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getStudyName() {
		return studyName;
	}
	public void setStudyName(String studyName) {
		this.studyName = studyName;
	}
	
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public Integer getPatientDuration() {
		return patientDuration;
	}
	public void setPatientDuration(Integer patientDuration) {
		this.patientDuration = patientDuration;
	}
	public Integer getTrailSiteId() {
		return trailSiteId;
	}
	public void setTrailSiteId(Integer trailSiteId) {
		this.trailSiteId = trailSiteId;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public Integer getEnrolledUserId() {
		return enrolledUserId;
	}
	public void setEnrolledUserId(Integer enrolledUserId) {
		this.enrolledUserId = enrolledUserId;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getStudyStatus() {
		return studyStatus;
	}
	public void setStudyStatus(String studyStatus) {
		this.studyStatus = studyStatus;
	}
	public String getRegisteredDate() {
		return registeredDate;
	}
	public void setRegisteredDate(String registeredDate) {
		this.registeredDate = registeredDate;
	}
	public String getCompletedDate() {
		return completedDate;
	}
	public void setCompletedDate(String completedDate) {
		this.completedDate = completedDate;
	}

	public String getSerialNumber() {
		return serialNumber;
	}
	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}
	public List<CRFQuestionModel> getCrfQuestionModel() {
		return crfQuestionModel;
	}
	public void setCrfQuestionModel(List<CRFQuestionModel> crfQuestionModel) {
		this.crfQuestionModel = crfQuestionModel;
	}
	public String getInitials() {
		return initials;
	}
	public void setInitials(String initials) {
		this.initials = initials;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getScrNumber() {
		return scrNumber;
	}
	public void setScrNumber(String scrNumber) {
		this.scrNumber = scrNumber;
	}
	public String getRandNumber() {
		return randNumber;
	}
	public void setRandNumber(String randNumber) {
		this.randNumber = randNumber;
	}
	public String getCrfUrl() {
		return crfUrl;
	}
	public void setCrfUrl(String crfUrl) {
		this.crfUrl = crfUrl;
	}
	public String getMedicationDate() {
		return medicationDate;
	}
	public void setMedicationDate(String medicationDate) {
		this.medicationDate = medicationDate;
	}
	public String getSystemPatId() {
		return systemPatId;
	}
	public void setSystemPatId(String systemPatId) {
		this.systemPatId = systemPatId;
	}
	
}
