package com.clinivapps.model;

import java.util.List;

public class SiteModelReportSummary {

	private String siteCode;
	private Integer patientCount;
	private Integer enrolled;
	private Integer screenExp;
	private Integer screenFailureExp;
	private Integer screenFailureAct;
	private Integer randomizationExp;
	private Integer randomizationAct;
	private Integer randomizationFail;
	private Integer discontinuedScr;
	private Integer discontinuedRan;
	private Integer visit3Count;
	private Integer visit4Count;
	private Integer aeCount;
	private Integer waitingRand;
	private String remarks;

	private List<SiteReportSummaryDetails>summaryList;
	
	public String getSiteCode() {
		return siteCode;
	}
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}
	public List<SiteReportSummaryDetails> getSummaryList() {
		return summaryList;
	}
	public void setSummaryList(List<SiteReportSummaryDetails> summaryList) {
		this.summaryList = summaryList;
	}
	public Integer getPatientCount() {
		return patientCount;
	}
	public void setPatientCount(Integer patientCount) {
		this.patientCount = patientCount;
	}
	public Integer getEnrolled() {
		return enrolled;
	}
	public void setEnrolled(Integer enrolled) {
		this.enrolled = enrolled;
	}
	public Integer getScreenExp() {
		return screenExp;
	}
	public void setScreenExp(Integer screenExp) {
		this.screenExp = screenExp;
	}
	public Integer getScreenFailureExp() {
		return screenFailureExp;
	}
	public void setScreenFailureExp(Integer screenFailureExp) {
		this.screenFailureExp = screenFailureExp;
	}
	public Integer getScreenFailureAct() {
		return screenFailureAct;
	}
	public void setScreenFailureAct(Integer screenFailureAct) {
		this.screenFailureAct = screenFailureAct;
	}
	public Integer getRandomizationExp() {
		return randomizationExp;
	}
	public void setRandomizationExp(Integer randomizationExp) {
		this.randomizationExp = randomizationExp;
	}
	public Integer getRandomizationAct() {
		return randomizationAct;
	}
	public void setRandomizationAct(Integer randomizationAct) {
		this.randomizationAct = randomizationAct;
	}
	public Integer getRandomizationFail() {
		return randomizationFail;
	}
	public void setRandomizationFail(Integer randomizationFail) {
		this.randomizationFail = randomizationFail;
	}
	public Integer getDiscontinuedScr() {
		return discontinuedScr;
	}
	public void setDiscontinuedScr(Integer discontinuedScr) {
		this.discontinuedScr = discontinuedScr;
	}
	public Integer getDiscontinuedRan() {
		return discontinuedRan;
	}
	public void setDiscontinuedRan(Integer discontinuedRan) {
		this.discontinuedRan = discontinuedRan;
	}
	public Integer getVisit3Count() {
		return visit3Count;
	}
	public void setVisit3Count(Integer visit3Count) {
		this.visit3Count = visit3Count;
	}
	public Integer getVisit4Count() {
		return visit4Count;
	}
	public void setVisit4Count(Integer visit4Count) {
		this.visit4Count = visit4Count;
	}
	public Integer getAeCount() {
		return aeCount;
	}
	public void setAeCount(Integer aeCount) {
		this.aeCount = aeCount;
	}
	public Integer getWaitingRand() {
		return waitingRand;
	}
	public void setWaitingRand(Integer waitingRand) {
		this.waitingRand = waitingRand;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
}
