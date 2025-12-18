package com.ptms.service;

import com.ptms.entity.Attendance;
import com.ptms.entity.Student;
import com.ptms.dto.AttendanceDto;
import com.ptms.dto.UpsertAttendanceRequest;
import com.ptms.repository.AttendanceRepository;
import com.ptms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AttendanceService {
    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    public List<AttendanceDto> getAttendanceByStudentIds(Set<Long> studentIds) {
        return attendanceRepository.findByStudentIdIn(studentIds).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<AttendanceDto> getAttendanceByStudentId(Long studentId) {
        return attendanceRepository.findByStudentId(studentId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public AttendanceDto upsertAttendance(Long studentId, LocalDate date, UpsertAttendanceRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Attendance attendance = attendanceRepository.findByStudentIdAndDate(studentId, date)
                .orElse(new Attendance());

        attendance.setStudent(student);
        attendance.setDate(date);
        attendance.setStatus(Attendance.AttendanceStatus.valueOf(request.getStatus()));

        Attendance saved = attendanceRepository.save(attendance);
        return toDto(saved);
    }

    private AttendanceDto toDto(Attendance attendance) {
        return new AttendanceDto(
                attendance.getId(),
                attendance.getStudent().getId(),
                attendance.getDate(),
                attendance.getStatus().name()
        );
    }
}

