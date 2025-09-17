package com.schoolapp.infrastructure.web.controller;

import com.schoolapp.application.dto.ProfileResponse;
import com.schoolapp.application.port.in.ProfileUseCase;
import com.schoolapp.infrastructure.web.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for profile endpoints.
 */
@RestController
@RequestMapping("/profile")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Profile", description = "Parent profile information")
public class ProfileController {
    
    private final ProfileUseCase profileUseCase;
    private final SecurityUtils securityUtils;
    
    @GetMapping
    @Operation(
        summary = "Get logged-in parent's profile",
        description = "Retrieve profile information for the authenticated user",
        security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<ProfileResponse> getProfile() {
        String userId = securityUtils.getCurrentUserId();
        log.info("Profile request received for user: {}", userId);
        
        ProfileResponse response = profileUseCase.getProfile(userId);
        
        log.info("Profile retrieved successfully for user: {}", userId);
        return ResponseEntity.ok(response);
    }
} 