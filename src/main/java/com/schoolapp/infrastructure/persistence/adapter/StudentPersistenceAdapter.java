package com.schoolapp.infrastructure.persistence.adapter;

import com.schoolapp.application.port.out.StudentRepositoryPort;
import com.schoolapp.domain.model.Student;
import com.schoolapp.domain.model.User;
import com.schoolapp.infrastructure.persistence.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adapter for student persistence operations.
 */
@Component
@RequiredArgsConstructor
public class StudentPersistenceAdapter implements StudentRepositoryPort {
    
    private final StudentRepository studentRepository;
    
    @Override
    public List<Student> findByParent(User parent) {
        return studentRepository.findByParent(parent);
    }
    
    @Override
    public Optional<Student> findByIdAndParent(Long id, User parent) {
        return studentRepository.findByIdAndParent(id, parent);
    }
} 