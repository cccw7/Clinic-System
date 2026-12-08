package com.example.Clinic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("drug")
public class Drug {
    @TableId(type= IdType.AUTO)
    private Integer drugId;
    private String drugName;
    private String spec;
    private String unit;
    private BigDecimal price;
    private Integer stock;
}
