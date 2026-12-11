package com.example.Clinic.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RegisterDTO {
    @NotBlank(message="账号不能为空")
    private String username;
    @NotBlank(message="密码不能为空")
    private String password;
    @NotBlank(message="身份不能为空")
    private String role;
    @NotBlank(message="真实姓名不能为空")
    private String realName;
    private Integer deptId;
}
