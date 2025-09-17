package com.schoolapp.application.port.in;

import com.schoolapp.application.dto.StudentDto;

import java.util.List;

/**
 * Port for student use cases.
 */
public interface StudentUseCase {
    
    /**
     * Get all students (children) for the authenticated parent.
     * @param parentId the parent user id
     * @return list of students
     */
    List<StudentDto> getStudents(String parentId);
} 