package com.virtusa.user_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.virtusa.user_service.entity.User;
import com.virtusa.user_service.repository.UserRepository;
import com.virtusa.user_service.dto.RegisterRequest;
import com.virtusa.user_service.config.JwtUtil;
import com.virtusa.user_service.dto.LoginRequest;
import com.virtusa.user_service.exception.UnauthorizedException;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String register(RegisterRequest request) {

        log.info("Registering new user: {}", request.getEmail());

        if (userRepository.findByEmail(request.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        log.info("User registered successfully");

        return "User Registered Successfully";
    }

    @Override
    public String login(LoginRequest request) {

        log.info("Login attempt for email: {}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail());

        if (user == null) {
            log.error("User not found");
            throw new UnauthorizedException("User not found");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            log.error("Invalid password");
            throw new UnauthorizedException("Invalid credentials");
        }

        log.info("Login successful");

        return jwtUtil.generateToken(user.getEmail());
    }

    @Override
    public List<User> getAllUsers() {

        log.info("Fetching all users");

        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {

        log.info("Fetching user with id {}", id);

        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User updateUser(Long id, User updatedUser) {

        log.info("Updating user with id {}", id);

        User user = userRepository.findById(id).orElse(null);

        if (user != null) {

            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());

            if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
                user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
            }

            return userRepository.save(user);
        }

        return null;
    }

    @Override
    public String deleteUser(Long id) {

        log.info("Deleting user with id {}", id);

        userRepository.deleteById(id);

        return "User Deleted Successfully";
    }
}