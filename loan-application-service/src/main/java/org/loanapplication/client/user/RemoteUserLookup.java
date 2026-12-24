package org.loanapplication.client.user;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RemoteUserLookup implements UserLookup {

    private final RestClient restClient;

    public RemoteUserLookup(
            @Qualifier("userRestClient") RestClient restClient) {

        this.restClient = restClient;
    }

    @Override
    public UserSummary getUserById(Long userId) {

        UserSummary user = restClient.get()
                .uri("/api/users/{id}", userId)
                .retrieve()
                .body(UserSummary.class);

        if (user == null
                || user.id() == null
                || !userId.equals(user.id())
                || user.dateOfBirth() == null) {

            throw new IllegalStateException(
                    "Invalid response received from User Service"
            );
        }

        return user;
    }
}