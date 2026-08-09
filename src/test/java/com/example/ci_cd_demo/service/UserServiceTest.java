package com.example.ci_cd_demo.service;


import com.example.ci_cd_demo.entity.Users;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void shouldReturnAllUsers() {

        // Arrange
        UserService userService = new UserService();

        // Act
        List<Users> users = userService.getAllUser();

        // Assert
        assertNotNull(users);
        assertEquals(5, users.size());
    }

    @Test
    void shouldReturnUserById() {

        // Arrange
        UserService userService = new UserService();

        // Act
        Users user = userService.getUserById(1L);

        // Assert
        assertNotNull(user);
        assertEquals(1L, user.getId());
    }

    @Test
    void shouldReturnNullWhenUserDoesNotExist() {

        // Arrange
        UserService userService = new UserService();

        // Act
        Users user = userService.getUserById(999L);

        // Assert
        assertNull(user);
    }

    @Test
    void shouldCreateUser() {

        // Arrange
        UserService userService = new UserService();

        Users newUser = new Users();
        newUser.setName("Amit");
        newUser.setEmail("amit@example.com");

        // Act
        Users createdUser = userService.createUser(newUser);

        // Assert
        assertNotNull(createdUser);
        assertNotNull(createdUser.getId());
        assertEquals("Amit", createdUser.getName());
        assertEquals("amit@example.com", createdUser.getEmail());
    }
}