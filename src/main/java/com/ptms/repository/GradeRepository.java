package com.ptms.repository;

import com.ptms.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    @Query("SELECT g FROM Grade g WHERE g.student.id IN :studentIds")
    List<Grade> findByStudentIdIn(@Param("studentIds") Set<Long> studentIds);

    @Query("SELECT g FROM Grade g WHERE g.student.id = :studentId")
    List<Grade> findByStudentId(@Param("studentId") Long studentId);

    @Query("SELECT g FROM Grade g WHERE g.student.department.id = :departmentId")
    List<Grade> findByDepartmentId(@Param("departmentId") Long departmentId);
}

