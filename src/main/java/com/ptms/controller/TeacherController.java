package com.ptms.controller;

import com.ptms.dto.AttendanceDto;
import com.ptms.dto.GradeDto;
import com.ptms.dto.StudentDto;
import com.ptms.dto.UpsertAttendanceRequest;
import com.ptms.dto.UpsertGradeRequest;
import com.ptms.security.TeacherGuard;
import com.ptms.service.AttendanceService;
import com.ptms.service.GradeService;
import com.ptms.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/teacher")
@CrossOrigin(origins = "*")
public class TeacherController {
    @Autowired
    private StudentService studentService;

    @Autowired
    private GradeService gradeService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private TeacherGuard teacherGuard;

    @PreAuthorize("hasRole('TEACHER')")
    @GetMapping("/students")
    public ResponseEntity<List<StudentDto>> getStudents(Authentication authentication) {
        com.ptms.security.CustomUserDetails userDetails = 
            (com.ptms.security.CustomUserDetails) authentication.getPrincipal();
        Long departmentId = userDetails.getDepartmentId();
        List<StudentDto> students = studentService.getStudentsByDepartment(departmentId);
        return ResponseEntity.ok(students);
    }

    @PreAuthorize("hasRole('TEACHER') and @teacherGuard.canManageStudent(authentication, #studentId)")
    @PostMapping("/students/{studentId}/grades")
    public ResponseEntity<GradeDto> upsertGrade(
            @PathVariable Long studentId,
            @Valid @RequestBody UpsertGradeRequest request) {
        GradeDto grade = gradeService.upsertGrade(studentId, request);
        return ResponseEntity.ok(grade);
    }

    @PreAuthorize("hasRole('TEACHER') and @teacherGuard.canManageStudent(authentication, #studentId)")
    @PutMapping("/students/{studentId}/attendance/{date}")
    public ResponseEntity<AttendanceDto> upsertAttendance(
            @PathVariable Long studentId,
            @PathVariable String date,
            @Valid @RequestBody UpsertAttendanceRequest request) {
        LocalDate localDate = LocalDate.parse(date);
        AttendanceDto attendance = attendanceService.upsertAttendance(studentId, localDate, request);
        return ResponseEntity.ok(attendance);
    }
}

