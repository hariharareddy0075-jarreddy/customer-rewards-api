package com.reward.services.service;

import java.util.List;

/**
 * Service responsible for calculating customer reward points.
 */
import com.reward.services.model.RewardResponse;

public interface RewardService {

	/**
     * Returns monthly and total rewards for a customer.
     *
     * @param customerId customer identifier
     * @return reward details
     */
	RewardResponse getRewardsByCustomerId(Long customerId);

	/**
     * Returns rewards for all customers.
     *
     * @return list of customer rewards
     */
	List<RewardResponse> getAllCustomerRewards();
}
