package com.test1;

public class LegalHoldOverrideRequest {
	private long legalHoldOverrideId;
	private long recordId;
	private long legalHoldId;
	private String requestedBy;
	private String requesterDepartment;
	private String overrideReason;
	private String legalCaseReference;
	private String riskAssessmentLevel;
	private String impactAnalysis;
	private String proposedDispositionDate;
	private String reviewCommittee;
	private String requestedDate;
	private String overrideStatus;

	public LegalHoldOverrideRequest() {

	}

	public LegalHoldOverrideRequest(long legalHoldOverrideId, long recordId, long legalHoldId, String requestedBy,
			String requesterDepartment, String overrideReason, String legalCaseReference, String riskAssessmentLevel,
			String impactAnalysis, String proposedDispositionDate, String reviewCommittee, String requestedDate,
			String overrideStatus) {
		super();
		this.legalHoldOverrideId = legalHoldOverrideId;
		this.recordId = recordId;
		this.legalHoldId = legalHoldId;
		this.requestedBy = requestedBy;
		this.requesterDepartment = requesterDepartment;
		this.overrideReason = overrideReason;
		this.legalCaseReference = legalCaseReference;
		this.riskAssessmentLevel = riskAssessmentLevel;
		this.impactAnalysis = impactAnalysis;
		this.proposedDispositionDate = proposedDispositionDate;
		this.reviewCommittee = reviewCommittee;
		this.requestedDate = requestedDate;
		this.overrideStatus = overrideStatus;
	}

	public long getLegalHoldOverrideId() {
		return legalHoldOverrideId;
	}

	public void setLegalHoldOverrideId(long legalHoldOverrideId) {
		this.legalHoldOverrideId = legalHoldOverrideId;
	}

	public long getRecordId() {
		return recordId;
	}

	public void setRecordId(long recordId) {
		this.recordId = recordId;
	}

	public long getLegalHoldId() {
		return legalHoldId;
	}

	public void setLegalHoldId(long legalHoldId) {
		this.legalHoldId = legalHoldId;
	}

	public String getRequestedBy() {
		return requestedBy;
	}

	public void setRequestedBy(String requestedBy) {
		this.requestedBy = requestedBy;
	}

	public String getRequesterDepartment() {
		return requesterDepartment;
	}

	public void setRequesterDepartment(String requesterDepartment) {
		this.requesterDepartment = requesterDepartment;
	}

	public String getOverrideReason() {
		return overrideReason;
	}

	public void setOverrideReason(String overrideReason) {
		this.overrideReason = overrideReason;
	}

	public String getLegalCaseReference() {
		return legalCaseReference;
	}

	public void setLegalCaseReference(String legalCaseReference) {
		this.legalCaseReference = legalCaseReference;
	}

	public String getRiskAssessmentLevel() {
		return riskAssessmentLevel;
	}

	public void setRiskAssessmentLevel(String riskAssessmentLevel) {
		this.riskAssessmentLevel = riskAssessmentLevel;
	}

	public String getImpactAnalysis() {
		return impactAnalysis;
	}

	public void setImpactAnalysis(String impactAnalysis) {
		this.impactAnalysis = impactAnalysis;
	}

	public String getProposedDispositionDate() {
		return proposedDispositionDate;
	}

	public void setProposedDispositionDate(String proposedDispositionDate) {
		this.proposedDispositionDate = proposedDispositionDate;
	}

	public String getReviewCommittee() {
		return reviewCommittee;
	}

	public void setReviewCommittee(String reviewCommittee) {
		this.reviewCommittee = reviewCommittee;
	}

	public String getRequestedDate() {
		return requestedDate;
	}

	public void setRequestedDate(String requestedDate) {
		this.requestedDate = requestedDate;
	}

	public String getOverrideStatus() {
		return overrideStatus;
	}

	public void setOverrideStatus(String overrideStatus) {
		this.overrideStatus = overrideStatus;
	}

}
