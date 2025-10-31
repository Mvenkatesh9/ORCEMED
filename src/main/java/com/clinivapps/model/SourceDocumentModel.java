package com.clinivapps.model;


public class SourceDocumentModel {
	private Integer docId;
	private Integer userId;
	private Integer visitId;
	private Integer sectionId;
	private String createdDate;
	private String fileUrl;
	private String orgFileUrl;
	private String title;
	private String fileType;
	private String orgFileType;
	private String patientId;
	private String status;	
	private String sectionName;	

	public Integer getDocId() {
		return docId;
	}
	public void setDocId(Integer docId) {
		this.docId = docId;
	}
	public String getFileUrl() {
		return fileUrl;
	}
	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getFileType() {
		return fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getOrgFileUrl() {
		return orgFileUrl;
	}
	public void setOrgFileUrl(String orgFileUrl) {
		this.orgFileUrl = orgFileUrl;
	}
	public Integer getVisitId() {
		return visitId;
	}
	public void setVisitId(Integer visitId) {
		this.visitId = visitId;
	}
	public String getOrgFileType() {
		return orgFileType;
	}
	public void setOrgFileType(String orgFileType) {
		this.orgFileType = orgFileType;
	}
	public Integer getSectionId() {
		return sectionId;
	}
	public void setSectionId(Integer sectionId) {
		this.sectionId = sectionId;
	}
	public String getSectionName() {
		return sectionName;
	}
	public void setSectionName(String sectionName) {
		this.sectionName = sectionName;
	}
	
}
