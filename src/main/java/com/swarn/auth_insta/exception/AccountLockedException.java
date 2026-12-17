package com.swarn.auth_insta.exception;

// this exception is for the 423 , attempt 5 time now you can try login after 30 min.

public class AccountLockedException extends RuntimeException {
    public AccountLockedException(String message) {
        super(message);
    }
}
