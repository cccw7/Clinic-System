package com.example.Clinic.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Clinic.common.Result;
import com.example.Clinic.entity.Patient;
import com.example.Clinic.mapper.PatientMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientMapper patientMapper;
    public List<Patient> list(String keyword){
        QueryWrapper<Patient> wrapper=new QueryWrapper<>();
        if(StringUtils.hasText(keyword)){
            wrapper.and(w->w.like("patient_name",keyword)
                    .or()
                    .like("phone",keyword));
        }
        return patientMapper.selectList(wrapper);
    }
    public void save(Patient patient){
        patientMapper.insert(patient);
    }
    public void update(Patient patient){
        patientMapper.updateById(patient);
    }
    public void delete(Integer id){
        patientMapper.deleteById(id);
    }
}
