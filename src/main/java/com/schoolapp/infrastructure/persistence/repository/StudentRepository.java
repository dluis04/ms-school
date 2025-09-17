package com.schoolapp.infrastructure.persistence.repository;

import com.schoolapp.domain.model.Student;
import com.schoolapp.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Student entity.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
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
    java.util.Optional<Student> findByIdAndParent(Long id, User parent);
} 