package com.virtusa.user_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.virtusa.user_service.dto.LoginRequest;
import com.virtusa.user_service.dto.RegisterRequest;
import com.virtusa.user_service.entity.User;
import com.virtusa.user_service.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

@Autowired
private UserService userService;

@PostMapping("/register")
public String register(@Valid @RequestBody RegisterRequest request) {
 return userService.register(request);
}

@PostMapping("/login")
public String login(@Valid @RequestBody LoginRequest request) {
 return userService.login(request);
}

@GetMapping
public List<User> getAllUsers() {
 return userService.getAllUsers();
}

@GetMapping("/{id}")
public User getUserById(@PathVariable Long id) {
 return userService.getUserById(id);
}

@PutMapping("/{id}")
public User updateUser(@PathVariable Long id, @RequestBody User user) {
 return userService.updateUser(id, user);
}

@DeleteMapping("/{id}")
public String deleteUser(@PathVariable Long id) {
 return userService.deleteUser(id);
}
}