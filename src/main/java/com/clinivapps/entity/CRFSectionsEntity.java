package com.clinivapps.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "c_crf_sections")
public class CRFSectionsEntity {

	private Integer sectionId;
	private Integer studySectionId;
	private Integer visitId;
	private String patientId;
	private String title;
	private Integer userId;
	private Date createdDate;
	private String sdvCheck;
	private Date sdvDate;
	private String dataLock;
	private Date lockDate;
	private String ipaddress;
	private String browser;
	private String reviewStatus;
	private Date reviewDate;
	private String reviewStatusDM;
	private Date reviewDateDM;
	
	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "ID", nullable = false)
	public Integer getSectionId() {
		return sectionId;
	}
	public void setSectionId(Integer sectionId) {
		this.sectionId = sectionId;
	}
	@Column(name = "CREATED_DATE")
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	
	@Column(name = "PATIENT_ID")
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	@Column(name = "USER_ID")
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	@Column(name = "STUDY_SECTION_ID")
	public Integer getStudySectionId() {
		return studySectionId;
	}
	public void setStudySectionId(Integer studySectionId) {
		this.studySectionId = studySectionId;
	}
	@Column(name = "TITLE")
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	@Column(name = "VISIT_ID")
	public Integer getVisitId() {
		return visitId;
	}
	public void setVisitId(Integer visitId) {
		this.visitId = visitId;
	}
	@Column(name = "SDV_CHECK")
	public String getSdvCheck() {
		return sdvCheck;
	}
	public void setSdvCheck(String sdvCheck) {
		this.sdvCheck = sdvCheck;
	}
	@Column(name = "SDV_DATE")
	public Date getSdvDate() {
		return sdvDate;
	}
	public void setSdvDate(Date sdvDate) {
		this.sdvDate = sdvDate;
	}
	@Column(name = "DATA_LOCK")
	public String getDataLock() {
		return dataLock;
	}
	public void setDataLock(String dataLock) {
		this.dataLock = dataLock;
	}
	@Column(name = "LOCK_DATE")
	public Date getLockDate() {
		return lockDate;
	}
	public void setLockDate(Date lockDate) {
		this.lockDate = lockDate;
	}
	@Column(name = "IP_ADDRESS")
	public String getIpaddress() {
		return ipaddress;
	}
	public void setIpaddress(String ipaddress) {
		this.ipaddress = ipaddress;
	}
	@Column(name = "BROWSER")
	public String getBrowser() {
		return browser;
	}
	public void setBrowser(String browser) {
		this.browser = browser;
	}
	@Column(name = "REVIEW_STATUS")
	public String getReviewStatus() {
		return reviewStatus;
	}
	public void setReviewStatus(String reviewStatus) {
		this.reviewStatus = reviewStatus;
	}
	@Column(name = "REVIEW_DATE")
	public Date getReviewDate() {
		return reviewDate;
	}
	public void setReviewDate(Date reviewDate) {
		this.reviewDate = reviewDate;
	}
	@Column(name = "REVIEW_STATUS_DM")
	public String getReviewStatusDM() {
		return reviewStatusDM;
	}
	public void setReviewStatusDM(String reviewStatusDM) {
		this.reviewStatusDM = reviewStatusDM;
	}
	@Column(name = "REVIEW_DATE_DM")
	public Date getReviewDateDM() {
		return reviewDateDM;
	}
	public void setReviewDateDM(Date reviewDateDM) {
		this.reviewDateDM = reviewDateDM;
	}
}
