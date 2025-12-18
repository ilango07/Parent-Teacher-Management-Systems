package com.ptms.service;

import com.ptms.entity.Grade;
import com.ptms.entity.Student;
import com.ptms.dto.GradeDto;
import com.ptms.dto.UpsertGradeRequest;
import com.ptms.repository.GradeRepository;
import com.ptms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class GradeService {
    @Autowired
    private GradeRepository gradeRepository;

    @Autowired
    private StudentRepository studentRepository;

    public List<GradeDto> getGradesByStudentIds(Set<Long> studentIds) {
        return gradeRepository.findByStudentIdIn(studentIds).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<GradeDto> getGradesByStudentId(Long studentId) {
        return gradeRepository.findByStudentId(studentId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public GradeDto upsertGrade(Long studentId, UpsertGradeRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Grade grade = gradeRepository.findByStudentId(studentId).stream()
                .filter(g -> g.getCourseId().equals(request.getCourseId()))
                .findFirst()
                .orElse(new Grade());

        grade.setStudent(student);
        grade.setCourseId(request.getCourseId());
        grade.setCourseName(request.getCourseName());
        grade.setGrade(request.getGrade());

        Grade saved = gradeRepository.save(grade);
        return toDto(saved);
    }

    private GradeDto toDto(Grade grade) {
        return new GradeDto(
                grade.getId(),
                grade.getStudent().getId(),
                grade.getCourseName(),
                grade.getCourseId(),
                grade.getGrade()
        );
    }
}

