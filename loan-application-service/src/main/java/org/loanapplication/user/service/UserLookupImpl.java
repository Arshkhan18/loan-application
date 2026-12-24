package org.loanapplication.user.service;

import org.loanapplication.user.api.UserLookup;
import org.loanapplication.user.api.UserSummary;
import org.loanapplication.user.dto.response.UserResponse;

import org.springframework.stereotype.Service;

@Service
public class UserLookupImpl implements UserLookup {

    private final UserService userService;

    public UserLookupImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserSummary getUserById(Long userId) {

        UserResponse user = userService.getUserById(userId);

        return new UserSummary(
                user.id(),
                user.dateOfBirth()
        );
    }
}