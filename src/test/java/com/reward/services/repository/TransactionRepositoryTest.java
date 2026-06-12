package com.reward.services.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.reward.services.model.CustomerTransaction;

@DataJpaTest
class TransactionRepositoryTest {

    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    void shouldFetchTransactionsByCustomerAndDateRange() {

        CustomerTransaction txn = buildTransaction(
                9001L,
                201L,
                "HariHara",
                BigDecimal.valueOf(120.0),
                LocalDate.now().minusDays(10));

        transactionRepository.save(txn);

        List<CustomerTransaction> result = transactionRepository
                .findByCustomerIdAndTransactionDateBetween(
                        201L,
                        LocalDate.now().minusMonths(1),
                        LocalDate.now());

        assertFalse(result.isEmpty());
        assertEquals(201L, result.get(0).getCustomerId());
    }

    @Test
    void shouldReturnEmptyWhenCustomerHasNoTransactions() {

        List<CustomerTransaction> result = transactionRepository
                .findByCustomerIdAndTransactionDateBetween(
                        9999L,
                        LocalDate.now().minusMonths(1),
                        LocalDate.now());

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldExcludeTransactionsOutsideDateRange() {

        CustomerTransaction oldTxn = buildTransaction(
                9002L,
                9999L,
                "TestUser",
                BigDecimal.valueOf(200.0),
                LocalDate.now().minusMonths(6));

        transactionRepository.save(oldTxn);

        List<CustomerTransaction> result = transactionRepository
                .findByCustomerIdAndTransactionDateBetween(
                        9999L,
                        LocalDate.now().minusMonths(3),
                        LocalDate.now());

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldFetchAllTransactionsWithinDateRange() {

        CustomerTransaction t1 = buildTransaction(
                9003L,
                201L,
                "HariHara",
                BigDecimal.valueOf(120.0),
                LocalDate.now().minusDays(5));

        CustomerTransaction t2 = buildTransaction(
                9004L,
                202L,
                "Dileep",
                BigDecimal.valueOf(180.0),
                LocalDate.now().minusDays(10));

        transactionRepository.save(t1);
        transactionRepository.save(t2);

        List<CustomerTransaction> result = transactionRepository
                .findByTransactionDateBetween(
                        LocalDate.now().minusMonths(1),
                        LocalDate.now());

        assertTrue(result.size() >= 2);
    }

    @Test
    void shouldReturnEmptyWhenNoTransactionsExistInDateRange() {

        List<CustomerTransaction> result = transactionRepository
                .findByTransactionDateBetween(
                        LocalDate.now().plusDays(10),
                        LocalDate.now().plusDays(20));

        assertTrue(result.isEmpty());
    }

    private CustomerTransaction buildTransaction(
            Long id,
            Long customerId,
            String name,
            BigDecimal amount,
            LocalDate date) {

        CustomerTransaction t = new CustomerTransaction();
        t.setTransactionId(id);
        t.setCustomerId(customerId);
        t.setCustomerName(name);
        t.setAmount(amount);
        t.setTransactionDate(date);

        return t;
    }
}