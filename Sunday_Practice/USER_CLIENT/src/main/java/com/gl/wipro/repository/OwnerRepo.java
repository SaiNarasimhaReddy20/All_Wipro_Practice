package com.gl.wipro.repository;

import com.gl.wipro.model.Owner;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OwnerRepo extends JpaRepository<Owner, Long> {
    Optional<Owner> findByEmail(String email);
}
