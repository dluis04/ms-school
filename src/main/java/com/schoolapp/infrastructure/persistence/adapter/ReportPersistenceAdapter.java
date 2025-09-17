package com.schoolapp.infrastructure.persistence.adapter;

import com.schoolapp.application.port.out.ReportRepositoryPort;
import com.schoolapp.domain.model.Report;
import com.schoolapp.domain.model.Student;
import com.schoolapp.infrastructure.persistence.repository.ReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adapter for report persistence operations.
 */
@Component
@RequiredArgsConstructor
public class ReportPersistenceAdapter implements ReportRepositoryPort {
    
    private final ReportRepository reportRepository;
    
    @Override
    public List<Report> findByStudentOrderByCreatedAtDesc(Student student) {
        return reportRepository.findByStudentOrderByCreatedAtDesc(student);
    }
    
    @Override
    public Optional<Report> findCurrentReportByStudent(Student student) {
        return reportRepository.findCurrentReportByStudent(student);
    }
} 