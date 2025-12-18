package com.ptms.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpsertAttendanceRequest {
    @NotBlank
    private String status;
}

