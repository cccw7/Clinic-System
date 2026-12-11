package com.example.Clinic.controller;

import com.example.Clinic.common.Result;
import com.example.Clinic.entity.Doctor;
import com.example.Clinic.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @GetMapping("/list")
    public Result<List<Doctor>> list(){
        return Result.success(doctorService.list());
    }
    @PutMapping("/update")
    public Result<Void> updateDoctor(@RequestBody Doctor doctor){
        if(doctor.getDoctorId()==null){
            return Result.error("医生ID不能为空");
        }
        doctorService.update(doctor);
        return Result.success();
    }
}
