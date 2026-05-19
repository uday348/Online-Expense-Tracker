package com.virtusa.user_service.service;

import java.util.List;
import com.virtusa.user_service.entity.User;
import com.virtusa.user_service.dto.RegisterRequest;
import com.virtusa.user_service.dto.LoginRequest;

public interface UserService {

    String register(RegisterRequest request);

    String login(LoginRequest request);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    String deleteUser(Long id);
}