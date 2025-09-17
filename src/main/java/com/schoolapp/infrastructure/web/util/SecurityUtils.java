package com.schoolapp.infrastructure.web.util;

import com.schoolapp.application.port.out.UserRepositoryPort;
import com.schoolapp.domain.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 * Utility class for security operations.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class SecurityUtils {
    
    private final UserRepositoryPort userRepositoryPort;
    
    /**
     * Get the current user ID from the security context.
     * @return current user ID as string
     */
    public String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("User not authenticated");
        }
        
        String email = authentication.getName();
        User user = userRepositoryPort.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        return user.getId().toString();
    }
    
    /**
     * Get the current user from the security context.
     * @return current user
     */
    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("User not authenticated");
        }
        
        String email = authentication.getName();
        return userRepositoryPort.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
    }
} 