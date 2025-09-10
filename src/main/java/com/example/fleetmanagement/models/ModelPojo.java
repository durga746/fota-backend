package com.example.fleetmanagement.models;

import java.time.Year;
import java.util.List;

import com.example.fleetmanagement.DTO.AuditInfoDto;
import com.example.fleetmanagement.DTO.DiscontinuedEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.annotation.Nullable;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "models")
public class ModelPojo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "model_id")
	private int modelId;

	@Column(name = "model_name")
	private String modelName;

	@Column(name = "description")
	private String description;

	@Column(name = "model_year")
	private Year modelYear;
	
	@Column(name = "discontinued")
	 @Enumerated(EnumType.STRING)
	private DiscontinuedEnum discontinued = DiscontinuedEnum.NO;

	@Column(name = "discontinued_date")
	private String discontinuedDate = null;

	private AuditInfoDto auditInfoDto = new AuditInfoDto();

//	many models to one make
	@ManyToOne
	@JoinColumn(name = "make_id")
	@JsonIgnore
	private MakePojo mMakeid;

//	one model to many variant
	@OneToMany(mappedBy = "vModelId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	@Nullable
	private List<VariantPojo> variants;
	
	public ModelPojo() {
		super();
	}

	public ModelPojo(int modelId, String modelName, String description, Year modelYear, DiscontinuedEnum discontinued,
			String discontinuedDate, AuditInfoDto auditInfoDto) {
		super();
		this.modelId = modelId;
		this.modelName = modelName;
		this.description = description;
		this.modelYear = modelYear;
		this.discontinued = discontinued;
		this.discontinuedDate = discontinuedDate;
		this.auditInfoDto = auditInfoDto;
	}


	public Year getModelYear() {
		return modelYear;
	}

	public void setModelYear(Year modelYear) {
		this.modelYear = modelYear;
	}

	public int getModelId() {
		return modelId;
	}

	public void setModelId(int modelId) {
		this.modelId = modelId;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public DiscontinuedEnum getDiscontinued() {
		return discontinued;
	}

	public void setDiscontinued(DiscontinuedEnum discontinued) {
		this.discontinued = discontinued;
	}

	public String getDiscontinuedDate() {
		return discontinuedDate;
	}

	public void setDiscontinuedDate(String discontinuedDate) {
		this.discontinuedDate = discontinuedDate;
	}

	public AuditInfoDto getAuditInfoDto() {
		return auditInfoDto;
	}

	public void setAuditInfoDto(AuditInfoDto auditInfoDto) {
		this.auditInfoDto = auditInfoDto;
	}

	public MakePojo getmMakeid() {
		return mMakeid;
	}

	public void setmMakeid(MakePojo mMakeid) {
		this.mMakeid = mMakeid;
	}

	public List<VariantPojo> getVariants() {
		return variants;
	}

	public void setVariants(List<VariantPojo> variants) {
		this.variants = variants;
	}

	@Override
	public String toString() {
		return "ModelPojo [modelId=" + modelId + ", modelName=" + modelName + ", description=" + description
				+ ", modelYear=" + modelYear + ", discontinued=" + discontinued + ", discontinuedDate="
				+ discontinuedDate + ", auditInfoDto=" + auditInfoDto + "]";
	}

}
