package com.schoolapp.infrastructure.persistence.repository;

import com.schoolapp.domain.model.Report;
import com.schoolapp.domain.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Report entity.
 */
@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    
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
    @Query("SELECT r FROM Report r WHERE r.student = :student ORDER BY r.createdAt DESC LIMIT 1")
    Optional<Report> findCurrentReportByStudent(@Param("student") Student student);
    
    /**
     * Find report by id and student.
     * @param id the report id
     * @param student the student
     * @return Optional containing the report if found
     */
    Optional<Report> findByIdAndStudent(Long id, Student student);
} 