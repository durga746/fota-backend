package com.example.fleetmanagement.DTO;

import java.time.Year;

public class ModelDto {

	private int modelId;
	private String modelName;
	private String description;
	private Year modelYear;
	private DiscontinuedEnum discontinued;
	private String discontinuedDate;
	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	private MakeDto mMake;

	public ModelDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ModelDto(int modelId, String modelName, String description, Year modelYear, DiscontinuedEnum discontinued,
			String discontinuedDate, AuditInfoDto auditInfoDto, MakeDto mMake) {
		super();
		this.modelId = modelId;
		this.modelName = modelName;
		this.description = description;
		this.modelYear = modelYear;
		this.discontinued = discontinued;
		this.discontinuedDate = discontinuedDate;
		this.auditInfoDto = auditInfoDto;
		this.mMake = mMake;
	}

	public int getModelId() {
		return modelId;
	}

	public void setModelId(int modelId) {
		this.modelId = modelId;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Year getModelYear() {
		return modelYear;
	}

	public void setModelYear(Year modelYear) {
		this.modelYear = modelYear;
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

	public MakeDto getmMake() {
		return mMake;
	}

	public void setmMake(MakeDto mMake) {
		this.mMake = mMake;
	}

	@Override
	public String toString() {
		return "ModelDto [modelId=" + modelId + ", modelName=" + modelName + ", description=" + description
				+ ", modelYear=" + modelYear + ", discontinued=" + discontinued + ", discontinuedDate="
				+ discontinuedDate + ", auditInfoDto=" + auditInfoDto + ", mMake=" + mMake + "]";
	}
	
	
}
