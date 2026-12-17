package com.swarn.auth_insta.exception;

// when the use forget password or otp verified not email is not registered.

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
