package com.swarn.auth_insta.exception;

//When the otp not match what is in the redis.
// or it has already been expired.

public class InvalidOtpException extends RuntimeException
{
    public InvalidOtpException(String message)
    {
        super(message);
    }
}
