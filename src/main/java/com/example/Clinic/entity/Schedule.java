package com.example.Clinic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.Data;

@Data
@TableName("schedule")
public class Schedule{
    @TableId(type= IdType.AUTO)
    private Integer id;
    private Integer doctorId;
    private String workDate;
    private String startTime;
    private String endTime;
    private Integer totalNum;
    private Integer remainNum;
}
