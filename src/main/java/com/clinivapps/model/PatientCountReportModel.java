package com.clinivapps.model;


public class PatientCountReportModel {

	
	private String siteCode;
	private String siteName;
	private String doctorName;
	private Integer submittedPatientCount;
	private Integer approvedPatientCount;
	
	public String getSiteCode() {
		return siteCode;
	}
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}
	public Integer getSubmittedPatientCount() {
		return submittedPatientCount;
	}
	public void setSubmittedPatientCount(Integer submittedPatientCount) {
		this.submittedPatientCount = submittedPatientCount;
	}
	public Integer getApprovedPatientCount() {
		return approvedPatientCount;
	}
	public void setApprovedPatientCount(Integer approvedPatientCount) {
		this.approvedPatientCount = approvedPatientCount;
	}
	public String getSiteName() {
		return siteName;
	}
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	
	
	
}
