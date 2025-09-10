package com.example.fleetmanagement.DTO;

public class SubSystemRequestDto {

	private String subsystemName;
	private int systemIdInSubSystems;
	private String description;
	private boolean status;

	public SubSystemRequestDto() {
		super();
	}

	public SubSystemRequestDto(String subsystemName, int systemIdInSubSystems, String description, boolean status) {
		super();
		this.subsystemName = subsystemName;
		this.systemIdInSubSystems = systemIdInSubSystems;
		this.description = description;
		this.status = status;
	}

	public String getSubsystemName() {
		return subsystemName;
	}

	public void setSubsystemName(String subsystemName) {
		this.subsystemName = subsystemName;
	}

	public int getSystemIdInSubSystems() {
		return systemIdInSubSystems;
	}

	public void setSystemIdInSubSystems(int systemIdInSubSystems) {
		this.systemIdInSubSystems = systemIdInSubSystems;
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

	@Override
	public String toString() {
		return "SubSystemRequestDto [subsystemName=" + subsystemName + ", systemIdInSubSystems=" + systemIdInSubSystems
				+ ", description=" + description + ", status=" + status + "]";
	}

}
