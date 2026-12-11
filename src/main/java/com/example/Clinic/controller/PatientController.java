package com.example.Clinic.controller;

import com.example.Clinic.common.Result;
import com.example.Clinic.entity.Patient;
import com.example.Clinic.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {
    @Autowired
    private PatientService patientService;
    @GetMapping("/list")
    public Result<List<Patient>> list(@RequestParam(required = false) String keyword){
        return Result.success(patientService.list(keyword));
    }
    @PostMapping("/add")
    public Result<Void> add(@RequestBody Patient patient){
        patientService.save(patient);
        return Result.success();
    }
    @PutMapping("/update")
    public Result<Void> update(@RequestBody Patient patient){
        if(patient.getPatientId()==null){
            return Result.error("患者ID不能为空");
        }
        patientService.update(patient);
        return Result.success();
    }
    @DeleteMapping("/delete{id}")
    public Result<Void> delete(@PathVariable Integer id){
        patientService.delete(id);
        return Result.success();
    }
}
