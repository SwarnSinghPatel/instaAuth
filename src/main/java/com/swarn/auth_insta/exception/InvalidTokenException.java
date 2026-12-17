package com.swarn.auth_insta.exception;

// when the refresh token is revoke, invalid .notfound in the database.
// this forces user to login again rather then silently failing.

public class InvalidTokenException extends RuntimeException
{
    public InvalidTokenException(String message)
    {
        super(message);
    }
}
