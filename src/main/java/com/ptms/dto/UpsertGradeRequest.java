package com.ptms.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpsertGradeRequest {
    @NotBlank
    private String courseId;

    @NotBlank
    private String courseName;

    @NotBlank
    private String grade;
}

