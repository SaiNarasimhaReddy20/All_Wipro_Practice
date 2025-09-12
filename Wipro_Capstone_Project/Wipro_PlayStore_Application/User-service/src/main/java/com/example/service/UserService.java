package com.example.service;


import java.util.Map;

import com.example.entity.User;

public interface UserService {
    User registerUser(String username, String password, String email, String role);
    User authenticateUser(String username, String password);
    User getUserById(Long id);
	User getUserByUsername(String username);
	Map<String, String> loginUser(String username, String password);
	
}
