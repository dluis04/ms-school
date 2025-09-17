package com.schoolapp.application.service;

import com.schoolapp.application.dto.StudentDto;
import com.schoolapp.application.mapper.StudentMapper;
import com.schoolapp.application.port.in.StudentUseCase;
import com.schoolapp.application.port.out.StudentRepositoryPort;
import com.schoolapp.application.port.out.UserRepositoryPort;
import com.schoolapp.domain.model.Student;
import com.schoolapp.domain.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for student operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService implements StudentUseCase {
    
    private final StudentRepositoryPort studentRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final StudentMapper studentMapper;
    
    @Override
    public List<StudentDto> getStudents(String parentId) {
        log.info("Getting students for parent: {}", parentId);
        
        User parent = userRepositoryPort.findById(Long.valueOf(parentId))
            .orElseThrow(() -> new RuntimeException("Parent not found"));
        
        List<Student> students = studentRepositoryPort.findByParent(parent);
        List<StudentDto> studentDtos = studentMapper.toDtoList(students);
        
        log.info("Retrieved {} students for parent: {}", students.size(), parentId);
        return studentDtos;
    }
} 