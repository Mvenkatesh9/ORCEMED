package com.clinivapps.entity;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "c_master_trail_sites")
public class SponsorTrailSiteEntity {
	private Integer id;
	private String siteCode;
	private String siteName;
	private String address;
	private String city;
	private String hq;
	private String area;
	private String region;
	private String state;
	private String zone;
	private String invName;
	private String invMobile;
	private String invEmailId;
	private String invQualification;
	private String invSpeciality;
	private String invRegNumber;
	private String invEmailStatus;
	private Date invEmailDate;
	private String invMobileStatus;
	private String clinivRemarks;
	private String sponsorRemarks;
	private String drName;
	private String speciality;
	private Date createdDate;

	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "ID")
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}
	
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	@Column(name = "CREATED_DATE")
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	
	@Column(name = "SITE_CODE")
	public String getSiteCode() {
		return siteCode;
	}
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}
	@Column(name = "STATE")
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	@Column(name = "ZONE")
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
	}
	@Column(name = "ADDRESS")
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Column(name = "INV_NAME")
	public String getInvName() {
		return invName;
	}
	public void setInvName(String invName) {
		this.invName = invName;
	}
	@Column(name = "INV_MOBILE")
	public String getInvMobile() {
		return invMobile;
	}
	public void setInvMobile(String invMobile) {
		this.invMobile = invMobile;
	}
	@Column(name = "INV_EMAIL_ID")
	public String getInvEmailId() {
		return invEmailId;
	}
	public void setInvEmailId(String invEmailId) {
		this.invEmailId = invEmailId;
	}
	@Column(name = "INV_QUALIFICATION")
	public String getInvQualification() {
		return invQualification;
	}
	public void setInvQualification(String invQualification) {
		this.invQualification = invQualification;
	}
	@Column(name = "INV_REG_NUMBER")
	public String getInvRegNumber() {
		return invRegNumber;
	}
	public void setInvRegNumber(String invRegNumber) {
		this.invRegNumber = invRegNumber;
	}
	
	@Column(name = "INV_EMAIL_STATUS")
	public String getInvEmailStatus() {
		return invEmailStatus;
	}
	public void setInvEmailStatus(String invEmailStatus) {
		this.invEmailStatus = invEmailStatus;
	}
	@Column(name = "INV_EMAIL_DATE")
	public Date getInvEmailDate() {
		return invEmailDate;
	}
	public void setInvEmailDate(Date invEmailDate) {
		this.invEmailDate = invEmailDate;
	}
	@Column(name = "INV_MOBILE_STATUS")
	public String getInvMobileStatus() {
		return invMobileStatus;
	}
	public void setInvMobileStatus(String invMobileStatus) {
		this.invMobileStatus = invMobileStatus;
	}
	@Column(name = "CLINIV_REMARKS")
	public String getClinivRemarks() {
		return clinivRemarks;
	}
	public void setClinivRemarks(String clinivRemarks) {
		this.clinivRemarks = clinivRemarks;
	}
	
	@Column(name = "CITY")
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Column(name = "HQ")
	public String getHq() {
		return hq;
	}
	public void setHq(String hq) {
		this.hq = hq;
	}
	@Column(name = "AREA")
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	@Column(name = "REGION")
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	@Column(name = "INV_SPECIALITY")
	public String getInvSpeciality() {
		return invSpeciality;
	}
	public void setInvSpeciality(String invSpeciality) {
		this.invSpeciality = invSpeciality;
	}
	@Column(name = "DR_NAME")
	public String getDrName() {
		return drName;
	}
	public void setDrName(String drName) {
		this.drName = drName;
	}
	@Column(name = "SPECIALITY")
	public String getSpeciality() {
		return speciality;
	}
	public void setSpeciality(String speciality) {
		this.speciality = speciality;
	}
	@Column(name = "SPONSOR_REMARKS")
	public String getSponsorRemarks() {
		return sponsorRemarks;
	}
	public void setSponsorRemarks(String sponsorRemarks) {
		this.sponsorRemarks = sponsorRemarks;
	}
	
	
}
