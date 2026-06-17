package com.reward.services.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reward.services.model.CustomerTransaction;

/**
 * Repository for customer transactions.
 */
@Repository
public interface TransactionRepository extends JpaRepository<CustomerTransaction, Long> {

	/**
	 * Returns transactions for a customer within a date range.
	 */
	List<CustomerTransaction> findByCustomerIdAndTransactionDateBetween(
			Long customerId, LocalDate startDate, LocalDate endDate);

	/**
	 * Returns all transactions within a date range.
	 */
	List<CustomerTransaction> findByTransactionDateBetween(
			LocalDate startDate, LocalDate endDate);
}