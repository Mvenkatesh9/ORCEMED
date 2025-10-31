package com.clinivapps.model;

public class QuestionModel {

	private Integer questionId;
	private String length;
	private Integer sectionId;
	private Boolean required;
	private String questionTitle;
	private String headerTitle;
	private String questionType;
	private String questionComments;
	private String answer;
	private String options;
	private String createdDate;
	private String visibility;
	private String visibleOptions;
	private String requiredOptions;
	private String sdtm;
	private Integer header;
	private Integer position;
	private Integer previousIP;
	private String supportAns;
	private String noteText;
	
	public Integer getQuestionId() {
		return questionId;
	}
	public String getOptions() {
		return options;
	}
	public void setOptions(String options) {
		this.options = options;
	}
	public void setQuestionId(Integer questionId) {
		this.questionId = questionId;
	}

	public String getAnswer() {
		return answer;
	}
	public void setAnswer(String answer) {
		this.answer = answer;
	}
	public Integer getSectionId() {
		return sectionId;
	}
	public void setSectionId(Integer sectionId) {
		this.sectionId = sectionId;
	}
	public String getQuestionTitle() {
		return questionTitle;
	}
	public void setQuestionTitle(String questionTitle) {
		this.questionTitle = questionTitle;
	}
	public String getQuestionType() {
		return questionType;
	}
	public void setQuestionType(String questionType) {
		this.questionType = questionType;
	}
	public String getQuestionComments() {
		return questionComments;
	}
	public void setQuestionComments(String questionComments) {
		this.questionComments = questionComments;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getLength() {
		return length;
	}
	public void setLength(String length) {
		this.length = length;
	}
	public Boolean getRequired() {
		return required;
	}
	public void setRequired(Boolean required) {
		this.required = required;
	}
	public String getVisibility() {
		return visibility;
	}
	public void setVisibility(String visibility) {
		this.visibility = visibility;
	}
	public String getVisibleOptions() {
		return visibleOptions;
	}
	public void setVisibleOptions(String visibleOptions) {
		this.visibleOptions = visibleOptions;
	}
	public String getHeaderTitle() {
		return headerTitle;
	}
	public void setHeaderTitle(String headerTitle) {
		this.headerTitle = headerTitle;
	}
	public Integer getHeader() {
		return header;
	}
	public void setHeader(Integer header) {
		this.header = header;
	}
	public String getSdtm() {
		return sdtm;
	}
	public void setSdtm(String sdtm) {
		this.sdtm = sdtm;
	}
	public String getRequiredOptions() {
		return requiredOptions;
	}
	public void setRequiredOptions(String requiredOptions) {
		this.requiredOptions = requiredOptions;
	}
	public Integer getPosition() {
		return position;
	}
	public void setPosition(Integer position) {
		this.position = position;
	}
	public Integer getPreviousIP() {
		return previousIP;
	}
	public void setPreviousIP(Integer previousIP) {
		this.previousIP = previousIP;
	}
	public String getSupportAns() {
		return supportAns;
	}
	public void setSupportAns(String supportAns) {
		this.supportAns = supportAns;
	}
	public String getNoteText() {
		return noteText;
	}
	public void setNoteText(String noteText) {
		this.noteText = noteText;
	}
}

