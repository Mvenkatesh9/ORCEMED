package com.clinivapps.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import static javax.persistence.GenerationType.IDENTITY;

import javax.persistence.CascadeType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;


@Entity
@Table(name = "c_user", uniqueConstraints = { @UniqueConstraint(columnNames = "ID"), 
		@UniqueConstraint(columnNames = "DP_ID") })
public class UserEntity implements java.io.Serializable {

	private Integer userId;
	private UserSecurityEntity security;
	private Integer role;
	private String fullName;
	private String mobileNo;
	private String emailId;
	private String status;
	private DisplayPictureEntity displayPicture;	
	
	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "ID", nullable = false)
	public Integer getUserId() {
		return this.userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	@OneToOne(cascade=CascadeType.ALL,fetch=FetchType.EAGER)
    @JoinColumn(name="SECURITY_ID",nullable=false,unique=true)
	public UserSecurityEntity getSecurity() {
		return this.security;
	}

	public void setSecurity(UserSecurityEntity security) {
		this.security = security;
	}

	@Column(name = "ROLE_ID")
	public Integer getRole() {
		return this.role;
	}

	public void setRole(Integer role) {
		this.role = role;
	}
	@Column(name = "FULL_NAME")
	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	@Column(name = "MOBILE_NO")
	public String getMobileNo() {
		return this.mobileNo;
	}	

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	@Column(name = "EMAIL_ID")
	public String getEmailId() {
		return this.emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	@OneToOne(cascade=CascadeType.ALL,fetch=FetchType.LAZY)
    @JoinColumn(name="DP_ID",nullable=false,unique=true)
	public DisplayPictureEntity getDisplayPicture() {
		return this.displayPicture;
	}

	public void setDisplayPicture(DisplayPictureEntity dp) {
		this.displayPicture = dp;
	}
	@Column(name = "STATUS")
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}


	
}


