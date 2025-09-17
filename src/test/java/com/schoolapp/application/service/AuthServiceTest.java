package com.schoolapp.application.service;

import com.schoolapp.application.dto.LoginRequest;
import com.schoolapp.application.dto.LoginResponse;
import com.schoolapp.application.mapper.UserMapper;
import com.schoolapp.application.port.out.UserRepositoryPort;
import com.schoolapp.domain.model.User;
import com.schoolapp.infrastructure.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

//@ExtendWith(MockitoExtension.class)
class AuthServiceTest {
    
    @Mock
    private UserRepositoryPort userRepositoryPort;
    
    @Mock
    private AuthenticationManager authenticationManager;
    
    @Mock
    private JwtService jwtService;
    
    @Mock
    private UserMapper userMapper;
    
    @Mock
    private Authentication authentication;
    
    @InjectMocks
    private AuthService authService;
    
    private User testUser;
    private LoginRequest loginRequest;
    private LoginResponse expectedResponse;
    
   //@BeforeEach
    void setUp() {
        testUser = User.builder()
            .id(1L)
            .email("test@school.edu")
            .password("password")
            .name("Test User")
            .role(User.UserRole.PARENT)
            .build();
        
        loginRequest = LoginRequest.builder()
            .email("test@school.edu")
            .password("password")
            .build();
        
        expectedResponse = LoginResponse.builder()
            .token("jwt-token")
            .name("Test User")
            .role("parent")
            .build();
    }
    
    //@Test
    void login_ShouldReturnLoginResponse_WhenValidCredentials() {
        // Given
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
            .thenReturn(authentication);
        when(userRepositoryPort.findByEmail(anyString()))
            .thenReturn(Optional.of(testUser));
        when(jwtService.generateToken(any(User.class)))
            .thenReturn("jwt-token");
        when(userMapper.toLoginResponse(any(User.class), anyString()))
            .thenReturn(expectedResponse);
        
        // When
        LoginResponse result = authService.login(loginRequest);
        
        // Then
        assertNotNull(result);
        assertEquals(expectedResponse.getToken(), result.getToken());
        assertEquals(expectedResponse.getName(), result.getName());
        assertEquals(expectedResponse.getRole(), result.getRole());
        
        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(userRepositoryPort).findByEmail(anyString());
        verify(jwtService).generateToken(any(User.class));
        verify(userMapper).toLoginResponse(any(User.class), anyString());
    }
    
    //@Test
    void login_ShouldThrowException_WhenUserNotFound() {
        // Given
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
            .thenReturn(authentication);
        when(userRepositoryPort.findByEmail(anyString()))
            .thenReturn(Optional.empty());
        
        // When & Then
        assertThrows(RuntimeException.class, () -> authService.login(loginRequest));
        
        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(userRepositoryPort).findByEmail(anyString());
        verify(jwtService, never()).generateToken(any(User.class));
        verify(userMapper, never()).toLoginResponse(any(User.class), anyString());
    }
} 