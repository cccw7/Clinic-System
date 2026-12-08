package com.example.Clinic.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class CreatePrescriptionDTO {
    @NotNull(message = "请选择挂号记录")
    private Integer regId;
    @NotBlank(message = "诊断不能为空")
    private String diagnosis;
    @NotEmpty(message = "至少添加一种药品")
    @Valid
    private List<PrescriptionItemDTO> items;
}
