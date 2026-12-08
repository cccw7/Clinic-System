package com.example.Clinic.controller;

import com.example.Clinic.common.Result;
import com.example.Clinic.entity.Drug;
import com.example.Clinic.service.DrugService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/drug")
public class DrugController {
    @Autowired
    private DrugService drugService;
    @GetMapping("/list")
    public Result<List<Drug>> list(){
        return Result.success(drugService.list());
    }
}
