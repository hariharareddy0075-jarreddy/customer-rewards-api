package com.reward.services.exception;

/**
 * Exception thrown when the requested customer is not found.
 */
public class CustomerNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public CustomerNotFoundException(String message) {
		super(message);
	}
}