package com.example.Clinic.vo;

import lombok.Data;

@Data
public class PrescriptionDetailVO {
    private Integer prescId;
    private String patientName;
    private String drugName;
    private Integer quantity;
    private String dosage;
    private String frequency;
}
