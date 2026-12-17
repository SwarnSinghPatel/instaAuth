package com.swarn.auth_insta.exception;

//before verification if you try to login, means before click on otp email try to login.

public class EmailNotVerifiedException extends RuntimeException {
    public EmailNotVerifiedException(String message) {
        super(message);
    }
}
