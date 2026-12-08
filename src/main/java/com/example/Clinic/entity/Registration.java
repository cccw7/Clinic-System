package com.example.Clinic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("registration")
public class Registration {
    @TableId(type = IdType.AUTO)
    private Integer regId;
    private Integer patientId;
    private Integer doctorId;
    private Integer scheduleId;
    private Integer categoryId;
    private LocalDateTime regTime;
    private String status;
    public BigDecimal fee;
}
