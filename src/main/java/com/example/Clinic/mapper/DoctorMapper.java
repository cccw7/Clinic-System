package com.example.Clinic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.Clinic.entity.Doctor;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface DoctorMapper extends BaseMapper<Doctor> {
}
