package com.example.fleetmanagement.DTO;

import java.time.Year;

public class VariantDto {

	private int variantId;
	private String variantName;
	private String description;
	private Year variantYear;
	private DiscontinuedEnum discontinued;
	private String discontinuedDate;
	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	private ModelDto modelDto;

	public VariantDto() {
		super();
	}

	public VariantDto(int variantId, String variantName, String description, Year variantYear,
			DiscontinuedEnum discontinued, String discontinuedDate, AuditInfoDto auditInfoDto, ModelDto modelDto) {
		super();
		this.variantId = variantId;
		this.variantName = variantName;
		this.description = description;
		this.variantYear = variantYear;
		this.discontinued = discontinued;
		this.discontinuedDate = discontinuedDate;
		this.auditInfoDto = auditInfoDto;
		this.modelDto = modelDto;
	}

	public int getVariantId() {
		return variantId;
	}

	public void setVariantId(int variantId) {
		this.variantId = variantId;
	}

	public String getVariantName() {
		return variantName;
	}

	public void setVariantName(String variantName) {
		this.variantName = variantName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Year getVariantYear() {
		return variantYear;
	}

	public void setVariantYear(Year variantYear) {
		this.variantYear = variantYear;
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

	public ModelDto getModelDto() {
		return modelDto;
	}

	public void setModelDto(ModelDto modelDto) {
		this.modelDto = modelDto;
	}

	@Override
	public String toString() {
		return "VariantDto [variantId=" + variantId + ", variantName=" + variantName + ", description=" + description
				+ ", variantYear=" + variantYear + ", discontinued=" + discontinued + ", discontinuedDate="
				+ discontinuedDate + ", auditInfoDto=" + auditInfoDto + ", modelDto=" + modelDto + "]";
	}

}
