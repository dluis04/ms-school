package com.schoolapp.infrastructure.persistence.adapter;

import com.schoolapp.application.port.out.UserRepositoryPort;
import com.schoolapp.domain.model.User;
import com.schoolapp.infrastructure.persistence.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adapter for user persistence operations.
 */
@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepositoryPort {
    
    private final UserRepository userRepository;
    
    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
} 