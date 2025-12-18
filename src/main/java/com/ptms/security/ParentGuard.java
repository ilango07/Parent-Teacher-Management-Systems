package com.ptms.security;

import com.ptms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component("parentGuard")
public class ParentGuard {
    @Autowired
    private StudentRepository studentRepository;

    public boolean canViewStudent(Authentication authentication, Long studentId) {
        if (!(authentication.getPrincipal() instanceof CustomUserDetails)) {
            return false;
        }
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        List<Long> childIds = userDetails.getChildIds();
        if (childIds == null || childIds.isEmpty()) {
            return false;
        }
        return childIds.contains(studentId);
    }
}

