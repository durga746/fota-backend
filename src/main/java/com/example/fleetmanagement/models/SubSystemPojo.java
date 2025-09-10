package com.example.fleetmanagement.models;

import java.util.List;

import com.example.fleetmanagement.DTO.AuditInfoDto;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.annotation.Nullable;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "subsystems")
public class SubSystemPojo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "subsystem_id")
	private int subsystemId;

	@Column(name = "subsystems_name")
	private String subsystemName;

//	private int systemIdInSubSystems;

	@Column(name = "description")
	private String description;

	private boolean status;

	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	@ManyToOne
	@JoinColumn(name = "system_id")
	@JsonIgnore
	private SystemPojo sbSystemId;

//	one sub-system to many ecus
	@OneToMany(mappedBy = "eSubSystemId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	@Nullable
	private List<EcuPojo> ecus;

	public SubSystemPojo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SubSystemPojo(int subsystemId, String subsystemName, String description,
			boolean status, AuditInfoDto auditInfoDto) {
		super();
		this.subsystemId = subsystemId;
		this.subsystemName = subsystemName;
		this.description = description;
		this.status = status;
		this.auditInfoDto = auditInfoDto;
	}

	public int getSubsystemId() {
		return subsystemId;
	}

	public void setSubsystemId(int subsystemId) {
		this.subsystemId = subsystemId;
	}

	public String getSubsystemName() {
		return subsystemName;
	}

	public void setSubsystemName(String subsystemName) {
		this.subsystemName = subsystemName;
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

	public SystemPojo getSbSystemId() {
		return sbSystemId;
	}

	public void setSbSystemId(SystemPojo sbSystemId) {
		this.sbSystemId = sbSystemId;
	}

	public List<EcuPojo> getEcus() {
		return ecus;
	}

	public void setEcus(List<EcuPojo> ecus) {
		this.ecus = ecus;
	}

	public AuditInfoDto getAuditInfoDto() {
		return auditInfoDto;
	}

	public void setAuditInfoDto(AuditInfoDto auditInfoDto) {
		this.auditInfoDto = auditInfoDto;
	}

	@Override
	public String toString() {
		return "SubSystemPojo [subsystemId=" + subsystemId + ", subsystemName=" + subsystemName
				+  ", description=" + description + ", status="
				+ status + ", auditInfoDto=" + auditInfoDto + "]";
	}

}
