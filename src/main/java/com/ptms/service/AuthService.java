package com.ptms.service;

import com.ptms.dto.LoginRequest;
import com.ptms.dto.LoginResponse;
import com.ptms.dto.UserProfileResponse;
import com.ptms.repository.ParentRepository;
import com.ptms.repository.TeacherRepository;
import com.ptms.security.CustomUserDetails;
import com.ptms.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthService {
    @Autowired
    private ParentRepository parentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public LoginResponse login(LoginRequest request) {
        // Try parent first
        var parentOpt = parentRepository.findByUsernameWithChildren(request.getUsername());
        if (parentOpt.isPresent()) {
            var parent = parentOpt.get();
            if (passwordEncoder.matches(request.getPassword(), parent.getPassword())) {
                List<Long> childIds = parent.getChildren().stream()
                        .map(child -> child.getId())
                        .collect(Collectors.toList());
                String token = jwtUtil.generateToken(parent.getUsername(), "PARENT", childIds, null);
                return new LoginResponse(token, "PARENT", childIds, null);
            }
        }

        // Try teacher
        var teacherOpt = teacherRepository.findByUsernameWithDepartment(request.getUsername());
        if (teacherOpt.isPresent()) {
            var teacher = teacherOpt.get();
            if (passwordEncoder.matches(request.getPassword(), teacher.getPassword())) {
                String token = jwtUtil.generateToken(teacher.getUsername(), "TEACHER", null, teacher.getDepartment().getId());
                return new LoginResponse(token, "TEACHER", null, teacher.getDepartment().getId());
            }
        }

        throw new RuntimeException("Invalid credentials");
    }

    public UserProfileResponse getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof CustomUserDetails)) {
            throw new RuntimeException("Not authenticated");
        }
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        return new UserProfileResponse(
                userDetails.getRole(),
                userDetails.getChildIds(),
                userDetails.getDepartmentId()
        );
    }
}

