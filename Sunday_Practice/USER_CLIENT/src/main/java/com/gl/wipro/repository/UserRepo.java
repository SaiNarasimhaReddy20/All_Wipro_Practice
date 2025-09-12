package com.gl.wipro.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.wipro.model.User;

public interface UserRepo extends JpaRepository<User, Long> {
   
    Optional<User> findByEmail(String email);
}
