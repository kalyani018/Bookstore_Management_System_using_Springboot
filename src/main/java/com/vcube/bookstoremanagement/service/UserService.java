package com.vcube.bookstoremanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vcube.bookstoremanagement.Repository.UserRepo;
import com.vcube.bookstoremanagement.exception.ResourceNotFoundException;
import com.vcube.bookstoremanagement.model.User;
import com.vcube.bookstoremanagement.security.JwtUtil;

@Service
public class UserService {

	@Autowired
	private UserRepo userRepo;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private JwtUtil jwtUtil;

	public User registerUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepo.save(user);
	}

	public User getUserByEmail(String email) {
		return userRepo.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}

	public String loginUser(String email, String password) {

		User user = userRepo.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		if (passwordEncoder.matches(password, user.getPassword())) {
			return jwtUtil.generateToken(email);
		} else {
			throw new RuntimeException("Invalid credentials");
		}
	}

}
