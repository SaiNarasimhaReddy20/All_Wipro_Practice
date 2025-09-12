package com.gl.wipro.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gl.wipro.model.Owner;
import com.gl.wipro.repository.OwnerRepo;

@Service
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepo ownerRepo;
    private final PasswordEncoder passwordEncoder;

    public OwnerServiceImpl(OwnerRepo ownerRepo, PasswordEncoder passwordEncoder) {
        this.ownerRepo = ownerRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Owner registerOwner(Owner owner) {
        owner.setPassword(passwordEncoder.encode(owner.getPassword())); // hash password
        return ownerRepo.save(owner);
    }

    @Override
    public List<Owner> getAllOwners() {
        return ownerRepo.findAll();
    }

    @Override
    public Owner getOwnerById(Long id) {
        return ownerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
    }

    @Override
    public Owner updateOwner(Long id, Owner owner) {
        Owner existing = getOwnerById(id);
        existing.setCompanyName(owner.getCompanyName());
        existing.setEmail(owner.getEmail());
        return ownerRepo.save(existing);
    }

    @Override
    public void deleteOwner(Long id) {
        ownerRepo.deleteById(id);
    }
    
    @Override
    public Owner findByEmail(String email) {
        return ownerRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Owner not found with email: " + email));
    }

}
