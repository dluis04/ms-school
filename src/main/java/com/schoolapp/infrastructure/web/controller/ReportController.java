package com.schoolapp.infrastructure.web.controller;

import com.schoolapp.application.dto.ReportDto;
import com.schoolapp.application.port.in.ReportUseCase;
import com.schoolapp.infrastructure.web.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller for academic report endpoints.
 */
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "AcademicReport", description = "Current and historical academic reports")
public class ReportController {
    
    private final ReportUseCase reportUseCase;
    private final SecurityUtils securityUtils;
    
    @GetMapping("/{id}/report")
    @Operation(
        summary = "Get current academic report for a student",
        description = "Retrieve the current academic report for a specific student",
        security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<ReportDto> getCurrentReport(
            @Parameter(description = "Student ID", required = true)
            @PathVariable String id) {
        String parentId = securityUtils.getCurrentUserId();
        log.info("Current report request received for student: {} and parent: {}", id, parentId);
        
        ReportDto report = reportUseCase.getCurrentReport(id, parentId);
        
        log.info("Current report retrieved successfully for student: {}", id);
        return ResponseEntity.ok(report);
    }
    
    @GetMapping("/{id}/history")
    @Operation(
        summary = "Get academic history (past reports) for a student",
        description = "Retrieve all academic reports for a specific student",
        security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<List<ReportDto>> getAcademicHistory(
            @Parameter(description = "Student ID", required = true)
            @PathVariable String id) {
        String parentId = securityUtils.getCurrentUserId();
        log.info("Academic history request received for student: {} and parent: {}", id, parentId);
        
        List<ReportDto> reports = reportUseCase.getAcademicHistory(id, parentId);
        
        log.info("Academic history retrieved successfully for student: {} with {} reports", id, reports.size());
        return ResponseEntity.ok(reports);
    }
} 