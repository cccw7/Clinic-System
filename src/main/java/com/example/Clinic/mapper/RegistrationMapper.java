package com.example.Clinic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.Clinic.entity.Registration;
import com.example.Clinic.vo.DeptRegCountVO;
import com.example.Clinic.vo.RegistrationDetailVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RegistrationMapper extends BaseMapper<Registration> {
    List<RegistrationDetailVO> selectRegistrationDetail();
    List<DeptRegCountVO> countByDept();
}
