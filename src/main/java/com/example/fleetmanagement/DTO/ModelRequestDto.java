package com.example.fleetmanagement.DTO;

import java.time.Year;

import jakarta.persistence.Column;

public class ModelRequestDto {

	private String modelName;
	private String description;
	private Year modelYear;
//	private DiscontinuedEnum discontinued;
//	private String discontinuedDate;
	private int makeIdToAddModel;

	public ModelRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ModelRequestDto(String modelName, String description, Year modelYear, int makeIdToAddModel) {
		super();
		this.modelName = modelName;
		this.description = description;
		this.modelYear = modelYear;
		this.makeIdToAddModel = makeIdToAddModel;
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

	public int getMakeIdToAddModel() {
		return makeIdToAddModel;
	}

	public void setMakeIdToAddModel(int makeIdToAddModel) {
		this.makeIdToAddModel = makeIdToAddModel;
	}

	@Override
	public String toString() {
		return "ModelRequestDto [modelName=" + modelName + ", description=" + description + ", modelYear=" + modelYear
				+ ", makeIdToAddModel=" + makeIdToAddModel + "]";
	}

}
