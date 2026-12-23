package org.loanapplication.mapper;

import org.loanapplication.dto.request.CreateUserRequest;
import org.loanapplication.dto.response.UserResponse;
import org.loanapplication.entity.User;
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