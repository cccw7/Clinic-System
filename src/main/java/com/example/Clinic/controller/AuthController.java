package com.example.Clinic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Clinic.common.JwtUtil;
import com.example.Clinic.common.Result;
import com.example.Clinic.dto.RegisterDTO;
import com.example.Clinic.entity.Doctor;
import com.example.Clinic.entity.Patient;
import com.example.Clinic.entity.SysUser;
import com.example.Clinic.mapper.DoctorMapper;
import com.example.Clinic.mapper.PatientMapper;
import com.example.Clinic.mapper.SysUserMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private JwtUtil jwtUtil;
    @PostMapping("/login")
    public Result<Map<String,String>> login(@RequestBody SysUser loginUser){
        QueryWrapper<SysUser> wrapper=new QueryWrapper<>();
        wrapper.eq("username",loginUser.getUsername());
        SysUser user=sysUserMapper.selectOne(wrapper);
        if(user==null||!user.getPassword().equals(loginUser.getPassword())){
            return Result.error("用户名或密码错误!");
        }
        String token=jwtUtil.generateToken(user.getUsername(), user.getRole());
        Map<String,String> data=new HashMap<>();
        data.put("token",token);
        data.put("role",user.getRole());
        data.put("username", user.getUsername());
        return Result.success(data);
    }
    @Autowired
    private PatientMapper patientMapper;
    @Autowired
    private DoctorMapper doctorMapper;
    @PostMapping("/register")
    @Transactional(rollbackFor = Exception.class)
    public Result<String> register(@Valid @RequestBody RegisterDTO dto, HttpServletRequest request){
        QueryWrapper<SysUser> wrapper=new QueryWrapper<>();
        wrapper.eq("username",dto.getUsername());
        if(sysUserMapper.selectCount(wrapper)>0){
            return Result.error("用户名已存在");
        }
        SysUser newUser=new SysUser();
        newUser.setUsername(dto.getUsername());
        newUser.setPassword(dto.getPassword());
        newUser.setRole(dto.getRole());
        if("DOCTOR".equals(dto.getRole())){
            String token=request.getHeader("Authorization");
            if(token==null||token.isEmpty()||!"DOCTOR".equals(jwtUtil.getRoleFromToken(token))){
                return Result.error("403 权限不足：只有医生才能注册新医生！");
            }
            if(dto.getDeptId()==null){
                return Result.error("医生注册必须分配科室！");
            }
            Doctor newDoctor=new Doctor();
            newDoctor.setDoctorName(dto.getUsername());
            newDoctor.setDeptId(dto.getDeptId());
            newDoctor.setGender("未知");
            newDoctor.setTitle("普通医师");
            newDoctor.setAge(0);
            doctorMapper.insert((newDoctor));
            newUser.setRefId(newDoctor.getDoctorId());
        }else if("PATIENT".equals(dto.getRole())){
            Patient newPatient=new Patient();
            newPatient.setPatientName(dto.getUsername());
            newPatient.setGender("未知");
            newPatient.setPhone("");
            patientMapper.insert(newPatient);
            newUser.setRefId(newPatient.getPatientId());
        }else{
            return Result.error("无效身份");
        }
        sysUserMapper.insert(newUser);
        return Result.success("注册成功,请在登录后完善个人信息！");
    }
}
