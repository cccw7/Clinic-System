package com.example.Clinic.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RegistrationDetailVO {
    private Integer regId;
    private String patientName;
    private String doctorName;
    private String deptName;
    private String workDate;
    private String timeRange;
    private String categoryName;
    private String status;
    private BigDecimal fee;
}
