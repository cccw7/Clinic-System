package com.example.Clinic.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Clinic.entity.RegCategory;
import com.example.Clinic.mapper.RegCategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegCategoryService {
    @Autowired
    private RegCategoryMapper regCategoryMapper;
    public void add(RegCategory category){
        regCategoryMapper.insert(category);
    }
    public List<RegCategory> listByDoctor(Integer doctorId){
        QueryWrapper<RegCategory> wrapper=new QueryWrapper<>();
        wrapper.eq("doctorId",doctorId);
        return regCategoryMapper.selectList(wrapper);
    }
    public void delete(Integer id){
        regCategoryMapper.deleteById(id);
    }
    public void update(RegCategory reg){
        regCategoryMapper.updateById(reg);
    }
}
