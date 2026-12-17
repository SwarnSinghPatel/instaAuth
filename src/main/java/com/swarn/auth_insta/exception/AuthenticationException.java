package com.swarn.auth_insta.exception;


// when email of password is wrong during login. http -401


public class AuthenticationException extends RuntimeException {
   public  AuthenticationException(String message) {
      super(message);
   }
   public AuthenticationException(String message, Throwable cause) {}
}
