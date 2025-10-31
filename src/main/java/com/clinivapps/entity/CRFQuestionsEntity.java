package com.clinivapps.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "c_crf_questions")
public class CRFQuestionsEntity {

	private Integer id;
	private Integer userId;  
	private String patientId;
	private Integer questionId;
	private Integer sectionId;
	private Integer categoryId;
	private String answer;
	private String remarks;
	private Date createdDate;
	private String reviewStatus;
	private Date reviewDate;
	private String reviewStatusDM;
	private Date reviewDateDM;
	private String sdvCheck;
	private Date sdvDate;
	
	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "ID", nullable = false)
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	@Column(name = "USER_ID")
	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	@Column(name = "QUESTION_ID")
	public Integer getQuestionId() {
		return questionId;
	}
	public void setQuestionId(Integer questionId) {
		this.questionId = questionId;
	}
	
	@Column(name = "ANSWER")
	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}
	@Column(name = "REMARKS")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	@Column(name = "CATEGORY_ID")
	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}
	@Column(name = "SECTION_ID")
	public Integer getSectionId() {
		return sectionId;
	}

	public void setSectionId(Integer sectionId) {
		this.sectionId = sectionId;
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
