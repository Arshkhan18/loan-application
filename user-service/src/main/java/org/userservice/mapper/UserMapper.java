package org.userservice.mapper;

import org.userservice.dto.request.CreateUserRequest;
import org.userservice.dto.response.UserResponse;
import org.userservice.entity.User;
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