package com.clinivapps.model;

public class AEEmailReportModel {

	private String patientId;
	private String patientNumber;
	private String patientName;
	private String studyTitle;
	private String saeInitialDate;
	private String medicalTerm;
	private String saeDetails;
	private String fromDateMT;
	private String isOngoingMT;
	private String toDateMT;
	private String aeRelated;
	private String aeRelatedYes;
	private String invName;
	private String siteNumber;
	
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientNumber() {
		return patientNumber;
	}
	public void setPatientNumber(String patientNumber) {
		this.patientNumber = patientNumber;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getStudyTitle() {
		return studyTitle;
	}
	public void setStudyTitle(String studyTitle) {
		this.studyTitle = studyTitle;
	}

	public String getSaeInitialDate() {
		return saeInitialDate;
	}
	public void setSaeInitialDate(String saeInitialDate) {
		this.saeInitialDate = saeInitialDate;
	}
	
	public String getMedicalTerm() {
		return medicalTerm;
	}
	public void setMedicalTerm(String medicalTerm) {
		this.medicalTerm = medicalTerm;
	}
	public String getFromDateMT() {
		return fromDateMT;
	}
	public void setFromDateMT(String fromDateMT) {
		this.fromDateMT = fromDateMT;
	}
	
	public String getToDateMT() {
		return toDateMT;
	}
	public void setToDateMT(String toDateMT) {
		this.toDateMT = toDateMT;
	}
	
	public String getIsOngoingMT() {
		return isOngoingMT;
	}
	public void setIsOngoingMT(String isOngoingMT) {
		this.isOngoingMT = isOngoingMT;
	}
	public String getSaeDetails() {
		return saeDetails;
	}
	public void setSaeDetails(String saeDetails) {
		this.saeDetails = saeDetails;
	}
	public String getAeRelated() {
		return aeRelated;
	}
	public void setAeRelated(String aeRelated) {
		this.aeRelated = aeRelated;
	}
	public String getAeRelatedYes() {
		return aeRelatedYes;
	}
	public void setAeRelatedYes(String aeRelatedYes) {
		this.aeRelatedYes = aeRelatedYes;
	}
	public String getInvName() {
		return invName;
	}
	public void setInvName(String invName) {
		this.invName = invName;
	}
	public String getSiteNumber() {
		return siteNumber;
	}
	public void setSiteNumber(String siteNumber) {
		this.siteNumber = siteNumber;
	}
}
