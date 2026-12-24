package org.loanapplication.client.user;

import org.loanapplication.client.user.exception.InvalidUserServiceResponseException;
import org.loanapplication.client.user.exception.UserNotFoundException;
import org.loanapplication.client.user.exception.UserServiceTimeoutException;
import org.loanapplication.client.user.exception.UserServiceUnavailableException;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.net.SocketTimeoutException;
import java.net.http.HttpTimeoutException;

@Component
public class RemoteUserLookup implements UserLookup {

    private final RestClient restClient;

    public RemoteUserLookup(
            @Qualifier("userRestClient") RestClient restClient) {

        this.restClient = restClient;
    }

    @Override
    public UserSummary getUserById(Long userId) {

        try {

            UserSummary user = restClient.get()
                    .uri("/api/users/{id}", userId)
                    .retrieve()
                    .body(UserSummary.class);

            if (user == null
                    || user.id() == null
                    || !userId.equals(user.id())
                    || user.dateOfBirth() == null) {

                throw new InvalidUserServiceResponseException();
            }

            return user;

        } catch (RestClientResponseException ex) {

            int status = ex.getStatusCode().value();

            if (status == 404) {
                throw new UserNotFoundException(userId);
            }

            if (status == 503) {
                throw new UserServiceUnavailableException(ex);
            }

            if (status == 504) {
                throw new UserServiceTimeoutException(ex);
            }

            throw new InvalidUserServiceResponseException(ex);

        } catch (ResourceAccessException ex) {

            if (isTimeout(ex)) {
                throw new UserServiceTimeoutException(ex);
            }

            throw new UserServiceUnavailableException(ex);

        } catch (RestClientException ex) {

            if (isTimeout(ex)) {
                throw new UserServiceTimeoutException(ex);
            }

            throw new InvalidUserServiceResponseException(ex);
        }
    }

    private boolean isTimeout(Throwable exception) {

        Throwable cause = exception;

        while (cause != null) {

            if (cause instanceof SocketTimeoutException
                    || cause instanceof HttpTimeoutException) {

                return true;
            }

            cause = cause.getCause();
        }

        return false;
    }
}