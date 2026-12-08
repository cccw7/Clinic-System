package com.example.Clinic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("reg_category")
public class RegCategory {
    @TableId(type= IdType.AUTO)
    private Integer id;
    private Integer doctorId;
    private String name;
    private BigDecimal fee;
}
