package com.ptms.repository;

import com.ptms.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    @Query("SELECT a FROM Attendance a WHERE a.student.id IN :studentIds")
    List<Attendance> findByStudentIdIn(@Param("studentIds") Set<Long> studentIds);

    @Query("SELECT a FROM Attendance a WHERE a.student.id = :studentId")
    List<Attendance> findByStudentId(@Param("studentId") Long studentId);

    @Query("SELECT a FROM Attendance a WHERE a.student.department.id = :departmentId")
    List<Attendance> findByDepartmentId(@Param("departmentId") Long departmentId);

    Optional<Attendance> findByStudentIdAndDate(Long studentId, LocalDate date);
}

