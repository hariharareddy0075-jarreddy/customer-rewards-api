package com.reward.services.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.reward.services.model.MonthlyReward;
import com.reward.services.model.RewardResponse;
import com.reward.services.service.RewardService;

@ExtendWith(MockitoExtension.class)
class RewardControllerTest {

    @Mock
    private RewardService rewardService;

    @InjectMocks
    private RewardController rewardController;

    @Test
    void shouldReturnRewardsForValidCustomer() {

        Long customerId = 201L;

        RewardResponse mockResponse = new RewardResponse(
                customerId,
                "HariHara",
                List.of(new MonthlyReward(
                        LocalDate.now().getMonth().toString(),
                        90)),
                90);

        when(rewardService.getRewardsByCustomerId(customerId))
                .thenReturn(mockResponse);

        RewardResponse response = rewardController.getRewards(customerId);

        assertNotNull(response);
        assertEquals(customerId, response.getCustomerId());
        assertEquals("HariHara", response.getCustomerName());
        assertEquals(90, response.getTotalPoints());
        assertFalse(response.getMonthlyRewards().isEmpty());

        verify(rewardService).getRewardsByCustomerId(customerId);
    }

    @Test
    void shouldInvokeRewardService() {

        Long customerId = 202L;

        when(rewardService.getRewardsByCustomerId(customerId))
                .thenReturn(
                        new RewardResponse(
                                customerId,
                                "Dileep",
                                List.of(),
                                0));

        rewardController.getRewards(customerId);

        verify(rewardService, times(1))
                .getRewardsByCustomerId(customerId);
    }

    @Test
    void shouldReturnRewardsForAllCustomers() {

        List<RewardResponse> mockResponses = List.of(
                new RewardResponse(
                        201L,
                        "HariHara",
                        List.of(new MonthlyReward(
                                LocalDate.now().getMonth().toString(),
                                90)),
                        90),

                new RewardResponse(
                        202L,
                        "Dileep",
                        List.of(new MonthlyReward(
                                LocalDate.now().getMonth().toString(),
                                210)),
                        210));

        when(rewardService.getAllCustomerRewards())
                .thenReturn(mockResponses);

        List<RewardResponse> response =
                rewardController.getAllCustomers();

        assertNotNull(response);
        assertEquals(2, response.size());
        assertEquals("HariHara", response.get(0).getCustomerName());

        verify(rewardService).getAllCustomerRewards();
    }

    @Test
    void shouldReturnEmptyCustomerRewards() {

        when(rewardService.getAllCustomerRewards())
                .thenReturn(List.of());

        List<RewardResponse> response =
                rewardController.getAllCustomers();

        assertNotNull(response);
        assertTrue(response.isEmpty());
    }
}