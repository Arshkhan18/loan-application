package org.loanapplication.client.user.exception;

public class InvalidUserServiceResponseException
        extends RuntimeException {

    public InvalidUserServiceResponseException() {

        super("Invalid response received from User Service");
    }

    public InvalidUserServiceResponseException(Throwable cause) {

        super("Invalid response received from User Service", cause);
    }
}