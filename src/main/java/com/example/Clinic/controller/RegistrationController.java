package com.example.Clinic.controller;

import com.example.Clinic.common.Result;
import com.example.Clinic.dto.RegistrationDTO;
import com.example.Clinic.service.RegistrationService;
import com.example.Clinic.vo.RegistrationDetailVO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registration")
public class RegistrationController {
    @Autowired
    private RegistrationService registrationService;
    @PostMapping("/add")
    public Result<Void> add(@RequestBody @Valid RegistrationDTO dto){
        registrationService.createRegistration(dto);
        return Result.success();
    }
    @PutMapping("/status")
    public Result<Void> updateStatus(@RequestParam Integer regId,@RequestParam String status){
        registrationService.updateStatus(regId, status);
        return Result.success();
    }
    @GetMapping("/list")
    public Result<List<RegistrationDetailVO>> list(){
        return Result.success(registrationService.listDetails());
    }
}
