package com.liverpool.order.management.domain.exception;

public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException(String userId) {
        super("User already exists with userId: " + userId);
    }
}
