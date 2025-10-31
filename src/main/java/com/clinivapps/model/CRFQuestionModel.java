package com.clinivapps.model;

import java.util.List;

public class CRFQuestionModel {

	private Integer id;
	private Integer questionId;
	private Integer userId;
	private Integer visitId;
	private Integer categoryId;
	private String patientId;
	private String systemPatId;
	private String initials;
	private Integer siteId;
	private Integer studyId;
	private Integer sectionId;
	private String answer;
	private String remarks;
	private String createdDate;
	private String questionType;
	private String questionTitle;
	private String title;
	private String options;
	private String visitName;
	private String patientName;
	private String language;
	private String scrNumber;
	private String randomNumber;
	private String ipAddress;
	private String browser;
	private String sdtm;
	private List<CRFQuestionMedicationModel>medication;
	private List<CRFQuestionMedicationModel>medication2;
	private List<CRFQuestionMedicationModel>medication3;
	
	public String getSystemPatId() {
		return systemPatId;
	}

	public void setSystemPatId(String systemPatId) {
		this.systemPatId = systemPatId;
	}

	private List<CRFQuestionModel> answers;
	
	public Integer getQuestionId() {
		return questionId;
	}
	
	public void setQuestionId(Integer questionId) {
		this.questionId = questionId;
	}
	
	public Integer getSectionId() {
		return sectionId;
	}
	public void setSectionId(Integer sectionId) {
		this.sectionId = sectionId;
	}
	
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public Integer getStudyId() {
		return studyId;
	}
	public void setStudyId(Integer studyId) {
		this.studyId = studyId;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Integer getVisitId() {
		return visitId;
	}

	public void setVisitId(Integer visitId) {
		this.visitId = visitId;
	}

	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public Integer getSiteId() {
		return siteId;
	}

	public void setSiteId(Integer siteId) {
		this.siteId = siteId;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public String getQuestionType() {
		return questionType;
	}

	public void setQuestionType(String questionType) {
		this.questionType = questionType;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public List<CRFQuestionModel> getAnswers() {
		return answers;
	}

	public void setAnswers(List<CRFQuestionModel> answers) {
		this.answers = answers;
	}

	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	public String getVisitName() {
		return visitName;
	}

	public void setVisitName(String visitName) {
		this.visitName = visitName;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getBrowser() {
		return browser;
	}

	public void setBrowser(String browser) {
		this.browser = browser;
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

	public String getRandomNumber() {
		return randomNumber;
	}

	public void setRandomNumber(String randomNumber) {
		this.randomNumber = randomNumber;
	}

	public String getQuestionTitle() {
		return questionTitle;
	}

	public void setQuestionTitle(String questionTitle) {
		this.questionTitle = questionTitle;
	}

	public String getSdtm() {
		return sdtm;
	}

	public void setSdtm(String sdtm) {
		this.sdtm = sdtm;
	}

	public String getInitials() {
		return initials;
	}

	public void setInitials(String initials) {
		this.initials = initials;
	}

	public List<CRFQuestionMedicationModel> getMedication() {
		return medication;
	}

	public void setMedication(List<CRFQuestionMedicationModel> medication) {
		this.medication = medication;
	}

	public List<CRFQuestionMedicationModel> getMedication2() {
		return medication2;
	}

	public void setMedication2(List<CRFQuestionMedicationModel> medication2) {
		this.medication2 = medication2;
	}

	public List<CRFQuestionMedicationModel> getMedication3() {
		return medication3;
	}

	public void setMedication3(List<CRFQuestionMedicationModel> medication3) {
		this.medication3 = medication3;
	}
	
}