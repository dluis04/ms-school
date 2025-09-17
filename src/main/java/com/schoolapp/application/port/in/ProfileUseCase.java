package com.schoolapp.application.port.in;

import com.schoolapp.application.dto.ProfileResponse;

/**
 * Port for profile use cases.
 */
public interface ProfileUseCase {
    
    /**
     * Get profile information for the authenticated user.
     * @param userId the user id
     * @return profile response with user information
     */
    ProfileResponse getProfile(String userId);
} 