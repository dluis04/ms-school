package com.schoolapp.application.service;

import com.schoolapp.application.dto.ReportDto;
import com.schoolapp.application.mapper.ReportMapper;
import com.schoolapp.application.port.in.ReportUseCase;
import com.schoolapp.application.port.out.ReportRepositoryPort;
import com.schoolapp.application.port.out.StudentRepositoryPort;
import com.schoolapp.application.port.out.UserRepositoryPort;
import com.schoolapp.domain.model.Report;
import com.schoolapp.domain.model.Student;
import com.schoolapp.domain.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for academic report operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ReportService implements ReportUseCase {
    
    private final ReportRepositoryPort reportRepositoryPort;
    private final StudentRepositoryPort studentRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final ReportMapper reportMapper;
    
    @Override
    public ReportDto getCurrentReport(String studentId, String parentId) {
        log.info("Getting current report for student: {} and parent: {}", studentId, parentId);
        
        User parent = userRepositoryPort.findById(Long.valueOf(parentId))
            .orElseThrow(() -> new RuntimeException("Parent not found"));
        
        Student student = studentRepositoryPort.findByIdAndParent(Long.valueOf(studentId), parent)
            .orElseThrow(() -> new RuntimeException("Student not found or not associated with parent"));
        
        Report currentReport = reportRepositoryPort.findCurrentReportByStudent(student)
            .orElseThrow(() -> new RuntimeException("No current report found for student"));
        
        ReportDto reportDto = reportMapper.toDto(currentReport);
        
        log.info("Current report retrieved successfully for student: {}", studentId);
        return reportDto;
    }
    
    @Override
    public List<ReportDto> getAcademicHistory(String studentId, String parentId) {
        log.info("Getting academic history for student: {} and parent: {}", studentId, parentId);
        
        User parent = userRepositoryPort.findById(Long.valueOf(parentId))
            .orElseThrow(() -> new RuntimeException("Parent not found"));
        
        Student student = studentRepositoryPort.findByIdAndParent(Long.valueOf(studentId), parent)
            .orElseThrow(() -> new RuntimeException("Student not found or not associated with parent"));
        
        List<Report> reports = reportRepositoryPort.findByStudentOrderByCreatedAtDesc(student);
        List<ReportDto> reportDtos = reportMapper.toDtoList(reports);
        
        log.info("Academic history retrieved successfully for student: {} with {} reports", studentId, reports.size());
        return reportDtos;
    }
} 