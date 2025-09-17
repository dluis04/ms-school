package com.schoolapp.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for subject information.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubjectDto {
    
    private String name;
    private Double grade;
    private String comment;
    private String status;
} 