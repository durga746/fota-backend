package com.example.fleetmanagement.DTO;

import java.time.Year;

public class MakeDto {

	private int makeId;
	private String makeName;
	private String description;
	private Year makeYear;
	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	public MakeDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MakeDto(int makeId, String makeName, String description, Year makeYear, AuditInfoDto auditInfoDto) {
		super();
		this.makeId = makeId;
		this.makeName = makeName;
		this.description = description;
		this.makeYear = makeYear;
		this.auditInfoDto = auditInfoDto;
	}

	public int getMakeId() {
		return makeId;
	}

	public void setMakeId(int makeId) {
		this.makeId = makeId;
	}

	public String getMakeName() {
		return makeName;
	}

	public void setMakeName(String makeName) {
		this.makeName = makeName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Year getMakeYear() {
		return makeYear;
	}

	public void setMakeYear(Year makeYear) {
		this.makeYear = makeYear;
	}

	public AuditInfoDto getAuditInfoDto() {
		return auditInfoDto;
	}

	public void setAuditInfoDto(AuditInfoDto auditInfoDto) {
		this.auditInfoDto = auditInfoDto;
	}

	@Override
	public String toString() {
		return "MakeDto [makeId=" + makeId + ", makeName=" + makeName + ", description=" + description + ", makeYear="
				+ makeYear + ", auditInfoDto=" + auditInfoDto + "]";
	}

}
