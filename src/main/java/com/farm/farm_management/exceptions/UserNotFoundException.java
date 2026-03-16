package com.farm.farm_management.exceptions;

public class UserNotFoundException extends RuntimeException {

    // Constructor with a custom error message
    public UserNotFoundException(String message) {
        super(message);
    }
}
