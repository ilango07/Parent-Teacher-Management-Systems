package com.ptms.security;

import com.ptms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("teacherGuard")
public class TeacherGuard {
    @Autowired
    private StudentRepository studentRepository;

    public boolean canManageStudent(Authentication authentication, Long studentId) {
        if (!(authentication.getPrincipal() instanceof CustomUserDetails)) {
            return false;
        }
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        Long departmentId = userDetails.getDepartmentId();
        if (departmentId == null) {
            return false;
        }
        return studentRepository.findById(studentId)
                .map(student -> student.getDepartment().getId().equals(departmentId))
                .orElse(false);
    }
}

