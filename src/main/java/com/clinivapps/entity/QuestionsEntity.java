package com.clinivapps.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;

import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "c_questions")
public class QuestionsEntity {

	private Integer questionId;
	private String length;
	private Integer sectionId;
	private String questionTitle;
	private String questionType;
	private String questionComments;
	private String options;
	private Boolean required;
	private Date createdDate;
	private String visibility;
	private String visibleOptions;
	private String reqOptions;
	private Integer header;
	private Integer position;
	private String headerTitle;
	private String sdtm;
	private String queryText;
	private String noteText;
	
	@Id
	@GeneratedValue(strategy = IDENTITY)
	@Column(name = "ID", nullable = false)
	public Integer getQuestionId() {
		return questionId;
	}

	public void setQuestionId(Integer questionId) {
		this.questionId = questionId;
	}


	@Column(name = "TITLE")
	public String getQuestionTitle() {
		return questionTitle;
	}

	public void setQuestionTitle(String questionTitle) {
		this.questionTitle = questionTitle;
	}

	@Column(name = "OPTIONS")
	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	@Column(name = "TYPE")
	public String getQuestionType() {
		return questionType;
	}

	public void setQuestionType(String questionType) {
		this.questionType = questionType;
	}

	@Column(name = "SECTION_ID")
	public Integer getSectionId() {
		return sectionId;
	}

	public void setSectionId(Integer sectionId) {
		this.sectionId = sectionId;
	}
	
	@Column(name = "COMMENTS")
	public String getQuestionComments() {
		return questionComments;
	}	

	public void setQuestionComments(String questionComments) {
		this.questionComments = questionComments;
	}

	@Column(name = "CREATED_DATE")
	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	@Column(name = "LENGTH")
	public String getLength() {
		return length;
	}

	public void setLength(String length) {
		this.length = length;
	}
	@Column(name = "REQUIRED")
	public Boolean getRequired() {
		return required;
	}

	public void setRequired(Boolean required) {
		this.required = required;
	}
	@Column(name = "VISIBILITY")
	public String getVisibility() {
		return visibility;
	}

	public void setVisibility(String visibility) {
		this.visibility = visibility;
	}
	@Column(name = "VISIBLE_POSITIONS")
	public String getVisibleOptions() {
		return visibleOptions;
	}

	public void setVisibleOptions(String visibleOptions) {
		this.visibleOptions = visibleOptions;
	}
	@Column(name = "HEADER")
	public Integer getHeader() {
		return header;
	}

	public void setHeader(Integer header) {
		this.header = header;
	}
	@Column(name = "HEADER_TITLE")
	public String getHeaderTitle() {
		return headerTitle;
	}

	public void setHeaderTitle(String headerTitle) {
		this.headerTitle = headerTitle;
	}
	@Column(name = "SDTM")
	public String getSdtm() {
		return sdtm;
	}

	public void setSdtm(String sdtm) {
		this.sdtm = sdtm;
	}
	@Column(name = "REQ_OPTIONS")
	public String getReqOptions() {
		return reqOptions;
	}

	public void setReqOptions(String reqOptions) {
		this.reqOptions = reqOptions;
	}
	@Column(name = "POSITION")
	public Integer getPosition() {
		return position;
	}

	public void setPosition(Integer position) {
		this.position = position;
	}
	@Column(name = "QUERY_TEXT")
	public String getQueryText() {
		return queryText;
	}

	public void setQueryText(String queryText) {
		this.queryText = queryText;
	}
	@Column(name = "NOTE_TEXT")
	public String getNoteText() {
		return noteText;
	}

	public void setNoteText(String noteText) {
		this.noteText = noteText;
	}
	
}