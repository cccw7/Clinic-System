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
    public Result<String> add(@RequestBody Patient patient){
        patientService.save(patient);
        return Result.success("添加成功！");
    }
    @PutMapping("/update")
    public Result<String> update(@RequestBody Patient patient){
        patientService.update(patient);
        return Result.success("修改成功！");
    }
    @DeleteMapping("/delete{id}")
    public Result<String> delete(@PathVariable Integer id){
        patientService.delete(id);
        return Result.success("删除成功！");
    }
}
