package com.schoolapp.application.port.out;

import com.schoolapp.domain.model.User;

import java.util.Optional;

/**
 * Port for user repository operations.
 */
public interface UserRepositoryPort {
    
    /**
     * Find user by email.
     * @param email the email to search for
     * @return Optional containing the user if found
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Find user by id.
     * @param id the user id
     * @return Optional containing the user if found
     */
    Optional<User> findById(Long id);
} 