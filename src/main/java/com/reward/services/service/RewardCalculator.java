package com.reward.services.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

/**
 * Calculates reward points based on transaction amount.
 *
 * Rules:
 * - No points for amount <= 50
 * - 1 point for every dollar spent between 50 and 100
 * - 2 points for every dollar spent above 100
 */

@Component
public class RewardCalculator {

    public int calculate(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.valueOf(50)) <= 0) {
            return 0;
        }

        if (amount.compareTo(BigDecimal.valueOf(100)) <= 0) {
            return amount.subtract(BigDecimal.valueOf(50)).intValue();
        }

        return amount.subtract(BigDecimal.valueOf(100))
                .multiply(BigDecimal.valueOf(2))
                .add(BigDecimal.valueOf(50))
                .intValue();
    }
}