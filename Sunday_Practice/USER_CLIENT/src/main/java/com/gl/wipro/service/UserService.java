package com.gl.wipro.service;

import java.util.List;

import com.gl.wipro.model.User;

public interface UserService {
    User registerUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    User findByEmail(String email);
}
