package com.clinivapps.model;

import java.util.Date;

public class CRFQuestionMedicationModel {

	private Integer id;
	private Integer userId;  
	private Integer categoryId;  
	private String patientId;
	private String category;
	private String medical; // Drug Name or Brand Name
	private String disease; // Dose or Daily Dose
	private String hisStatus; // Dose or Daily Dose
	private String startDate;
	private String stopDate;
	private String createdDate;
	private String location; 
	private String wagner; 
	private String level; 
	private String foot; 
	private String test; 
	private String result; 
	private String unit; 
	private String range; 
	private String clinical; 
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Integer getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}
	public String getMedical() {
		return medical;
	}
	public void setMedical(String medical) {
		this.medical = medical;
	}
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
	public String getHisStatus() {
		return hisStatus;
	}
	public void setHisStatus(String hisStatus) {
		this.hisStatus = hisStatus;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getStopDate() {
		return stopDate;
	}
	public void setStopDate(String stopDate) {
		this.stopDate = stopDate;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getWagner() {
		return wagner;
	}
	public void setWagner(String wagner) {
		this.wagner = wagner;
	}
	public String getLevel() {
		return level;
	}
	public void setLevel(String level) {
		this.level = level;
	}
	public String getFoot() {
		return foot;
	}
	public void setFoot(String foot) {
		this.foot = foot;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public String getClinical() {
		return clinical;
	}
	public void setClinical(String clinical) {
		this.clinical = clinical;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getTest() {
		return test;
	}
	public void setTest(String test) {
		this.test = test;
	}
	public String getRange() {
		return range;
	}
	public void setRange(String range) {
		this.range = range;
	}
	
}