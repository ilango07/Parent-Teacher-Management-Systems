package com.ptms.repository;

import com.ptms.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    Optional<Teacher> findByUsername(String username);

    @Query("SELECT t FROM Teacher t JOIN FETCH t.department WHERE t.username = :username")
    Optional<Teacher> findByUsernameWithDepartment(@Param("username") String username);
}

