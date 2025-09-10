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
@Table(name = "system")
public class SystemPojo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "system_id")
	private int systemId;

	@Column(name = "system_name")
	private String systemName;

	@Column(name = "description")
	private String description;

//	private int variantTypeIdInSystems;

	@Nullable
	private boolean status;

	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	@ManyToOne
	@JoinColumn(name = "variant_type_id")
	@JsonIgnore
	private VariantTypePojo vtSystemId;

	@OneToMany(mappedBy = "sbSystemId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	@Nullable
	private List<SubSystemPojo> subSystems;

	public SystemPojo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SystemPojo(int systemId, String systemName, String description,
			boolean status, AuditInfoDto auditInfoDto) {
		super();
		this.systemId = systemId;
		this.systemName = systemName;
		this.description = description;
		this.status = status;
		this.auditInfoDto = auditInfoDto;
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

	public VariantTypePojo getVtSystemId() {
		return vtSystemId;
	}

	public void setVtSystemId(VariantTypePojo vtSystemId) {
		this.vtSystemId = vtSystemId;
	}

	public List<SubSystemPojo> getSubSystems() {
		return subSystems;
	}

	public void setSubSystems(List<SubSystemPojo> subSystems) {
		this.subSystems = subSystems;
	}
	
	public AuditInfoDto getAuditInfoDto() {
		return auditInfoDto;
	}

	public void setAuditInfoDto(AuditInfoDto auditInfoDto) {
		this.auditInfoDto = auditInfoDto;
	}

	@Override
	public String toString() {
		return "SystemPojo [systemId=" + systemId + ", systemName=" + systemName + ", description=" + description
				+  ", status=" + status + ", auditInfoDto="
				+ auditInfoDto + "]";
	}

}
