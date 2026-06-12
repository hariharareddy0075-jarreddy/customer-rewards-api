package com.reward.services.service.impl;

import java.time.LocalDate;
import java.time.Month;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.reward.services.exception.CustomerNotFoundException;
import com.reward.services.model.CustomerTransaction;
import com.reward.services.model.MonthlyReward;
import com.reward.services.model.RewardResponse;
import com.reward.services.repository.TransactionRepository;
import com.reward.services.service.RewardCalculator;
import com.reward.services.service.RewardService;

/**
 * Service implementation for calculating customer rewards.
 */

@Service
public class RewardServiceImpl implements RewardService {

	private final TransactionRepository repository;
	private final RewardCalculator rewardCalculator;

	@Value("${rewards.last.months}")
	private int rewardMonths;

	public RewardServiceImpl(TransactionRepository repository, RewardCalculator rewardCalculator) {
		this.repository = repository;
		this.rewardCalculator = rewardCalculator;
	}

	/**
	 * Returns reward details for a specific customer.
	 */
	@Override
	public RewardResponse getRewardsByCustomerId(Long customerId) {
		
		if (customerId == null || customerId <= 0) {
	        throw new IllegalArgumentException("Customer id must be greater than 0");
	    }

		LocalDate endDate = LocalDate.now();
		LocalDate startDate = endDate.minusMonths(rewardMonths);

		List<CustomerTransaction> transactions =
				repository.findByCustomerIdAndTransactionDateBetween(customerId, startDate, endDate);

		if (transactions.isEmpty()) {
			throw new CustomerNotFoundException("Customer not found with id: " + customerId);
		}

		return buildRewardResponse(transactions);
	}

	/**
	 * Returns reward details for all customers.
	 */
	@Override
	public List<RewardResponse> getAllCustomerRewards() {

		LocalDate endDate = LocalDate.now();
		LocalDate startDate = endDate.minusMonths(rewardMonths);

		List<CustomerTransaction> transactions = repository.findByTransactionDateBetween(startDate, endDate);

		Map<Long, List<CustomerTransaction>> customerTransactions = transactions.stream()
				.collect(Collectors.groupingBy(CustomerTransaction::getCustomerId));

		return customerTransactions.values().stream()
				.map(this::buildRewardResponse)
				.sorted(Comparator.comparing(RewardResponse::getCustomerId))
				.toList();
	}

	/**
	 * Builds reward response including monthly and total reward points.
	 */
	private RewardResponse buildRewardResponse(List<CustomerTransaction> transactions) {

		Map<Month, Integer> monthlyRewards = transactions.stream()
				.collect(Collectors.groupingBy(
						t -> t.getTransactionDate().getMonth(),
						Collectors.summingInt(t -> rewardCalculator.calculate(t.getAmount()))));

		List<MonthlyReward> monthlyRewardList = monthlyRewards.entrySet().stream()
				.sorted(Map.Entry.comparingByKey())
				.map(entry -> new MonthlyReward(entry.getKey().toString(), entry.getValue()))
				.toList();

		int totalPoints = monthlyRewardList.stream().mapToInt(MonthlyReward::getPoints).sum();

		CustomerTransaction first = transactions.get(0);
		return new RewardResponse(first.getCustomerId(), first.getCustomerName(), monthlyRewardList, totalPoints);
	}
}
