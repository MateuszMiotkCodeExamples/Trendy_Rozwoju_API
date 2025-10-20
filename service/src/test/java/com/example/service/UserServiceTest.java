package com.example.service;

import com.example.common.model.User;
import com.example.common.model.UserDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testy jednostkowe dla UserService.
 * Sprawdzają logikę biznesową w izolacji (bez Spring Context).
 */
class UserServiceTest {

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
    }

    @Test
    void shouldGetAllUsers() {
        // When
        List<User> users = userService.getAllUsers();

        // Then
        assertNotNull(users);
        assertEquals(3, users.size());
        assertTrue(users.stream().anyMatch(u -> u.getName().equals("Jan Kowalski")));
    }

    @Test
    void shouldGetUserById() {
        // Given
        Long userId = 1L;

        // When
        Optional<User> user = userService.getUserById(userId);

        // Then
        assertTrue(user.isPresent());
        assertEquals("Jan Kowalski", user.get().getName());
    }

    @Test
    void shouldReturnEmptyOptionalForNonExistentUser() {
        // Given
        Long nonExistentId = 999L;

        // When
        Optional<User> user = userService.getUserById(nonExistentId);

        // Then
        assertFalse(user.isPresent());
    }

    @Test
    void shouldCreateNewUser() {
        // Given
        UserDto userDto = new UserDto("Test User", "test@example.com", "USER");
        long initialCount = userService.getUserCount();

        // When
        User createdUser = userService.createUser(userDto);

        // Then
        assertNotNull(createdUser);
        assertNotNull(createdUser.getId());
        assertEquals("Test User", createdUser.getName());
        assertEquals("test@example.com", createdUser.getEmail());
        assertEquals("USER", createdUser.getRole());
        assertEquals(initialCount + 1, userService.getUserCount());
    }

    @Test
    void shouldUpdateExistingUser() {
        // Given
        Long userId = 1L;
        UserDto updateDto = new UserDto("Updated Name", "updated@example.com", "ADMIN");

        // When
        Optional<User> updatedUser = userService.updateUser(userId, updateDto);

        // Then
        assertTrue(updatedUser.isPresent());
        assertEquals("Updated Name", updatedUser.get().getName());
        assertEquals("updated@example.com", updatedUser.get().getEmail());
    }

    @Test
    void shouldReturnEmptyOptionalWhenUpdatingNonExistentUser() {
        // Given
        Long nonExistentId = 999L;
        UserDto updateDto = new UserDto("Test", "test@example.com", "USER");

        // When
        Optional<User> result = userService.updateUser(nonExistentId, updateDto);

        // Then
        assertFalse(result.isPresent());
    }

    @Test
    void shouldDeleteUser() {
        // Given
        Long userId = 2L;
        long initialCount = userService.getUserCount();

        // When
        boolean deleted = userService.deleteUser(userId);

        // Then
        assertTrue(deleted);
        assertEquals(initialCount - 1, userService.getUserCount());
        assertFalse(userService.getUserById(userId).isPresent());
    }

    @Test
    void shouldReturnFalseWhenDeletingNonExistentUser() {
        // Given
        Long nonExistentId = 999L;

        // When
        boolean deleted = userService.deleteUser(nonExistentId);

        // Then
        assertFalse(deleted);
    }

    @Test
    void shouldGetUserCount() {
        // When
        long count = userService.getUserCount();

        // Then
        assertEquals(3, count);
    }
}

