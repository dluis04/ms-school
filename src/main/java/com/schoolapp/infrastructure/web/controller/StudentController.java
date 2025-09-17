package com.schoolapp.infrastructure.web.controller;

import com.schoolapp.application.dto.StudentDto;
import com.schoolapp.application.port.in.StudentUseCase;
import com.schoolapp.infrastructure.web.util.SecurityUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller for student endpoints.
 */
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Students", description = "Student-related endpoints")
public class StudentController {
    
    private final StudentUseCase studentUseCase;
    private final SecurityUtils securityUtils;
    
    @GetMapping
    @Operation(
        summary = "Get children associated with the logged-in parent",
        description = "Retrieve all students (children) for the authenticated parent",
        security = @SecurityRequirement(name = "bearerAuth")
    )
    public ResponseEntity<List<StudentDto>> getStudents() {
        String parentId = securityUtils.getCurrentUserId();
        log.info("Students request received for parent: {}", parentId);
        
        List<StudentDto> students = studentUseCase.getStudents(parentId);
        
        log.info("Retrieved {} students for parent: {}", students.size(), parentId);
        return ResponseEntity.ok(students);
    }
} 