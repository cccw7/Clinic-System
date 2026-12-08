package com.example.Clinic.controller;

import com.example.Clinic.common.Result;
import com.example.Clinic.mapper.PrescriptionMapper;
import com.example.Clinic.mapper.RegistrationMapper;
import com.example.Clinic.vo.DeptRegCountVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/stats")
public class StatsController {
    @Autowired
    private RegistrationMapper registrationMapper;
    @Autowired
    private PrescriptionMapper prescriptionMapper;
    @GetMapping("/dept")
    public Result<List<DeptRegCountVO>> deptStats(){
        return Result.success(registrationMapper.countByDept());
    }
}
