package com.example.Clinic.service;

import com.example.Clinic.entity.Doctor;
import com.example.Clinic.mapper.DoctorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    @Autowired
    private DoctorMapper doctorMapper;
    public List<Doctor> list(){
        return doctorMapper.selectList(null);
    }
    public void update(Doctor doctor){
        doctorMapper.updateById(doctor);
    }
}
