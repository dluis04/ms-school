package com.schoolapp.application.service;

import com.schoolapp.application.dto.StudentDto;
import com.schoolapp.application.mapper.StudentMapper;
import com.schoolapp.application.port.out.StudentRepositoryPort;
import com.schoolapp.application.port.out.UserRepositoryPort;
import com.schoolapp.domain.model.Student;
import com.schoolapp.domain.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    
    @Mock
    private StudentRepositoryPort studentRepositoryPort;
    
    @Mock
    private UserRepositoryPort userRepositoryPort;
    
    @Mock
    private StudentMapper studentMapper;
    
    @InjectMocks
    private StudentService studentService;
    
    private User testParent;
    private List<Student> testStudents;
    private List<StudentDto> expectedStudentDtos;
    
    @BeforeEach
    void setUp() {
        testParent = User.builder()
            .id(1L)
            .email("parent@school.edu")
            .name("Test Parent")
            .role(User.UserRole.PARENT)
            .build();
        
        testStudents = Arrays.asList(
            Student.builder()
                .id(1L)
                .name("Student 1")
                .grade("9th")
                .studentGroup("A")
                .parent(testParent)
                .build(),
            Student.builder()
                .id(2L)
                .name("Student 2")
                .grade("7th")
                .studentGroup("B")
                .parent(testParent)
                .build()
        );
        
        expectedStudentDtos = Arrays.asList(
            StudentDto.builder()
                .id("1")
                .name("Student 1")
                .grade("9th")
                .studentGroup("A")
                .build(),
            StudentDto.builder()
                .id("2")
                .name("Student 2")
                .grade("7th")
                .studentGroup("B")
                .build()
        );
    }
    
    @Test
    void getStudents_ShouldReturnStudentList_WhenValidParentId() {
        // Given
        String parentId = "1";
        when(userRepositoryPort.findById(anyLong()))
            .thenReturn(Optional.of(testParent));
        when(studentRepositoryPort.findByParent(any(User.class)))
            .thenReturn(testStudents);
        when(studentMapper.toDtoList(anyList()))
            .thenReturn(expectedStudentDtos);
        
        // When
        List<StudentDto> result = studentService.getStudents(parentId);
        
        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(expectedStudentDtos.get(0).getName(), result.get(0).getName());
        assertEquals(expectedStudentDtos.get(1).getName(), result.get(1).getName());
        
        verify(userRepositoryPort).findById(1L);
        verify(studentRepositoryPort).findByParent(testParent);
        verify(studentMapper).toDtoList(testStudents);
    }
    
    @Test
    void getStudents_ShouldThrowException_WhenParentNotFound() {
        // Given
        String parentId = "999";
        when(userRepositoryPort.findById(anyLong()))
            .thenReturn(Optional.empty());
        
        // When & Then
        assertThrows(RuntimeException.class, () -> studentService.getStudents(parentId));
        
        verify(userRepositoryPort).findById(999L);
        verify(studentRepositoryPort, never()).findByParent(any(User.class));
        verify(studentMapper, never()).toDtoList(anyList());
    }
} 