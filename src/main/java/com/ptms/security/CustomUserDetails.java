package com.ptms.security;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CustomUserDetails {
    private String username;
    private String role;
    private List<Long> childIds;
    private Long departmentId;
}

