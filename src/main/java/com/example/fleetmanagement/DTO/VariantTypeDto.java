package com.example.fleetmanagement.DTO;

import java.time.Year;
import java.util.Date;

public class VariantTypeDto {

	private int variantTypeId;
	private String variantTypeName;
	private String description;
	private Year variantTypeYear;
	private boolean variantTypeApprovalStatus;
	private Date variantTypeApprovalValidity;
	private String variantTypeApprovalNumber;
	private DiscontinuedEnum discontinued;
	private String discontinuedDate;
	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	private VariantDto variantDto;

	public VariantTypeDto() {
		super();
	}

	public VariantTypeDto(int variantTypeId, String variantTypeName, String description, Year variantTypeYear,
			boolean variantTypeApprovalStatus, Date variantTypeApprovalValidity, String variantTypeApprovalNumber,
			DiscontinuedEnum discontinued, String discontinuedDate, AuditInfoDto auditInfoDto, VariantDto variantDto) {
		super();
		this.variantTypeId = variantTypeId;
		this.variantTypeName = variantTypeName;
		this.description = description;
		this.variantTypeYear = variantTypeYear;
		this.variantTypeApprovalStatus = variantTypeApprovalStatus;
		this.variantTypeApprovalValidity = variantTypeApprovalValidity;
		this.variantTypeApprovalNumber = variantTypeApprovalNumber;
		this.discontinued = discontinued;
		this.discontinuedDate = discontinuedDate;
		this.auditInfoDto = auditInfoDto;
		this.variantDto = variantDto;
	}

	public int getVariantTypeId() {
		return variantTypeId;
	}

	public void setVariantTypeId(int variantTypeId) {
		this.variantTypeId = variantTypeId;
	}

	public String getVariantTypeName() {
		return variantTypeName;
	}

	public void setVariantTypeName(String variantTypeName) {
		this.variantTypeName = variantTypeName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Year getVariantTypeYear() {
		return variantTypeYear;
	}

	public void setVariantTypeYear(Year variantTypeYear) {
		this.variantTypeYear = variantTypeYear;
	}

	public boolean isVariantTypeApprovalStatus() {
		return variantTypeApprovalStatus;
	}

	public void setVariantTypeApprovalStatus(boolean variantTypeApprovalStatus) {
		this.variantTypeApprovalStatus = variantTypeApprovalStatus;
	}

	public Date getVariantTypeApprovalValidity() {
		return variantTypeApprovalValidity;
	}

	public void setVariantTypeApprovalValidity(Date variantTypeApprovalValidity) {
		this.variantTypeApprovalValidity = variantTypeApprovalValidity;
	}

	public String getVariantTypeApprovalNumber() {
		return variantTypeApprovalNumber;
	}

	public void setVariantTypeApprovalNumber(String variantTypeApprovalNumber) {
		this.variantTypeApprovalNumber = variantTypeApprovalNumber;
	}

	public DiscontinuedEnum getDiscontinued() {
		return discontinued;
	}

	public void setDiscontinued(DiscontinuedEnum discontinued) {
		this.discontinued = discontinued;
	}

	public String getDiscontinuedDate() {
		return discontinuedDate;
	}

	public void setDiscontinuedDate(String discontinuedDate) {
		this.discontinuedDate = discontinuedDate;
	}

	public AuditInfoDto getAuditInfoDto() {
		return auditInfoDto;
	}

	public void setAuditInfoDto(AuditInfoDto auditInfoDto) {
		this.auditInfoDto = auditInfoDto;
	}

	public VariantDto getVariantDto() {
		return variantDto;
	}

	public void setVariantDto(VariantDto variantDto) {
		this.variantDto = variantDto;
	}

	@Override
	public String toString() {
		return "VariantTypeDto [variantTypeId=" + variantTypeId + ", variantTypeName=" + variantTypeName
				+ ", description=" + description + ", variantTypeYear=" + variantTypeYear
				+ ", variantTypeApprovalStatus=" + variantTypeApprovalStatus + ", variantTypeApprovalValidity="
				+ variantTypeApprovalValidity + ", variantTypeApprovalNumber=" + variantTypeApprovalNumber
				+ ", discontinued=" + discontinued + ", discontinuedDate=" + discontinuedDate + ", auditInfoDto="
				+ auditInfoDto + ", variantDto=" + variantDto + "]";
	}

}
