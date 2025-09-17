package com.schoolapp.application.mapper;

import com.schoolapp.application.dto.SubjectDto;
import com.schoolapp.domain.model.Subject;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Mapper for Subject entity to DTOs.
 */
@Mapper(componentModel = "spring")
public interface SubjectMapper {
    
    @Mapping(target = "status", expression = "java(subject.getStatus().name().toLowerCase())")
    SubjectDto toDto(Subject subject);
    
    List<SubjectDto> toDtoList(List<Subject> subjects);
} 