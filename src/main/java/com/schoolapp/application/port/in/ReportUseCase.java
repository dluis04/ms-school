package com.schoolapp.application.port.in;

import com.schoolapp.application.dto.ReportDto;

import java.util.List;

/**
 * Port for academic report use cases.
 */
public interface ReportUseCase {
    
    /**
     * Get current academic report for a student.
     * @param studentId the student id
     * @param parentId the parent user id
     * @return current academic report
     */
    ReportDto getCurrentReport(String studentId, String parentId);
    
    /**
     * Get academic history (past reports) for a student.
     * @param studentId the student id
     * @param parentId the parent user id
     * @return list of academic reports
     */
    List<ReportDto> getAcademicHistory(String studentId, String parentId);
} 