package com.example.fleetmanagement.DTO;

public class SubSystemDto {

	private int subsystemId;
	private String subsystemName;
	private String description;
	private boolean status;
	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	private SystemDto systemDto;

	public SubSystemDto() {
		super();
	}

	public SubSystemDto(int subsystemId, String subsystemName, String description,
			boolean status, AuditInfoDto auditInfoDto, SystemDto systemDto) {
		super();
		this.subsystemId = subsystemId;
		this.subsystemName = subsystemName;
		this.description = description;
		this.status = status;
		this.auditInfoDto = auditInfoDto;
		this.systemDto = systemDto;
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

	public AuditInfoDto getAuditInfoDto() {
		return auditInfoDto;
	}

	public void setAuditInfoDto(AuditInfoDto auditInfoDto) {
		this.auditInfoDto = auditInfoDto;
	}

	public SystemDto getSystemDto() {
		return systemDto;
	}

	public void setSystemDto(SystemDto systemDto) {
		this.systemDto = systemDto;
	}

	@Override
	public String toString() {
		return "SubSystemDto [subsystemId=" + subsystemId + ", subsystemName=" + subsystemName
				+  ", description=" + description + ", status="
				+ status + ", auditInfoDto=" + auditInfoDto + ", systemDto=" + systemDto + "]";
	}

}
