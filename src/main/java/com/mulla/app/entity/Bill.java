package com.mulla.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="bill")
public class Bill {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column
	private Long patientId;
	@Column
	private double amount;
	@Column
	private String status;
	public Bill(Long id, Long patientId, double amount, String status) {
		super();
		this.id = id;
		this.patientId = patientId;
		this.amount = amount;
		this.status = status;
	}
	public Bill(Long patientId, double amount, String status) {
		super();
		this.patientId = patientId;
		this.amount = amount;
		this.status = status;
	}
	public Bill() {
		super();
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getPatientId() {
		return patientId;
	}
	public void setPatientId(Long patientId) {
		this.patientId = patientId;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
}
