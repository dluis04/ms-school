package com.schoolapp.application.port.out;

import com.schoolapp.domain.model.Student;
import com.schoolapp.domain.model.User;

import java.util.List;
import java.util.Optional;

/**
 * Port for student repository operations.
 */
public interface StudentRepositoryPort {
    
    /**
     * Find all students by parent.
     * @param parent the parent user
     * @return list of students
     */
    List<Student> findByParent(User parent);
    
    /**
     * Find student by id and parent.
     * @param id the student id
     * @param parent the parent user
     * @return Optional containing the student if found
     */
    Optional<Student> findByIdAndParent(Long id, User parent);
} 