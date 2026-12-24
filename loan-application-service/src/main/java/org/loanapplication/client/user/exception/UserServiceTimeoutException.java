package org.loanapplication.client.user.exception;

public class UserServiceTimeoutException
        extends RuntimeException {

    public UserServiceTimeoutException(Throwable cause) {

        super("User service request timed out", cause);
    }
}