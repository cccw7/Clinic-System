package com.example.Clinic.dto;

import io.swagger.v3.oas.models.security.SecurityScheme;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RegistrationDTO {
    @NotNull(message = "请选择患者")
    private Integer patientId;
    @NotNull(message = "请选择医生")
    private Integer doctorId;
    @NotNull(message = "请选择时间")
    private Integer scheduleId;
    @NotNull(message = "请选择挂号类别")
    private Integer categoryId;
}
