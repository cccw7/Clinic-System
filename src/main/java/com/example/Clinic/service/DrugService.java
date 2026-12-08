package com.example.Clinic.service;

import com.example.Clinic.entity.Drug;
import com.example.Clinic.mapper.DrugMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DrugService {
    @Autowired
    private DrugMapper drugMapper;
    public List<Drug> list(){
        return drugMapper.selectList(null);
    }
}
