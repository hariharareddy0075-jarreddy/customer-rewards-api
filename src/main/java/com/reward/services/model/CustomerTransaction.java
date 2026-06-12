package com.reward.services.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Entity representing a customer transaction used for reward calculation.
 */
@Entity
@Table(name = "customer_transactions")
public class CustomerTransaction {

	@Id
	@Column(name = "transaction_id")
	private Long transactionId;

	@Column(name = "customer_id")
	@NotNull
	private Long customerId;

	@Column(name = "customer_name")
	@NotBlank
	private String customerName;

	@Positive
	private BigDecimal amount;

	@Column(name = "transaction_date")
	private LocalDate transactionDate;

	public CustomerTransaction() {
	}

	public Long getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public LocalDate getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDate transactionDate) {
		this.transactionDate = transactionDate;
	}
}
