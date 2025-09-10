package com.example.fleetmanagement.DTO;

import jakarta.annotation.Nullable;

public class SystemRequestDto {

	private String systemName;
	private String description;

	@Nullable
	private boolean status;
	private int variantTypeIdInSystems;

	public SystemRequestDto() {
		super();
	}

	public SystemRequestDto(String systemName, String description, boolean status, int variantTypeIdInSystems) {
		super();
		this.systemName = systemName;
		this.description = description;
		this.status = status;
		this.variantTypeIdInSystems = variantTypeIdInSystems;
	}

	public String getSystemName() {
		return systemName;
	}

	public void setSystemName(String systemName) {
		this.systemName = systemName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public int getVariantTypeIdInSystems() {
		return variantTypeIdInSystems;
	}

	public void setVariantTypeIdInSystems(int variantTypeIdInSystems) {
		this.variantTypeIdInSystems = variantTypeIdInSystems;
	}

	@Override
	public String toString() {
		return "SystemRequestDto [systemName=" + systemName + ", description=" + description + ", status=" + status
				+ ", variantTypeIdInSystems=" + variantTypeIdInSystems + "]";
	}

}
