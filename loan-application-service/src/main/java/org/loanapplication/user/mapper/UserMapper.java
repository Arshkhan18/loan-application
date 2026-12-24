package org.loanapplication.user.mapper;

import org.loanapplication.user.dto.request.CreateUserRequest;
import org.loanapplication.user.dto.response.UserResponse;
import org.loanapplication.user.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(CreateUserRequest request) {

        return new User(
                request.name(),
                request.email(),
                request.dateOfBirth(),
                request.address()
        );
    }

    public UserResponse toResponse(User user) {

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getDateOfBirth(),
                user.getAddress(),
                user.getCreatedAt()
        );
    }
}