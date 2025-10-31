package com.clinivapps.model;

import java.util.List;

public class VisitSectionModel {
	private Integer sectionId;
	private Integer userId;
	private String title;
	private String patientNumber;
	private String systemPatId;
	private String patientStatus;
	private String patientName;
	private String description;
	private String lockStatus;
	private String dataLock;
	private String sdvCheck;
	private Integer visitId;
	private List<VisitQuestionModel> questions;
	private List<CRFQuestionMedicationModel>tab1;
	private List<CRFQuestionMedicationModel>tab2;
	private List<CRFQuestionMedicationModel>tab3;
	private List<CRFQuestionMedicationModel>tab4;
	private List<CRFQuestionMedicationModel>tab5;
	private List<CRFQuestionMedicationModel>tab6;
	private List<CRFQuestionMedicationModel>tab7;
	private List<CRFQuestionMedicationModel>tab8;
	
	public Integer getSectionId() {
		return sectionId;
	}
	public void setSectionId(Integer sectionId) {
		this.sectionId = sectionId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public List<VisitQuestionModel> getQuestions() {
		return questions;
	}
	public void setQuestions(List<VisitQuestionModel> questions) {
		this.questions = questions;
	}
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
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
	public String getPatientStatus() {
		return patientStatus;
	}
	public void setPatientStatus(String patientStatus) {
		this.patientStatus = patientStatus;
	}
	public String getLockStatus() {
		return lockStatus;
	}
	public void setLockStatus(String lockStatus) {
		this.lockStatus = lockStatus;
	}
	public String getDataLock() {
		return dataLock;
	}
	public void setDataLock(String dataLock) {
		this.dataLock = dataLock;
	}
	public String getSdvCheck() {
		return sdvCheck;
	}
	public void setSdvCheck(String sdvCheck) {
		this.sdvCheck = sdvCheck;
	}
	public Integer getVisitId() {
		return visitId;
	}
	public void setVisitId(Integer visitId) {
		this.visitId = visitId;
	}
	public String getSystemPatId() {
		return systemPatId;
	}
	public void setSystemPatId(String systemPatId) {
		this.systemPatId = systemPatId;
	}
	public List<CRFQuestionMedicationModel> getTab1() {
		return tab1;
	}
	public void setTab1(List<CRFQuestionMedicationModel> tab1) {
		this.tab1 = tab1;
	}
	public List<CRFQuestionMedicationModel> getTab2() {
		return tab2;
	}
	public void setTab2(List<CRFQuestionMedicationModel> tab2) {
		this.tab2 = tab2;
	}
	public List<CRFQuestionMedicationModel> getTab3() {
		return tab3;
	}
	public void setTab3(List<CRFQuestionMedicationModel> tab3) {
		this.tab3 = tab3;
	}
	public List<CRFQuestionMedicationModel> getTab4() {
		return tab4;
	}
	public void setTab4(List<CRFQuestionMedicationModel> tab4) {
		this.tab4 = tab4;
	}
	public List<CRFQuestionMedicationModel> getTab5() {
		return tab5;
	}
	public void setTab5(List<CRFQuestionMedicationModel> tab5) {
		this.tab5 = tab5;
	}
	public List<CRFQuestionMedicationModel> getTab6() {
		return tab6;
	}
	public void setTab6(List<CRFQuestionMedicationModel> tab6) {
		this.tab6 = tab6;
	}
	public List<CRFQuestionMedicationModel> getTab7() {
		return tab7;
	}
	public void setTab7(List<CRFQuestionMedicationModel> tab7) {
		this.tab7 = tab7;
	}
	public List<CRFQuestionMedicationModel> getTab8() {
		return tab8;
	}
	public void setTab8(List<CRFQuestionMedicationModel> tab8) {
		this.tab8 = tab8;
	}
	
}
