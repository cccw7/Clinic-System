package com.example.Clinic.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PrescriptionItemDTO {
    @NotNull(message = "请选择药品")
    private Integer drugId;
    @NotNull(message = "数量不能为空")
    @Min(value=1,message="药品数量必须大于0")
    private Integer quantity;
    @NotBlank(message = "用法不能为空")
    private String dosage;
    @NotBlank(message = "频次不能为空")
    private String frequency;
}
