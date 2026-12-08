package com.example.Clinic.controller;

import com.example.Clinic.common.Result;
import com.example.Clinic.dto.CreatePrescriptionDTO;
import com.example.Clinic.service.PrescriptionService;
import com.example.Clinic.vo.PrescriptionDetailVO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prescription")
public class PrescriptionController {
    @Autowired
    private PrescriptionService prescriptionService;
    @PostMapping("/add")
    public Result<Void> add(@RequestBody@Valid CreatePrescriptionDTO dto){
        prescriptionService.createPrescription(dto);
        return Result.success();
    }
    @GetMapping("/list")
    public Result<List<PrescriptionDetailVO>> list(@RequestParam(required = false) Integer prescId){
        return Result.success(prescriptionService.list(prescId));
    }
}
