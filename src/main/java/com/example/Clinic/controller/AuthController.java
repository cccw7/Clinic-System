package com.example.Clinic.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Clinic.common.JwtUtil;
import com.example.Clinic.common.Result;
import com.example.Clinic.entity.SysUser;
import com.example.Clinic.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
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
    @PostMapping("/register")
    public Result<String> register(@RequestBody SysUser registerUser){
        QueryWrapper<SysUser> wrapper=new QueryWrapper<>();
        wrapper.eq("username",registerUser.getUsername());
        if(sysUserMapper.selectCount(wrapper)>0){
            return Result.error("用户名已存在");
        }
        if("DOCTOR".equals(registerUser.getRole())){
            if(registerUser.getRefId()==null){
                return Result.error("医生注册需要提供科室关联ID");
            }
        }
        sysUserMapper.insert(registerUser);
        return Result.success("注册成功");
    }
}
