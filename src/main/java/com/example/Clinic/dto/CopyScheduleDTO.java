package com.example.Clinic.dto;

import lombok.Data;

@Data
public class CopyScheduleDTO {
    private Integer doctorId;
    private String sourceDate;
    private String targetDate;
}
