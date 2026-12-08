package com.example.Clinic.controller;

import com.example.Clinic.common.Result;
import com.example.Clinic.entity.Dept;
import com.example.Clinic.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dept")
public class DeptController {
    @Autowired
    private DeptService deptService;
    @GetMapping("/list")
    public Result<List<Dept>> list(){
        return Result.success(deptService.list());
    }
}
