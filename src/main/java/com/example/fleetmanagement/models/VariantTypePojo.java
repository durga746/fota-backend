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
@Table(name = "variantTypes")
public class VariantTypePojo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "variant_type_id")
	private int variantTypeId;

	@Column(name = "variant_type_name")
	private String variantTypeName;

	@Column(name = "description")
	private String description;

	@Column(name = "variant_type_year")
	private Year variantTypeYear;

	@Column(name = "variant_type_approval_status")
	private boolean variantTypeApprovalStatus;

	@Column(name = "variant_type_approval_validity")
	private Date variantTypeApprovalValidity;

	@Column(name = "variant_type_approval_number")
	private String variantTypeApprovalNumber;

	@Column(name = "discontinued")
	 @Enumerated(EnumType.STRING)
	private DiscontinuedEnum discontinued = DiscontinuedEnum.NO;

	@Column(name = "discontinued_date")
	private String discontinuedDate = null;

	private AuditInfoDto auditInfoDto = new AuditInfoDto();

	@ManyToOne
	@JoinColumn(name = "variant_id")
	@JsonIgnore
	private VariantPojo vVariantId;

//	on variant type to many systems
	@OneToMany(mappedBy = "vtSystemId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonIgnore
	@Nullable
	private List<SystemPojo> systems;

	public VariantTypePojo() {
		super();
	}

	public VariantTypePojo(int variantTypeId, String variantTypeName, String description, Year variantTypeYear,
			boolean variantTypeApprovalStatus, Date variantTypeApprovalValidity, String variantTypeApprovalNumber,
			DiscontinuedEnum discontinued, String discontinuedDate, AuditInfoDto auditInfoDto) {
		super();
		this.variantTypeId = variantTypeId;
		this.variantTypeName = variantTypeName;
		this.description = description;
		this.variantTypeYear = variantTypeYear;
		this.variantTypeApprovalStatus = variantTypeApprovalStatus;
		this.variantTypeApprovalValidity = variantTypeApprovalValidity;
		this.variantTypeApprovalNumber = variantTypeApprovalNumber;
		this.discontinued = discontinued;
		this.discontinuedDate = discontinuedDate;
		this.auditInfoDto = auditInfoDto;
	}



	public int getVariantTypeId() {
		return variantTypeId;
	}

	public void setVariantTypeId(int variantTypeId) {
		this.variantTypeId = variantTypeId;
	}

	public String getVariantTypeName() {
		return variantTypeName;
	}

	public void setVariantTypeName(String variantTypeName) {
		this.variantTypeName = variantTypeName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Year getVariantTypeYear() {
		return variantTypeYear;
	}

	public void setVariantTypeYear(Year variantTypeYear) {
		this.variantTypeYear = variantTypeYear;
	}

	public boolean isVariantTypeApprovalStatus() {
		return variantTypeApprovalStatus;
	}

	public void setVariantTypeApprovalStatus(boolean variantTypeApprovalStatus) {
		this.variantTypeApprovalStatus = variantTypeApprovalStatus;
	}

	public Date getVariantTypeApprovalValidity() {
		return variantTypeApprovalValidity;
	}

	public void setVariantTypeApprovalValidity(Date variantTypeApprovalValidity) {
		this.variantTypeApprovalValidity = variantTypeApprovalValidity;
	}

	public String getVariantTypeApprovalNumber() {
		return variantTypeApprovalNumber;
	}

	public void setVariantTypeApprovalNumber(String variantTypeApprovalNumber) {
		this.variantTypeApprovalNumber = variantTypeApprovalNumber;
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

	public VariantPojo getvVariantId() {
		return vVariantId;
	}

	public void setvVariantId(VariantPojo vVariantId) {
		this.vVariantId = vVariantId;
	}

	public List<SystemPojo> getSystems() {
		return systems;
	}

	public void setSystems(List<SystemPojo> systems) {
		this.systems = systems;
	}

	@Override
	public String toString() {
		return "VariantTypePojo [variantTypeId=" + variantTypeId + ", variantTypeName=" + variantTypeName
				+ ", description=" + description + ", variantTypeYear=" + variantTypeYear
				+ ", variantTypeApprovalStatus=" + variantTypeApprovalStatus + ", variantTypeApprovalValidity="
				+ variantTypeApprovalValidity + ", variantTypeApprovalNumber=" + variantTypeApprovalNumber
				+ ", discontinued=" + discontinued + ", discontinuedDate=" + discontinuedDate + ", auditInfoDto="
				+ auditInfoDto + "]";
	}

}
