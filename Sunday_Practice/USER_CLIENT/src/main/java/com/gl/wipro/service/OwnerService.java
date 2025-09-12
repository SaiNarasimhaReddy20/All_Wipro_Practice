package com.gl.wipro.service;

import java.util.List;

import com.gl.wipro.model.Owner;

public interface OwnerService {
    Owner registerOwner(Owner owner);
    List<Owner> getAllOwners();
    Owner getOwnerById(Long id);
    Owner updateOwner(Long id, Owner owner);
    void deleteOwner(Long id);
    Owner findByEmail(String email);
}
