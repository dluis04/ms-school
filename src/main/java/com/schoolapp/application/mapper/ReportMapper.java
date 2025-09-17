package com.schoolapp.application.mapper;

import com.schoolapp.application.dto.ReportDto;
import com.schoolapp.domain.model.Report;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * Mapper for Report entity to DTOs.
 */
@Mapper(componentModel = "spring", uses = {SubjectMapper.class})
public interface ReportMapper {
    
    /**
     * Maps Report entity to ReportDto
     */
    @org.mapstruct.Mapping(target = "studentId", source = "student.id")
    @org.mapstruct.Mapping(target = "studentName", source = "student.name")
    @org.mapstruct.Mapping(target = "grade", source = "student.grade")
    @org.mapstruct.Mapping(target = "group", source = "student.studentGroup")
    @org.mapstruct.Mapping(target = "period", source = "term")
    @org.mapstruct.Mapping(target = "average", ignore = true)
    @org.mapstruct.Mapping(target = "status", ignore = true)
    ReportDto toDto(Report report);
    
    List<ReportDto> toDtoList(List<Report> reports);
} 