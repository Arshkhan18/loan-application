package org.loanapplication.client.user.exception;

public class UserServiceUnavailableException
        extends RuntimeException {

    public UserServiceUnavailableException(Throwable cause) {

        super("User service is currently unavailable", cause);
    }
}