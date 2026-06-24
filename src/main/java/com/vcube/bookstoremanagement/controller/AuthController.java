package com.vcube.bookstoremanagement.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.bookstoremanagement.model.User;
import com.vcube.bookstoremanagement.service.UserService;

import org.springframework.web.bind.annotation.RequestBody;
@RestController
@RequestMapping("/api/auth")
public class AuthController {

	 @Autowired
	    private UserService userService;

	    // Register user
	    @PostMapping("/register")
	    public User registerUser(@RequestBody User user) {
	        return userService.registerUser(user);
	    }

	    // Login user
	    @PostMapping("/login")
	    public Map<String, String> loginUser(@RequestBody User user) {
	        String token = userService.loginUser(user.getEmail(), user.getPassword());
	        return Map.of("token", token);
	    }
}
