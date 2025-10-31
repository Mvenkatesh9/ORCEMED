package com.clinivapps.model;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;

import org.springframework.web.multipart.MultipartFile;

import com.clinivapps.entity.TrailSiteEntity;

public class StudyModel {
	private Integer studyId;
	private String studyName;
	private String startDate;
	private String endDate;
	private Date createdDate;
	private String therapeuticIds;
	private String therapeuticNames;
	private String studyShortName;
	private String studyBannerURL;
	private String protocolNumber;
	private String principalInvestigator;
	private String userStatus;
	private Integer patientDuration;
	private String trailSiteName;
	private String siteCode;
	private List<TrailSiteEntity>trailSites;
	private Integer trailSiteId;
	private String studyStatus;
	private String sponsor;
	private Integer queryCount;
	
	public String getTherapeuticNames() {
		return therapeuticNames;
	}
	public void setTherapeuticNames(String therapeuticNames) {
		this.therapeuticNames = therapeuticNames;
	}
	public Integer getStudyId() {
		return studyId;
	}
	public void setStudyId(Integer studyId) {
		this.studyId = studyId;
	}
	public String getStudyName() {
		return studyName;
	}
	public void setStudyName(String studyName) {
		this.studyName = studyName;
	}
	
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	public String getTherapeuticIds() {
		return therapeuticIds;
	}
	public void setTherapeuticIds(String therapeuticIds) {
		this.therapeuticIds = therapeuticIds;
	}
	public String getStudyShortName() {
		return studyShortName;
	}
	public void setStudyShortName(String studyShortName) {
		this.studyShortName = studyShortName;
	}

	public String getStudyBannerURL() {
		return studyBannerURL;
	}
	public void setStudyBannerURL(String studyBannerURL) {
		this.studyBannerURL = studyBannerURL;
	}
	public String getProtocolNumber() {
		return protocolNumber;
	}
	public void setProtocolNumber(String protocolNumber) {
		this.protocolNumber = protocolNumber;
	}
	public String getUserStatus() {
		return userStatus;
	}
	public void setUserStatus(String userStatus) {
		this.userStatus = userStatus;
	}
	public Integer getPatientDuration() {
		return patientDuration;
	}
	public void setPatientDuration(Integer patientDuration) {
		this.patientDuration = patientDuration;
	}
	
	public List<TrailSiteEntity> getTrailSites() {
		return trailSites;
	}
	public void setTrailSites(List<TrailSiteEntity> trailSites) {
		this.trailSites = trailSites;
	}
	public String getTrailSiteName() {
		return trailSiteName;
	}
	public void setTrailSiteName(String trailSiteName) {
		this.trailSiteName = trailSiteName;
	}
	public String getPrincipalInvestigator() {
		return principalInvestigator;
	}
	public void setPrincipalInvestigator(String principalInvestigator) {
		this.principalInvestigator = principalInvestigator;
	}
	public Integer getTrailSiteId() {
		return trailSiteId;
	}
	public void setTrailSiteId(Integer trailSiteId) {
		this.trailSiteId = trailSiteId;
	}
	public String getStudyStatus() {
		return studyStatus;
	}
	public void setStudyStatus(String studyStatus) {
		this.studyStatus = studyStatus;
	}
	public String getSponsor() {
		return sponsor;
	}
	public void setSponsor(String sponsor) {
		this.sponsor = sponsor;
	}
	public Integer getQueryCount() {
		return queryCount;
	}
	public void setQueryCount(Integer queryCount) {
		this.queryCount = queryCount;
	}
	public String getSiteCode() {
		return siteCode;
	}
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}
}
