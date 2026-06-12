package com.reward.services.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reward.services.model.CustomerTransaction;

@Repository
public interface TransactionRepository extends JpaRepository<CustomerTransaction, Long> {

	List<CustomerTransaction> findByCustomerIdAndTransactionDateBetween(
			Long customerId, LocalDate startDate, LocalDate endDate);

	List<CustomerTransaction> findByTransactionDateBetween(
			LocalDate startDate, LocalDate endDate);
}