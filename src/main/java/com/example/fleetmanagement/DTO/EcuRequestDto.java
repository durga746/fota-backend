package com.example.fleetmanagement.DTO;

import java.util.Arrays;

public class EcuRequestDto {
	private String ecuName;
	private String hardwarePartId;
	private String supplierName;
	private boolean updatable;
	private String[] rxSwins;
	private boolean active;
	private int subSystemIdInEcu;

	public EcuRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EcuRequestDto(String ecuName, String hardwarePartId, String supplierName, boolean updatable,
			String[] rxSwins, boolean active, int subSystemIdInEcu) {
		super();
		this.ecuName = ecuName;
		this.hardwarePartId = hardwarePartId;
		this.supplierName = supplierName;
		this.updatable = updatable;
		this.rxSwins = rxSwins;
		this.active = active;
		this.subSystemIdInEcu = subSystemIdInEcu;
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

	public int getSubSystemIdInEcu() {
		return subSystemIdInEcu;
	}

	public void setSubSystemIdInEcu(int subSystemIdInEcu) {
		this.subSystemIdInEcu = subSystemIdInEcu;
	}

	@Override
	public String toString() {
		return "EcuRequestDto [ecuName=" + ecuName + ", hardwarePartId=" + hardwarePartId + ", supplierName="
				+ supplierName + ", updatable=" + updatable + ", rxSwins=" + Arrays.toString(rxSwins) + ", active="
				+ active + ", subSystemIdInEcu=" + subSystemIdInEcu + "]";
	}

}
