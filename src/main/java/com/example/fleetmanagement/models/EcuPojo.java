package com.example.fleetmanagement.models;

import java.util.ArrayList;
import java.util.Arrays;

import com.example.fleetmanagement.DTO.AuditInfoDto;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ecus")
public class EcuPojo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ecu_id")
	private int ecuId;

	@Column(name = "ecu_name")
	private String ecuName;

	private String hardwarePartId;

	private String supplierName;

	private boolean updatable;

	private String[] rxSwins;

	private boolean active;

	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	@ManyToOne
	@JoinColumn(name = "subsystem_id")
	@JsonIgnore
	private SubSystemPojo eSubSystemId;

	public EcuPojo() {
		super();
	}

	public EcuPojo(int ecuId, String ecuName, String hardwarePartId, String supplierName,
			boolean updatable, String[] rxSwins, boolean active, AuditInfoDto auditInfoDto) {
		super();
		this.ecuId = ecuId;
		this.ecuName = ecuName;
		this.hardwarePartId = hardwarePartId;
		this.supplierName = supplierName;
		this.updatable = updatable;
		this.rxSwins = rxSwins;
		this.active = active;
		this.auditInfoDto = auditInfoDto;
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

	public SubSystemPojo geteSubSystemId() {
		return eSubSystemId;
	}

	public void seteSubSystemId(SubSystemPojo eSubSystemId) {
		this.eSubSystemId = eSubSystemId;
	}

	@Override
	public String toString() {
		return "EcuPojo [ecuId=" + ecuId + ", ecuName=" + ecuName + ", hardwarePartId="
				+ hardwarePartId + ", supplierName=" + supplierName + ", updatable=" + updatable + ", rxSwins="
				+ Arrays.toString(rxSwins) + ", active=" + active + ", auditInfoDto=" + auditInfoDto + ", eSubSystemId="
				+ eSubSystemId + "]";
	}

}
