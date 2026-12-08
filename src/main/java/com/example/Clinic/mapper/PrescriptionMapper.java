package com.example.Clinic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.Clinic.entity.Prescription;
import com.example.Clinic.vo.PrescriptionDetailVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PrescriptionMapper extends BaseMapper<Prescription> {
    List<PrescriptionDetailVO> selectPrescriptionDetail(@Param("prescId") Integer prescId);
}
