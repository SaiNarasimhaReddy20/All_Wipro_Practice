package com.gl.wipro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.gl.wipro.model.Owner;
import com.gl.wipro.repository.OwnerRepo;

@Service
public class OwnerUserDetailService implements UserDetailsService {

    @Autowired
    private OwnerRepo ownerRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Owner owner = ownerRepo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Owner not found with email: " + email));

        return org.springframework.security.core.userdetails.User
                .withUsername(owner.getEmail())
                .password(owner.getPassword())
                .authorities("OWNER")
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
}
