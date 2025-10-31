package com.clinivapps.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "c_study")
public class StudyEntity {

	private Integer studyId;
	private String studyName;
	private Date startDate;
	private Date endDate;
	private Date createdDate;
	private String therapeuticIds;
	private String studyShortName;
	private String principalInvestogator;
	private String studyBannerURL;
	private String protocolNumber;
	private Integer patientDuration;
	private String studyStatus;
	private String sponsor;

	public StudyEntity() {
	}
	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "ID", nullable = false)
	public Integer getStudyId() {
		return studyId;
	}

	public void setStudyId(Integer studyId) {
		this.studyId = studyId;
	}
	
	@Column(name = "STUDY_NAME")
	public String getStudyName() {
		return studyName;
	}

	public void setStudyName(String studyName) {
		this.studyName = studyName;
	}
	
	@Column(name = "START_DATE")
	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	
	@Column(name = "END_DATE")
	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	@Column(name = "CREATED_DATE")
	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	@Column(name = "THERAPEUTIC_IDS")
	public String getTherapeuticIds() {
		return therapeuticIds;
	}

	public void setTherapeuticIds(String therapeuticIds) {
		this.therapeuticIds = therapeuticIds;
	}

	@Column(name = "STUDY_SHORT_NAME")
	public String getStudyShortName() {
		return studyShortName;
	}
	public void setStudyShortName(String studyShortName) {
		this.studyShortName = studyShortName;
	}
	@Column(name = "STUDY_BANNER_URL")
	public String getStudyBannerURL() {
		return studyBannerURL;
	}
	public void setStudyBannerURL(String studyBannerURL) {
		this.studyBannerURL = studyBannerURL;
	}
	@Column(name = "PROTOCOL_NUMBER")
	public String getProtocolNumber() {
		return protocolNumber;
	}
	public void setProtocolNumber(String protocolNumber) {
		this.protocolNumber = protocolNumber;
	}
	@Column(name = "PATIENT_DURATION")
	public Integer getPatientDuration() {
		return patientDuration;
	}
	public void setPatientDuration(Integer patientDuration) {
		this.patientDuration = patientDuration;
	}
	
	@Column(name = "PI_NAME")
	public String getPrincipalInvestogator() {
		return principalInvestogator;
	}
	public void setPrincipalInvestogator(String principalInvestogator) {
		this.principalInvestogator = principalInvestogator;
	}

	@Column(name = "STATUS")
	public String getStudyStatus() {
		return studyStatus;
	}
	public void setStudyStatus(String studyStatus) {
		this.studyStatus = studyStatus;
	}
	
	@Column(name = "SPONSOR")
	public String getSponsor() {
		return sponsor;
	}
	public void setSponsor(String sponsor) {
		this.sponsor = sponsor;
	}


}
