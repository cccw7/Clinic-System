package com.example.Clinic.controller;

import com.example.Clinic.common.Result;
import com.example.Clinic.entity.RegCategory;
import com.example.Clinic.service.RegCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class RegCategoryController {
    @Autowired
    private RegCategoryService regCategoryService;
    @PostMapping("/add")
    public Result<Void> add(@RequestBody RegCategory reg){
        regCategoryService.add(reg);
        return Result.success();
    }
    @GetMapping("/list")
    public Result<List<RegCategory>> list(@RequestParam Integer doctorId){
        return Result.success(regCategoryService.listByDoctor(doctorId));
    }
    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id){
        regCategoryService.delete(id);
        return Result.success();
    }
    @PutMapping("/update")
    public Result<Void> update(RegCategory reg){
        regCategoryService.update(reg);
        return Result.success();
    }
}
