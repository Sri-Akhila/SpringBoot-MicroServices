package com.webapp.customer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Customers")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
	@Id
	private int custId;
	@Column(name="Customer Name",nullable=false,unique=false)
	private String custName;
	@Column(name="Customer Address",nullable=false,unique=false)
	private String custAddress;
	
}

