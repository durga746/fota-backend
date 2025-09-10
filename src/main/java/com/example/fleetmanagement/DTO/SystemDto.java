package com.example.fleetmanagement.DTO;

import jakarta.annotation.Nullable;

public class SystemDto {

	private int systemId;
	private String systemName;
	private String description;

	@Nullable
	private boolean status;

	private AuditInfoDto auditInfoDto = new AuditInfoDto();
	private VariantTypeDto variantTypeDto;

	public SystemDto() {
		super();
	}

	public SystemDto(int systemId, String systemName, String description, boolean status,
			AuditInfoDto auditInfoDto, VariantTypeDto variantTypeDto) {
		super();
		this.systemId = systemId;
		this.systemName = systemName;
		this.description = description;
		this.status = status;
		this.auditInfoDto = auditInfoDto;
		this.variantTypeDto = variantTypeDto;
	}

	public int getSystemId() {
		return systemId;
	}

	public void setSystemId(int systemId) {
		this.systemId = systemId;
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

	public AuditInfoDto getAuditInfoDto() {
		return auditInfoDto;
	}

	public void setAuditInfoDto(AuditInfoDto auditInfoDto) {
		this.auditInfoDto = auditInfoDto;
	}

	public VariantTypeDto getVariantTypeDto() {
		return variantTypeDto;
	}

	public void setVariantTypeDto(VariantTypeDto variantTypeDto) {
		this.variantTypeDto = variantTypeDto;
	}

	@Override
	public String toString() {
		return "SystemDto [systemId=" + systemId + ", systemName=" + systemName + ", description=" + description
				+ ", status=" + status + ", auditInfoDto="
				+ auditInfoDto + ", variantTypeDto=" + variantTypeDto + "]";
	}

}
