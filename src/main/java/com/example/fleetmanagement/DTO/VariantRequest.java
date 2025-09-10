package com.example.fleetmanagement.DTO;

import java.time.Year;

public class VariantRequest {

	private String variantName;
	private String description;
	private Year variantYear;
//	private DiscontinuedEnum discontinued;
//	private String discontinuedDate;
	private int modelIdToAddVariant;

	public VariantRequest(String variantName, String description, Year variantYear, int modelIdToAddVariant) {
		super();
		this.variantName = variantName;
		this.description = description;
		this.variantYear = variantYear;
		this.modelIdToAddVariant = modelIdToAddVariant;
	}

	public VariantRequest() {
		super();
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

	public int getModelIdToAddVariant() {
		return modelIdToAddVariant;
	}

	public void setModelIdToAddVariant(int modelIdToAddVariant) {
		this.modelIdToAddVariant = modelIdToAddVariant;
	}

	@Override
	public String toString() {
		return "VariantRequest [variantName=" + variantName + ", description=" + description + ", variantYear="
				+ variantYear + ", modelIdToAddVariant=" + modelIdToAddVariant + "]";
	}

}
