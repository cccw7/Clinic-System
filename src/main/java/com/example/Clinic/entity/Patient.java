package com.example.Clinic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;

@Data
@TableName("patient")
public class Patient {
    @TableId(type = IdType.AUTO)
    private Integer patientId;
    private String patientName;
    private String gender;
    private String phone;
    private LocalDate birthDate;
    private Integer missCount;
}
