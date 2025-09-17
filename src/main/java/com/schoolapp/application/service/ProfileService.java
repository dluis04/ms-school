package com.schoolapp.application.service;

import com.schoolapp.application.dto.ProfileResponse;
import com.schoolapp.application.mapper.UserMapper;
import com.schoolapp.application.port.in.ProfileUseCase;
import com.schoolapp.application.port.out.UserRepositoryPort;
import com.schoolapp.domain.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Service for profile operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProfileService implements ProfileUseCase {
    
    private final UserRepositoryPort userRepositoryPort;
    private final UserMapper userMapper;
    
    @Override
    public ProfileResponse getProfile(String userId) {
        log.info("Getting profile for user: {}", userId);
        
        User user = userRepositoryPort.findById(Long.valueOf(userId))
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        ProfileResponse response = userMapper.toProfileResponse(user);
        
        log.info("Profile retrieved successfully for user: {}", userId);
        return response;
    }
} 