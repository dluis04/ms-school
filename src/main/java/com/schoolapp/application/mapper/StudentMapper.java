package com.schoolapp.application.mapper;

import com.schoolapp.application.dto.StudentDto;
import com.schoolapp.domain.model.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * MapStruct mapper for Student entity and DTO conversions
 */
@Mapper(componentModel = "spring")
public interface StudentMapper {
    
    /**
     * Maps Student entity to StudentDto
     */
    @Mapping(target = "studentGroup", source = "studentGroup")
    StudentDto toDto(Student student);
    
    /**
     * Maps StudentDto to Student entity
     */
    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "studentGroup", source = "studentGroup")
    Student toEntity(StudentDto studentDto);
    
    /**
     * Maps list of Student entities to list of StudentDto
     */
    List<StudentDto> toDtoList(List<Student> students);
} 