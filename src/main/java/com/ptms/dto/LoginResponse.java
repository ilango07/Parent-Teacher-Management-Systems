package com.ptms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private String role;
    private List<Long> childIds;
    private Long departmentId;
}

