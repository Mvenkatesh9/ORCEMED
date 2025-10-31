package com.clinivapps.model;


public class PatientProfileModel {
	private String patientId;
	private String systemPatId;
	private String fullName;
	private String initials;
	private String serialNumber;
	private String gender;
	private String age;
	private String status;
	private String mobileNumber;
	private String email;
	private String joinedDate;
	private Integer enrolledUserId;
	private String language;
	private String medicationDate;
	private String randDate;
	private String crfUrl;
	
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getJoinedDate() {
		return joinedDate;
	}
	public void setJoinedDate(String joinedDate) {
		this.joinedDate = joinedDate;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getSerialNumber() {
		return serialNumber;
	}
	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}
	
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Integer getEnrolledUserId() {
		return enrolledUserId;
	}
	public void setEnrolledUserId(Integer enrolledUserId) {
		this.enrolledUserId = enrolledUserId;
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
	public String getRandDate() {
		return randDate;
	}
	public void setRandDate(String randDate) {
		this.randDate = randDate;
	}	
	
}
