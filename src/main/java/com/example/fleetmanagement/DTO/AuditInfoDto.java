package com.example.fleetmanagement.DTO;

import java.util.Date;

import jakarta.persistence.Embeddable;

@Embeddable
public class AuditInfoDto {

	private Date createdAt;
	private Date updatedAt;

	public AuditInfoDto() {
		super();
	}

	public AuditInfoDto(Date createdAt, Date updatedAt) {
		super();
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	@Override
	public String toString() {
		return "AuditInfoDto [createdAt=" + createdAt + ", updatedAt=" + updatedAt + "]";
	}

}
