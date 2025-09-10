package com.example.fleetmanagement.DTO;

import java.time.Year;
import java.util.Date;

public class VariantTypeRequest {

	private String variantTypeName;
	private String description;
	private Year variantTypeYear;
	private boolean variantTypeApprovalStatus;
	private Date variantTypeApprovalValidity;
	private String variantTypeApprovalNumber;
//	private DiscontinuedEnum discontinued;
//	private String discontinuedDate;
	private int variantIdToAddVariantType;

	public VariantTypeRequest() {
		super();
	}

	public VariantTypeRequest(String variantTypeName, String description, Year variantTypeYear,
			boolean variantTypeApprovalStatus, Date variantTypeApprovalValidity, String variantTypeApprovalNumber,
			int variantIdToAddVariantType) {
		super();
		this.variantTypeName = variantTypeName;
		this.description = description;
		this.variantTypeYear = variantTypeYear;
		this.variantTypeApprovalStatus = variantTypeApprovalStatus;
		this.variantTypeApprovalValidity = variantTypeApprovalValidity;
		this.variantTypeApprovalNumber = variantTypeApprovalNumber;
		this.variantIdToAddVariantType = variantIdToAddVariantType;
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

	public int getVariantIdToAddVariantType() {
		return variantIdToAddVariantType;
	}

	public void setVariantIdToAddVariantType(int variantIdToAddVariantType) {
		this.variantIdToAddVariantType = variantIdToAddVariantType;
	}

	@Override
	public String toString() {
		return "VariantTypeRequest [variantTypeName=" + variantTypeName + ", description=" + description
				+ ", variantTypeYear=" + variantTypeYear + ", variantTypeApprovalStatus=" + variantTypeApprovalStatus
				+ ", variantTypeApprovalValidity=" + variantTypeApprovalValidity + ", variantTypeApprovalNumber="
				+ variantTypeApprovalNumber + ", variantIdToAddVariantType=" + variantIdToAddVariantType + "]";
	}

}
