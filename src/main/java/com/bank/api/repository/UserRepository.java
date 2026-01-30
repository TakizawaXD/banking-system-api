package com.bank.api.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.api.model.AppUser;

public interface UserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);

    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);
}
