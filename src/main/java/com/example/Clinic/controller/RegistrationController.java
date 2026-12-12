package com.example.Clinic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Clinic.common.JwtUtil;
import com.example.Clinic.common.Result;
import com.example.Clinic.dto.RegistrationDTO;
import com.example.Clinic.entity.SysUser;
import com.example.Clinic.mapper.SysUserMapper;
import com.example.Clinic.service.RegistrationService;
import com.example.Clinic.vo.RegistrationDetailVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registration")
public class RegistrationController {
    @Autowired
    private RegistrationService registrationService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private SysUserMapper sysUserMapper;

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
    public Result<List<RegistrationDetailVO>> list(HttpServletRequest request){
        String token=request.getHeader("Authorization");
        String username=jwtUtil.getUsernameFromToken(token);
        QueryWrapper<SysUser> wrapper=new QueryWrapper<>();
        wrapper.eq("username",username);
        SysUser user=sysUserMapper.selectOne(wrapper);
        Integer patientId=null;
        if("PATIENT".equals(user.getRole())){
            patientId=user.getRefId();
        }
        return Result.success(registrationService.listDetails(patientId));
    }
    @GetMapping("/patient/{patientId}")
    public Result<List<RegistrationDetailVO>> getPatientRegs(@PathVariable Integer patientId){
        return Result.success(registrationService.listDetails(patientId));
    }
}
