package org.loanapplication.user.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.loanapplication.user.dto.request.CreateUserRequest;
import org.loanapplication.user.dto.response.UserResponse;
import org.loanapplication.user.entity.User;
import org.loanapplication.user.exception.DuplicateEmailException;
import org.loanapplication.user.exception.UserNotFoundException;
import org.loanapplication.user.mapper.UserMapper;
import org.loanapplication.user.repository.UserRepository;
import org.loanapplication.user.service.UserService;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCreateUserSuccessfully() {

        // Arrange
        CreateUserRequest request = new CreateUserRequest(
                "Arsh Khan",
                "arsh@example.com",
                LocalDate.of(2004, 5, 15),
                "Ranchi"
        );

        User user = new User(
                request.name(),
                request.email(),
                request.dateOfBirth(),
                request.address()
        );

        User savedUser = new User(
                request.name(),
                request.email(),
                request.dateOfBirth(),
                request.address()
        );

        UserResponse expectedResponse = new UserResponse(
                1L,
                "Arsh Khan",
                "arsh@example.com",
                LocalDate.of(2004, 5, 15),
                "Ranchi",
                LocalDateTime.of(2026, 12, 23, 10, 30)
        );

        when(userRepository.existsByEmail(request.email()))
                .thenReturn(false);

        when(userMapper.toEntity(request))
                .thenReturn(user);

        when(userRepository.save(user))
                .thenReturn(savedUser);

        when(userMapper.toResponse(savedUser))
                .thenReturn(expectedResponse);

        // Act
        UserResponse actualResponse = userService.createUser(request);

        // Assert
        assertNotNull(actualResponse);
        assertEquals(expectedResponse, actualResponse);

        verify(userRepository).existsByEmail(request.email());
        verify(userMapper).toEntity(request);
        verify(userRepository).save(user);
        verify(userMapper).toResponse(savedUser);
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {

        // Arrange
        CreateUserRequest request = new CreateUserRequest(
                "Arsh Khan",
                "arsh@example.com",
                LocalDate.of(2004, 5, 15),
                "Ranchi"
        );

        when(userRepository.existsByEmail(request.email()))
                .thenReturn(true);

        // Act and Assert
        DuplicateEmailException exception = assertThrows(
                DuplicateEmailException.class,
                () -> userService.createUser(request)
        );

        assertEquals("Email already registered", exception.getMessage());

        verify(userRepository).existsByEmail(request.email());
        verify(userRepository, never()).save(any(User.class));
        verifyNoInteractions(userMapper);
    }

    @Test
    void shouldReturnUserWhenIdExists() {

        // Arrange
        Long userId = 1L;

        User user = new User(
                "Arsh Khan",
                "arsh@example.com",
                LocalDate.of(2004, 5, 15),
                "Ranchi"
        );

        UserResponse expectedResponse = new UserResponse(
                1L,
                "Arsh Khan",
                "arsh@example.com",
                LocalDate.of(2004, 5, 15),
                "Ranchi",
                LocalDateTime.of(2026, 12, 23, 10, 30)
        );

        when(userRepository.findById(userId))
                .thenReturn(Optional.of(user));

        when(userMapper.toResponse(user))
                .thenReturn(expectedResponse);

        // Act
        UserResponse actualResponse = userService.getUserById(userId);

        // Assert
        assertNotNull(actualResponse);
        assertEquals(expectedResponse, actualResponse);

        verify(userRepository).findById(userId);
        verify(userMapper).toResponse(user);
    }

    @Test
    void shouldThrowExceptionWhenUserDoesNotExist() {

        // Arrange
        Long userId = 100L;

        when(userRepository.findById(userId))
                .thenReturn(Optional.empty());

        // Act and Assert
        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> userService.getUserById(userId)
        );

        assertEquals(
                "User not found with id: " + userId,
                exception.getMessage()
        );

        verify(userRepository).findById(userId);
        verifyNoInteractions(userMapper);
    }
}