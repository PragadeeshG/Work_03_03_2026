package com.test1;

public class DispositionEscalationMatrix {
	private long auditRegisterId;
	private String auditType;
	private String auditScope;
	private String regulatoryBody;
	private String regulationReference;
	private String businessUnit;
	private String auditPeriodStartDate;
	private String auditPeriodEndDate;
	private String auditInitiatedDate;
	private String auditCompletedDate;
	private String leadAuditor;
	private String auditFindingsSummary;
	private String riskRating;
	private String complianceStatus;

	public DispositionEscalationMatrix() {

	}

	public DispositionEscalationMatrix(long auditRegisterId, String auditType, String auditScope, String regulatoryBody,
			String regulationReference, String businessUnit, String auditPeriodStartDate, String auditPeriodEndDate,
			String auditInitiatedDate, String auditCompletedDate, String leadAuditor, String auditFindingsSummary,
			String riskRating, String complianceStatus) {
		super();
		this.auditRegisterId = auditRegisterId;
		this.auditType = auditType;
		this.auditScope = auditScope;
		this.regulatoryBody = regulatoryBody;
		this.regulationReference = regulationReference;
		this.businessUnit = businessUnit;
		this.auditPeriodStartDate = auditPeriodStartDate;
		this.auditPeriodEndDate = auditPeriodEndDate;
		this.auditInitiatedDate = auditInitiatedDate;
		this.auditCompletedDate = auditCompletedDate;
		this.leadAuditor = leadAuditor;
		this.auditFindingsSummary = auditFindingsSummary;
		this.riskRating = riskRating;
		this.complianceStatus = complianceStatus;
	}

	public long getAuditRegisterId() {
		return auditRegisterId;
	}

	public void setAuditRegisterId(long auditRegisterId) {
		this.auditRegisterId = auditRegisterId;
	}

	public String getAuditType() {
		return auditType;
	}

	public void setAuditType(String auditType) {
		this.auditType = auditType;
	}

	public String getAuditScope() {
		return auditScope;
	}

	public void setAuditScope(String auditScope) {
		this.auditScope = auditScope;
	}

	public String getRegulatoryBody() {
		return regulatoryBody;
	}

	public void setRegulatoryBody(String regulatoryBody) {
		this.regulatoryBody = regulatoryBody;
	}

	public String getRegulationReference() {
		return regulationReference;
	}

	public void setRegulationReference(String regulationReference) {
		this.regulationReference = regulationReference;
	}

	public String getBusinessUnit() {
		return businessUnit;
	}

	public void setBusinessUnit(String businessUnit) {
		this.businessUnit = businessUnit;
	}

	public String getAuditPeriodStartDate() {
		return auditPeriodStartDate;
	}

	public void setAuditPeriodStartDate(String auditPeriodStartDate) {
		this.auditPeriodStartDate = auditPeriodStartDate;
	}

	public String getAuditPeriodEndDate() {
		return auditPeriodEndDate;
	}

	public void setAuditPeriodEndDate(String auditPeriodEndDate) {
		this.auditPeriodEndDate = auditPeriodEndDate;
	}

	public String getAuditInitiatedDate() {
		return auditInitiatedDate;
	}

	public void setAuditInitiatedDate(String auditInitiatedDate) {
		this.auditInitiatedDate = auditInitiatedDate;
	}

	public String getAuditCompletedDate() {
		return auditCompletedDate;
	}

	public void setAuditCompletedDate(String auditCompletedDate) {
		this.auditCompletedDate = auditCompletedDate;
	}

	public String getLeadAuditor() {
		return leadAuditor;
	}

	public void setLeadAuditor(String leadAuditor) {
		this.leadAuditor = leadAuditor;
	}

	public String getAuditFindingsSummary() {
		return auditFindingsSummary;
	}

	public void setAuditFindingsSummary(String auditFindingsSummary) {
		this.auditFindingsSummary = auditFindingsSummary;
	}

	public String getRiskRating() {
		return riskRating;
	}

	public void setRiskRating(String riskRating) {
		this.riskRating = riskRating;
	}

	public String getComplianceStatus() {
		return complianceStatus;
	}

	public void setComplianceStatus(String complianceStatus) {
		this.complianceStatus = complianceStatus;
	}

}
