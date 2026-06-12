package com.reward.services.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.reward.services.exception.CustomerNotFoundException;
import com.reward.services.model.CustomerTransaction;
import com.reward.services.model.RewardResponse;
import com.reward.services.repository.TransactionRepository;
import com.reward.services.service.RewardCalculator;

@ExtendWith(MockitoExtension.class)
class RewardServiceImplTest {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private RewardCalculator rewardCalculator;

    @InjectMocks
    private RewardServiceImpl rewardService;

    @Test
    void customerNotFoundForRewards() {

        when(transactionRepository.findByCustomerIdAndTransactionDateBetween(
                eq(999L), any(), any()))
                .thenReturn(Collections.emptyList());

        assertThrows(CustomerNotFoundException.class,
                () -> rewardService.getRewardsByCustomerId(999L));
    }

    @Test
    void invalidCustomerIdForRewards() {

        assertThrows(IllegalArgumentException.class,
                () -> rewardService.getRewardsByCustomerId(0L));
    }

    @Test
    void nullCustomerIdForRewards() {

        assertThrows(IllegalArgumentException.class,
                () -> rewardService.getRewardsByCustomerId(null));
    }

    @Test
    void rewardsForValidCustomer() {

    	CustomerTransaction txn = buildTransaction(
                201L,
                "HariHara",
                BigDecimal.valueOf(120.0),
                LocalDate.now());

        when(transactionRepository.findByCustomerIdAndTransactionDateBetween(
                eq(201L), any(), any()))
                .thenReturn(List.of(txn));

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(120.0)))
                .thenReturn(90);

        RewardResponse response =
                rewardService.getRewardsByCustomerId(201L);

        assertNotNull(response);
        assertEquals(201L, response.getCustomerId());
        assertEquals("HariHara", response.getCustomerName());
        assertEquals(90, response.getTotalPoints());
    }

    @Test
    void rewardsAcrossMultipleMonths() {

    	CustomerTransaction jan = buildTransaction(
                201L,
                "HariHara",
                BigDecimal.valueOf(120.0),
                LocalDate.now().minusMonths(2));

    	CustomerTransaction feb = buildTransaction(
                201L,
                "HariHara",
                BigDecimal.valueOf(80.0),
                LocalDate.now().minusMonths(1));

        when(transactionRepository.findByCustomerIdAndTransactionDateBetween(
                eq(201L), any(), any()))
                .thenReturn(List.of(jan, feb));

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(120.0)))
                .thenReturn(90);

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(80.0)))
                .thenReturn(30);

        RewardResponse response =
                rewardService.getRewardsByCustomerId(201L);

        assertEquals(2, response.getMonthlyRewards().size());
        assertEquals(120, response.getTotalPoints());
    }

    @Test
    void rewardBoundaryAmounts() {

    	CustomerTransaction t50 = buildTransaction(
                201L,
                "HariHara",
                BigDecimal.valueOf(50.0),
                LocalDate.now());

    	CustomerTransaction t100 = buildTransaction(
                201L,
                "HariHara",
                BigDecimal.valueOf(100.0),
                LocalDate.now());

        when(transactionRepository.findByCustomerIdAndTransactionDateBetween(
                eq(201L), any(), any()))
                .thenReturn(List.of(t50, t100));

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(50.0)))
                .thenReturn(0);

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(100.0)))
                .thenReturn(50);

        RewardResponse response =
                rewardService.getRewardsByCustomerId(201L);

        assertEquals(50, response.getTotalPoints());
    }

    @Test
    void rewardsBelowThreshold() {

    	CustomerTransaction t1 = buildTransaction(
                201L,
                "HariHara",
                BigDecimal.valueOf(30.0),
                LocalDate.now());

    	CustomerTransaction t2 = buildTransaction(
                201L,
                "HariHara",
                BigDecimal.valueOf(45.0),
                LocalDate.now());

        when(transactionRepository.findByCustomerIdAndTransactionDateBetween(
                eq(201L), any(), any()))
                .thenReturn(List.of(t1, t2));

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(30.0)))
                .thenReturn(0);

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(45.0)))
                .thenReturn(0);

        RewardResponse response =
                rewardService.getRewardsByCustomerId(201L);

        assertEquals(0, response.getTotalPoints());
    }

    @Test
    void negativeTransactionAmount() {

    	CustomerTransaction txn = buildTransaction(
                201L,
                "HariHara",
                BigDecimal.valueOf(-50.0),
                LocalDate.now());

        when(transactionRepository.findByCustomerIdAndTransactionDateBetween(
                eq(201L), any(), any()))
                .thenReturn(List.of(txn));

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(-50.0)))
                .thenReturn(0);

        RewardResponse response =
                rewardService.getRewardsByCustomerId(201L);

        assertEquals(0, response.getTotalPoints());
    }

    @Test
    void rewardsForAllCustomers() {

    	CustomerTransaction t1 = buildTransaction(
                201L,
                "HariHara",
                BigDecimal.valueOf(120.0),
                LocalDate.now());

    	CustomerTransaction t2 = buildTransaction(
                202L,
                "Dileep",
                BigDecimal.valueOf(180.0),
                LocalDate.now());

        when(transactionRepository.findByTransactionDateBetween(
                any(), any()))
                .thenReturn(List.of(t1, t2));

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(120.0)))
                .thenReturn(90);

        when(rewardCalculator.calculate(
                BigDecimal.valueOf(180.0)))
                .thenReturn(210);

        List<RewardResponse> responses =
                rewardService.getAllCustomerRewards();

        assertNotNull(responses);
        assertEquals(2, responses.size());
    }

    @Test
    void emptyRewardsWhenNoTransactions() {

        when(transactionRepository.findByTransactionDateBetween(
                any(), any()))
                .thenReturn(Collections.emptyList());

        List<RewardResponse> responses =
                rewardService.getAllCustomerRewards();

        assertNotNull(responses);
        assertTrue(responses.isEmpty());
    }

    private CustomerTransaction buildTransaction(
            Long customerId,
            String name,
            BigDecimal amount,
            LocalDate date) {

    	CustomerTransaction t = new CustomerTransaction();
        t.setCustomerId(customerId);
        t.setCustomerName(name);
        t.setAmount(amount);
        t.setTransactionDate(date);

        return t;
    }
}