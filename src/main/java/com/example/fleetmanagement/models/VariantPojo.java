package com.example.fleetmanagement.models;

import java.time.Year;
import java.util.Date;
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
@Table(name = "variants")
public class VariantPojo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "variant_id")
	private int variantId;

	@Column(name = "variant_name")
	private String variantName;

	@Column(name = "description")
	private String description;

	@Column(name = "variant_year")
	private Year variantYear;

	@Column(name = "discontinued")
	 @Enumerated(EnumType.STRING)
	private DiscontinuedEnum discontinued = DiscontinuedEnum.NO;

	@Column(name = "discontinued_date")
	private String discontinuedDate = null;

	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	@ManyToOne
	@JoinColumn(name = "model_id")
	@JsonIgnore
	private ModelPojo vModelId;
	
//	one variant to many variantType
	@OneToMany(mappedBy = "vVariantId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	@Nullable
	private List<VariantTypePojo> variantTypes;
	
	public VariantPojo() {
		super();
	}

	public VariantPojo(int variantId, String variantName, String description, Year variantYear,
			DiscontinuedEnum discontinued, String discontinuedDate, AuditInfoDto auditInfoDto) {
		super();
		this.variantId = variantId;
		this.variantName = variantName;
		this.description = description;
		this.variantYear = variantYear;
		this.discontinued = discontinued;
		this.discontinuedDate = discontinuedDate;
		this.auditInfoDto = auditInfoDto;
	}

	public int getVariantId() {
		return variantId;
	}

	public void setVariantId(int variantId) {
		this.variantId = variantId;
	}

	public String getVariantName() {
		return variantName;
	}

	public void setVariantName(String variantName) {
		this.variantName = variantName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Year getVariantYear() {
		return variantYear;
	}

	public void setVariantYear(Year variantYear) {
		this.variantYear = variantYear;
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

	public ModelPojo getvModelId() {
		return vModelId;
	}

	public void setvModelId(ModelPojo vModelId) {
		this.vModelId = vModelId;
	}

	public List<VariantTypePojo> getVariantTypes() {
		return variantTypes;
	}

	public void setVariantTypes(List<VariantTypePojo> variantTypes) {
		this.variantTypes = variantTypes;
	}

	@Override
	public String toString() {
		return "VariantPojo [variantId=" + variantId + ", variantName=" + variantName + ", description=" + description
				+ ", variantYear=" + variantYear + ", discontinued=" + discontinued + ", discontinuedDate="
				+ discontinuedDate + ", auditInfoDto=" + auditInfoDto + "]";
	}

}
