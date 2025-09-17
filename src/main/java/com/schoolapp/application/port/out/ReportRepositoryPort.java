package com.schoolapp.application.port.out;

import com.schoolapp.domain.model.Report;
import com.schoolapp.domain.model.Student;

import java.util.List;
import java.util.Optional;

/**
 * Port for report repository operations.
 */
public interface ReportRepositoryPort {
    
    /**
     * Find all reports by student.
     * @param student the student
     * @return list of reports
     */
    List<Report> findByStudentOrderByCreatedAtDesc(Student student);
    
    /**
     * Find current report (most recent) by student.
     * @param student the student
     * @return Optional containing the current report if found
     */
    Optional<Report> findCurrentReportByStudent(Student student);
} 