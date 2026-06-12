package com.reward.services.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class RewardCalculatorTest {

    private final RewardCalculator calculator = new RewardCalculator();

    @Test
    void calculateReturnsZeroPointsForAmountBelowFifty() {
        assertEquals(0, calculator.calculate(BigDecimal.valueOf(25)));
    }

    @Test
    void calculateReturnsZeroPointsForZeroAmount() {
        assertEquals(0, calculator.calculate(BigDecimal.ZERO));
    }

    @Test
    void calculateReturnsZeroPointsForNegativeAmount() {
        assertEquals(0, calculator.calculate(BigDecimal.valueOf(-10)));
    }

    @Test
    void calculateReturnsZeroPointsForAmountEqualToFifty() {
        assertEquals(0, calculator.calculate(BigDecimal.valueOf(50)));
    }

    @Test
    void calculateReturnsOnePointForAmountFiftyOne() {
        assertEquals(1, calculator.calculate(BigDecimal.valueOf(51)));
    }

    @Test
    void calculateReturnsTwentyFivePointsForAmountSeventyFive() {
        assertEquals(25, calculator.calculate(BigDecimal.valueOf(75)));
    }

    @Test
    void calculateReturnsFortyNinePointsForAmountNinetyNine() {
        assertEquals(49, calculator.calculate(BigDecimal.valueOf(99)));
    }

    @Test
    void calculateReturnsFiftyPointsForAmountOneHundred() {
        assertEquals(50, calculator.calculate(BigDecimal.valueOf(100)));
    }

    @Test
    void calculateReturnsFiftyTwoPointsForAmountOneHundredOne() {
        assertEquals(52, calculator.calculate(BigDecimal.valueOf(101)));
    }

    @Test
    void calculateReturnsNinetyPointsForAmountOneHundredTwenty() {
        assertEquals(90, calculator.calculate(BigDecimal.valueOf(120)));
    }

    @Test
    void calculateReturnsTwoHundredFiftyPointsForAmountTwoHundred() {
        assertEquals(250, calculator.calculate(BigDecimal.valueOf(200)));
    }

    @Test
    void calculateReturnsThreeHundredFiftyPointsForAmountTwoHundredFifty() {
        assertEquals(350, calculator.calculate(BigDecimal.valueOf(250)));
    }

    @Test
    void calculateReturnsZeroPointsForNullAmount() {
        assertEquals(0, calculator.calculate(null));
    }
}