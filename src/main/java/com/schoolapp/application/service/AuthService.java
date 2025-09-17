package com.schoolapp.application.service;

import com.schoolapp.application.dto.LoginRequest;
import com.schoolapp.application.dto.LoginResponse;
import com.schoolapp.application.mapper.UserMapper;
import com.schoolapp.application.port.in.AuthUseCase;
import com.schoolapp.application.port.out.UserRepositoryPort;
import com.schoolapp.domain.model.User;
import com.schoolapp.infrastructure.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

/**
 * Service for authentication operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService implements AuthUseCase {
    
    private final UserRepositoryPort userRepositoryPort;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserMapper userMapper;
    
    @Override
    public LoginResponse login(LoginRequest request) {
        log.info("Attempting login for user: {}", request.getEmail());
        
        try {
            // Authenticate user
            /*Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );*/
            
            // Get user from database
            User user = userRepositoryPort.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Generate JWT token
            String token = jwtService.generateToken(user);
            
            // Create response
            LoginResponse response = userMapper.toLoginResponse(user, token);
            
            log.info("Login successful for user: {}", request.getEmail());
            return response;
            
        } catch (AuthenticationException e) {
            log.error("Authentication failed for user: {}", request.getEmail(), e);
            throw new RuntimeException("Invalid credentials");
        }
    }
} 