package com.virtusa.user_service.service;

import com.virtusa.user_service.config.JwtUtil;
import com.virtusa.user_service.dto.LoginRequest;
import com.virtusa.user_service.dto.RegisterRequest;
import com.virtusa.user_service.entity.User;
import com.virtusa.user_service.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegister() {

        RegisterRequest request = new RegisterRequest();
        request.setName("Uday");
        request.setEmail("uday@test.com");
        request.setPassword("1234");

        when(userRepository.findByEmail("uday@test.com")).thenReturn(null);
        when(passwordEncoder.encode("1234")).thenReturn("encoded1234");

        String result = userService.register(request);

        assertEquals("User Registered Successfully", result);
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testLogin() {

        LoginRequest request = new LoginRequest();
        request.setEmail("test@test.com");
        request.setPassword("1234");

        User user = new User();
        user.setEmail("test@test.com");
        user.setPassword("encoded1234");

        when(userRepository.findByEmail("test@test.com")).thenReturn(user);
        when(passwordEncoder.matches("1234", "encoded1234")).thenReturn(true);
        when(jwtUtil.generateToken("test@test.com")).thenReturn("mockToken");

        String token = userService.login(request);

        assertEquals("mockToken", token);
    }

    @Test
    void testGetAllUsers() {

        User user1 = new User();
        user1.setName("Uday");

        User user2 = new User();
        user2.setName("Kiran");

        when(userRepository.findAll()).thenReturn(Arrays.asList(user1, user2));

        List<User> users = userService.getAllUsers();

        assertEquals(2, users.size());
    }
}