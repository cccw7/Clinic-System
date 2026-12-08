package com.example.Clinic.service;

import com.example.Clinic.entity.Dept;
import com.example.Clinic.mapper.DeptMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptService {
    @Autowired
    private DeptMapper deptMapper;
    public List<Dept> list(){
        return deptMapper.selectList(null);
    }
}
