package com.example.client;


import org.springframework.stereotype.Component;

@Component
public class UserServiceFallback implements UserServiceClient {

    @Override
    public UserDTO getUserById(Long id) {
        return createDefaultUserDTO();
    }

    @Override
    public UserDTO getUserByUsername(String username) {
        return createDefaultUserDTO();
    }

    private UserDTO createDefaultUserDTO() {
        return new UserDTO(0L, "unknown", "unknown@example.com", "USER", null, null);
    }
}
