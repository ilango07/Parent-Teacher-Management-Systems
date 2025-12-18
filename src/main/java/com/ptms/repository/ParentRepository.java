package com.ptms.repository;

import com.ptms.entity.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParentRepository extends JpaRepository<Parent, Long> {
    Optional<Parent> findByUsername(String username);

    @Query("SELECT p FROM Parent p JOIN FETCH p.children WHERE p.username = :username")
    Optional<Parent> findByUsernameWithChildren(@Param("username") String username);
}

