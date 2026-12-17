package com.swarn.auth_insta.exception;

//this exception http 409 conflict , when already register email or username.

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
