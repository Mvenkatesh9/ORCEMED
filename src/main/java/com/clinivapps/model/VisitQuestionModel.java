package com.clinivapps.model;

import java.util.List;

public class VisitQuestionModel {

	private Integer questionId;
	private Integer sectionId;
	private Integer categoryId;
	private String length;
	private String questionTitle;
	private String questionType;
	private String questionComments;
	private String options;
	private String query;
	private String answer;
	private String remarks;
	private Boolean required;
	private String visibility;
	private String sdtm;
	private String visibleOptions;
	private String requiredOptions;
	private String headerTitle;
	private Integer header;
	private String noteText;
	private Integer position;
	private String questionHindi;
	private String questionMarathi;
	private String optionsHindi;
	private String optionsMarathi;
	private String headerTitleHindi;
	private String headerTitleMarathi;
	private String supportAns;
	private Integer previousIP;
	private Integer queryId;
	private String queryText;
	private String queryStatus;
	private String sdvCheck;
	private String sdvDate;
	private String reviewStatus;
	private String reviewDate;
	private String reviewStatusDM;
	private String reviewDateDM;
	private List<CRFQuestionMedicationModel>medication;
	private List<CRFQuestionMedicationModel>medication2;
	private List<CRFQuestionMedicationModel>medication3;
	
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
	public String getAnswer() {
		return answer;
	}
	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public Boolean getRequired() {
		return required;
	}
	public void setRequired(Boolean required) {
		this.required = required;
	}
	public String getLength() {
		return length;
	}
	public void setLength(String length) {
		this.length = length;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	public String getQuery() {
		return query;
	}
	public void setQuery(String query) {
		this.query = query;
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
	public String getQuestionHindi() {
		return questionHindi;
	}
	public void setQuestionHindi(String questionHindi) {
		this.questionHindi = questionHindi;
	}
	public String getQuestionMarathi() {
		return questionMarathi;
	}
	public void setQuestionMarathi(String questionMarathi) {
		this.questionMarathi = questionMarathi;
	}
	public String getOptionsHindi() {
		return optionsHindi;
	}
	public void setOptionsHindi(String optionsHindi) {
		this.optionsHindi = optionsHindi;
	}
	public String getOptionsMarathi() {
		return optionsMarathi;
	}
	public void setOptionsMarathi(String optionsMarathi) {
		this.optionsMarathi = optionsMarathi;
	}
	public String getHeaderTitleHindi() {
		return headerTitleHindi;
	}
	public void setHeaderTitleHindi(String headerTitleHindi) {
		this.headerTitleHindi = headerTitleHindi;
	}
	public String getHeaderTitleMarathi() {
		return headerTitleMarathi;
	}
	public void setHeaderTitleMarathi(String headerTitleMarathi) {
		this.headerTitleMarathi = headerTitleMarathi;
	}
	public Integer getPreviousIP() {
		return previousIP;
	}
	public void setPreviousIP(Integer previousIP) {
		this.previousIP = previousIP;
	}
	public Integer getQueryId() {
		return queryId;
	}
	public void setQueryId(Integer queryId) {
		this.queryId = queryId;
	}
	public List<CRFQuestionMedicationModel> getMedication() {
		return medication;
	}
	public void setMedication(List<CRFQuestionMedicationModel> medication) {
		this.medication = medication;
	}
	public List<CRFQuestionMedicationModel> getMedication2() {
		return medication2;
	}
	public void setMedication2(List<CRFQuestionMedicationModel> medication2) {
		this.medication2 = medication2;
	}
	public List<CRFQuestionMedicationModel> getMedication3() {
		return medication3;
	}
	public void setMedication3(List<CRFQuestionMedicationModel> medication3) {
		this.medication3 = medication3;
	}
	public String getSupportAns() {
		return supportAns;
	}
	public void setSupportAns(String supportAns) {
		this.supportAns = supportAns;
	}
	public String getQueryText() {
		return queryText;
	}
	public void setQueryText(String queryText) {
		this.queryText = queryText;
	}
	public String getQueryStatus() {
		return queryStatus;
	}
	public void setQueryStatus(String queryStatus) {
		this.queryStatus = queryStatus;
	}
	public String getSdtm() {
		return sdtm;
	}
	public void setSdtm(String sdtm) {
		this.sdtm = sdtm;
	}
	public String getSdvCheck() {
		return sdvCheck;
	}
	public void setSdvCheck(String sdvCheck) {
		this.sdvCheck = sdvCheck;
	}
	public String getSdvDate() {
		return sdvDate;
	}
	public void setSdvDate(String sdvDate) {
		this.sdvDate = sdvDate;
	}
	public String getReviewStatus() {
		return reviewStatus;
	}
	public void setReviewStatus(String reviewStatus) {
		this.reviewStatus = reviewStatus;
	}
	public String getReviewDate() {
		return reviewDate;
	}
	public void setReviewDate(String reviewDate) {
		this.reviewDate = reviewDate;
	}
	public String getReviewStatusDM() {
		return reviewStatusDM;
	}
	public void setReviewStatusDM(String reviewStatusDM) {
		this.reviewStatusDM = reviewStatusDM;
	}
	public String getReviewDateDM() {
		return reviewDateDM;
	}
	public void setReviewDateDM(String reviewDateDM) {
		this.reviewDateDM = reviewDateDM;
	}
	public Integer getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}
	public String getNoteText() {
		return noteText;
	}
	public void setNoteText(String noteText) {
		this.noteText = noteText;
	}	
}
