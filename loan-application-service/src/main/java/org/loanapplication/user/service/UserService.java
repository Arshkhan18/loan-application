package org.loanapplication.user.service;

import org.loanapplication.user.dto.request.CreateUserRequest;
import org.loanapplication.user.dto.response.UserResponse;
import org.loanapplication.user.entity.User;
import org.loanapplication.user.exception.DuplicateEmailException;
import org.loanapplication.user.exception.UserNotFoundException;
import org.loanapplication.user.mapper.UserMapper;
import org.loanapplication.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository,
                       UserMapper userMapper) {

        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateEmailException();
        }

        User user = userMapper.toEntity(request);

        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        return userMapper.toResponse(user);
    }
}