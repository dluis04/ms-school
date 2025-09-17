package com.schoolapp.application.mapper;

import com.schoolapp.application.dto.LoginResponse;
import com.schoolapp.application.dto.ProfileResponse;
import com.schoolapp.domain.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper for User entity to DTOs.
 */
@Mapper(componentModel = "spring")
public interface UserMapper {
    
    @Mapping(target = "name", source = "user.name")
    @Mapping(target = "role", expression = "java(user.getRole().name().toLowerCase())")
    @Mapping(target = "token", source = "token")
    LoginResponse toLoginResponse(User user, String token);
    
    @Mapping(target = "id", source = "id", numberFormat = "#")
    ProfileResponse toProfileResponse(User user);
} 