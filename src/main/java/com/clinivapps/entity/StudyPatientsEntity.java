package com.clinivapps.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "c_study_patients")
public class StudyPatientsEntity {

	private Integer id;
	private String patientId;
	private String systemPatId;
	private String serialNumber;
	private String initials;
	private String status;
	private Integer trailSiteId;
	private Integer enrolledUserId;
	private String remarks;
	private String email;
	private String mobile;
	private Date registeredDate;
	private Date completedDate;
	private String lockStatus;
	private Date lockDate;
	private String language;
	private String scrNumber;
	private String randNumber;
	private Date scrDate;
	private Date randDate;
	private String fileUrl;
	private Date medicationDate;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "ID", nullable = false)
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	@Column(name = "PATIENT_ID")
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	
	@Column(name = "STATUS")
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	@Column(name = "TRAIL_SITE_ID")
	public Integer getTrailSiteId() {
		return trailSiteId;
	}
	public void setTrailSiteId(Integer trailSiteId) {
		this.trailSiteId = trailSiteId;
	}

	@Column(name = "ENROLLED_USER_ID")
	public Integer getEnrolledUserId() {
		return enrolledUserId;
	}
	public void setEnrolledUserId(Integer enrolledUserId) {
		this.enrolledUserId = enrolledUserId;
	}
	
	@Column(name = "REMARKS")
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Column(name = "REGISTERED_DATE")
	public Date getRegisteredDate() {
		return registeredDate;
	}
	public void setRegisteredDate(Date registeredDate) {
		this.registeredDate = registeredDate;
	}

	@Column(name = "COMPLETED_DATE")
	public Date getCompletedDate() {
		return completedDate;
	}
	public void setCompletedDate(Date completedDate) {
		this.completedDate = completedDate;
	}
	
	@Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}
	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}
	@Column(name = "INITIALS")
	public String getInitials() {
		return initials;
	}
	public void setInitials(String initials) {
		this.initials = initials;
	}
	@Column(name = "LOCK_STATUS")
	public String getLockStatus() {
		return lockStatus;
	}
	public void setLockStatus(String lockStatus) {
		this.lockStatus = lockStatus;
	}
	@Column(name = "LOCK_DATE")
	public Date getLockDate() {
		return lockDate;
	}
	public void setLockDate(Date lockDate) {
		this.lockDate = lockDate;
	}
	@Column(name = "EMAIL_ID")
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Column(name = "MOBILE_NUMBER")
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	@Column(name = "LANGUAGE")
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	@Column(name = "SCR_NUMBER")
	public String getScrNumber() {
		return scrNumber;
	}
	public void setScrNumber(String scrNumber) {
		this.scrNumber = scrNumber;
	}
	@Column(name = "RAND_NUMBER")
	public String getRandNumber() {
		return randNumber;
	}
	public void setRandNumber(String randNumber) {
		this.randNumber = randNumber;
	}
	@Column(name = "SCR_DATE")
	public Date getScrDate() {
		return scrDate;
	}
	public void setScrDate(Date scrDate) {
		this.scrDate = scrDate;
	}
	@Column(name = "RAND_DATE")
	public Date getRandDate() {
		return randDate;
	}
	public void setRandDate(Date randDate) {
		this.randDate = randDate;
	}
	@Column(name = "CRF_URL")
	public String getFileUrl() {
		return fileUrl;
	}
	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}
	@Column(name = "MEDICATION_DATE")
	public Date getMedicationDate() {
		return medicationDate;
	}
	public void setMedicationDate(Date medicationDate) {
		this.medicationDate = medicationDate;
	}
	@Column(name = "SYSTEM_PAT_ID")
	public String getSystemPatId() {
		return systemPatId;
	}
	public void setSystemPatId(String systemPatId) {
		this.systemPatId = systemPatId;
	}
}
