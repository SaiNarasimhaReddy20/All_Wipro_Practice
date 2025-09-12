package com.example.service;


import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class OwnerUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // For owner service, use simple in-memory users
        if ("admin".equals(username)) {
            return User.builder()
                    .username("admin")
                    .password("{noop}admin123") // {noop} means no password encoding
                    .roles("OWNER")
                    .build();
        }
        if ("owner".equals(username)) {
            return User.builder()
                    .username("owner")
                    .password("{noop}owner123")
                    .roles("OWNER")
                    .build();
        }
        throw new UsernameNotFoundException("User not found: " + username);
    }
}