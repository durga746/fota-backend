package com.example.fleetmanagement.models;

import java.time.Year;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "makes")
public class MakePojo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "make_id")
	private int makeId;

	@Column(name = "make_name")
	private String makeName;

	@Column(name = "description")
	private String description;

	@Column(name = "make_year")
	private Year makeYear;

//	@Column(name = "discontinued")
//	private DiscontinuedEnum discontinued;
//	
//	@Column(name = "discontinued_date")
//	private String discontinuedDate;

	private AuditInfoDto auditInfoDto = new AuditInfoDto();

//	One make to many models
	@OneToMany(mappedBy = "mMakeid", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	@Nullable
	private List<ModelPojo> models;

	public MakePojo() {
		super();
	}

	public MakePojo(int makeId, String makeName, String description, Year makeYear, AuditInfoDto auditInfoDto) {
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

	public List<ModelPojo> getModels() {
		return models;
	}

	public void setModels(List<ModelPojo> models) {
		this.models = models;
	}

	@Override
	public String toString() {
		return "MakePojo [makeId=" + makeId + ", makeName=" + makeName + ", description=" + description + ", makeYear="
				+ makeYear + ", auditInfoDto=" + auditInfoDto + "]";
	}

}
