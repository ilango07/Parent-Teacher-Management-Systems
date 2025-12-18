package com.ptms.controller;

import com.ptms.dto.AttendanceDto;
import com.ptms.dto.GradeDto;
import com.ptms.dto.StudentDto;
import com.ptms.security.CustomUserDetails;
import com.ptms.security.ParentGuard;
import com.ptms.service.AttendanceService;
import com.ptms.service.GradeService;
import com.ptms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parent")
@CrossOrigin(origins = "*")
public class ParentController {
    @Autowired
    private StudentService studentService;

    @Autowired
    private GradeService gradeService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private ParentGuard parentGuard;

    @PreAuthorize("hasRole('PARENT') and @parentGuard.canViewStudent(authentication, #studentId)")
    @GetMapping("/students/{studentId}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable Long studentId) {
        StudentDto student = studentService.getStudentById(studentId);
        return ResponseEntity.ok(student);
    }

    @PreAuthorize("hasRole('PARENT') and @parentGuard.canViewStudent(authentication, #studentId)")
    @GetMapping("/students/{studentId}/grades")
    public ResponseEntity<List<GradeDto>> getGrades(@PathVariable Long studentId) {
        List<GradeDto> grades = gradeService.getGradesByStudentId(studentId);
        return ResponseEntity.ok(grades);
    }

    @PreAuthorize("hasRole('PARENT') and @parentGuard.canViewStudent(authentication, #studentId)")
    @GetMapping("/students/{studentId}/attendance")
    public ResponseEntity<List<AttendanceDto>> getAttendance(@PathVariable Long studentId) {
        List<AttendanceDto> attendance = attendanceService.getAttendanceByStudentId(studentId);
        return ResponseEntity.ok(attendance);
    }
}

