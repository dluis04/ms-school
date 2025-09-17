package com.schoolapp.infrastructure.web.controller;

import com.schoolapp.application.dto.LoginRequest;
import com.schoolapp.application.dto.LoginResponse;
import com.schoolapp.application.port.in.AuthUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for authentication endpoints.
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Auth", description = "Authentication and session handling")
public class AuthController {
    
    private final AuthUseCase authUseCase;
    
    @PostMapping("/login")
    @Operation(summary = "Log in", description = "Authenticate user with email and password")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        log.info("Login request received for user: {}", request.getEmail());
        
        LoginResponse response = authUseCase.login(request);
        
        log.info("Login successful for user: {}", request.getEmail());
        return ResponseEntity.ok(response);
    }
} 