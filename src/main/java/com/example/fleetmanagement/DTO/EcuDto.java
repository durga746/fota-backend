package com.example.fleetmanagement.DTO;

import java.util.Arrays;

public class EcuDto {

	private int ecuId;
	private String ecuName;
	private String hardwarePartId;
	private String supplierName;
	private boolean updatable;
	private String[] rxSwins;
	private boolean active;
	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	private SubSystemDto subSystemDto;
	
	public EcuDto() {
		super();
	}

	public EcuDto(int ecuId, String ecuName, String hardwarePartId, String supplierName, boolean updatable,
			String[] rxSwins, boolean active, AuditInfoDto auditInfoDto, SubSystemDto subSystemDto) {
		super();
		this.ecuId = ecuId;
		this.ecuName = ecuName;
		this.hardwarePartId = hardwarePartId;
		this.supplierName = supplierName;
		this.updatable = updatable;
		this.rxSwins = rxSwins;
		this.active = active;
		this.auditInfoDto = auditInfoDto;
		this.subSystemDto = subSystemDto;
	}

	public int getEcuId() {
		return ecuId;
	}

	public void setEcuId(int ecuId) {
		this.ecuId = ecuId;
	}

	public String getEcuName() {
		return ecuName;
	}

	public void setEcuName(String ecuName) {
		this.ecuName = ecuName;
	}

	public String getHardwarePartId() {
		return hardwarePartId;
	}

	public void setHardwarePartId(String hardwarePartId) {
		this.hardwarePartId = hardwarePartId;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public boolean isUpdatable() {
		return updatable;
	}

	public void setUpdatable(boolean updatable) {
		this.updatable = updatable;
	}

	public String[] getRxSwins() {
		return rxSwins;
	}

	public void setRxSwins(String[] rxSwins) {
		this.rxSwins = rxSwins;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public AuditInfoDto getAuditInfoDto() {
		return auditInfoDto;
	}

	public void setAuditInfoDto(AuditInfoDto auditInfoDto) {
		this.auditInfoDto = auditInfoDto;
	}

	public SubSystemDto getSubSystemDto() {
		return subSystemDto;
	}

	public void setSubSystemDto(SubSystemDto subSystemDto) {
		this.subSystemDto = subSystemDto;
	}

	@Override
	public String toString() {
		return "EcuDto [ecuId=" + ecuId + ", ecuName=" + ecuName + ", hardwarePartId=" + hardwarePartId
				+ ", supplierName=" + supplierName + ", updatable=" + updatable + ", rxSwins="
				+ Arrays.toString(rxSwins) + ", active=" + active + ", auditInfoDto=" + auditInfoDto + ", subSystemDto="
				+ subSystemDto + "]";
	}

}
