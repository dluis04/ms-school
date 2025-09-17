package com.schoolapp.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for Report data transfer
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportDto {
    private Long id;
    private String studentId;
    private String studentName;
    private String grade;
    private String group;
    private String period;
    private Double average;
    private String status;
    private List<SubjectDto> subjects;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
} 