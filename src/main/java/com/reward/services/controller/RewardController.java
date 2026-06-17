package com.reward.services.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reward.services.model.RewardResponse;
import com.reward.services.service.RewardService;

import jakarta.validation.constraints.Positive;


/**
 * REST controller that exposes APIs to retrieve
 * reward points for customers.
 */
@RestController
@Validated
@RequestMapping("/api/customers")
public class RewardController {

	private final RewardService rewardService;

	public RewardController(RewardService rewardService) {
		this.rewardService = rewardService;
	}

	
	/**
	 * Returns reward details for a specific customer.
	 *
	 * @param customerId unique customer identifier
	 * @return reward information for the customer
	 */
	@GetMapping("/{customerId}")
	public RewardResponse getRewards(@PathVariable @Positive Long customerId) {
		return rewardService.getRewardsByCustomerId(customerId);
	}

	/**
	 * Returns reward details for all customers.
	 *
	 * @return list of customer rewards
	 */
	@GetMapping
	public List<RewardResponse> getAllCustomers() {
		return rewardService.getAllCustomerRewards();
	}
}
