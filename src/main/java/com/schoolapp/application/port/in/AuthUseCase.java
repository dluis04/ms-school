package com.schoolapp.application.port.in;

import com.schoolapp.application.dto.LoginRequest;
import com.schoolapp.application.dto.LoginResponse;

/**
 * Port for authentication use cases.
 */
public interface AuthUseCase {
    
    /**
     * Authenticate user with email and password.
     * @param request login request containing email and password
     * @return login response with token and user information
     */
    LoginResponse login(LoginRequest request);
} 