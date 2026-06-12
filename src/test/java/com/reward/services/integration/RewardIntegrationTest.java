package com.reward.services.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class RewardIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnRewardsForValidCustomer() throws Exception {

        mockMvc.perform(get("/api/customers/201"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.customerId").value(201))
                .andExpect(jsonPath("$.customerName").value("HariHara"))
                .andExpect(jsonPath("$.totalPoints").exists())
                .andExpect(jsonPath("$.monthlyRewards").isArray());
    }

    @Test
    void shouldReturnNotFoundForUnknownCustomer() throws Exception {

        mockMvc.perform(get("/api/customers/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnBadRequestForInvalidCustomerId() throws Exception {

        mockMvc.perform(get("/api/customers/0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestForNegativeCustomerId() throws Exception {

        mockMvc.perform(get("/api/customers/-1"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnCorrectRewardPointsForCustomer() throws Exception {

        mockMvc.perform(get("/api/customers/201"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalPoints").value(475));
    }

    @Test
    void shouldReturnMonthlyRewardBreakdown() throws Exception {

        mockMvc.perform(get("/api/customers/202"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.monthlyRewards").isArray())
                .andExpect(jsonPath("$.monthlyRewards[0].month").exists())
                .andExpect(jsonPath("$.monthlyRewards[0].points").exists());
    }

    @Test
    void shouldExcludeCustomerOutsideRewardWindow() throws Exception {

        mockMvc.perform(get("/api/customers/206"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnRewardsForAllActiveCustomers() throws Exception {

        mockMvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(5))
                .andExpect(jsonPath("$[0].customerId").exists())
                .andExpect(jsonPath("$[0].customerName").exists())
                .andExpect(jsonPath("$[0].totalPoints").exists())
                .andExpect(jsonPath("$[0].monthlyRewards").isArray());
    }

    @Test
    void shouldNotIncludeInactiveCustomerRewards() throws Exception {

        mockMvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[?(@.customerId == 206)]").doesNotExist());
    }
}