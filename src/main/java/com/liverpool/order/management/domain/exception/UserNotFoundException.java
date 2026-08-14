package com.liverpool.order.management.domain.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String userId) {
        super("User not found with userId: " + userId);
    }
}
