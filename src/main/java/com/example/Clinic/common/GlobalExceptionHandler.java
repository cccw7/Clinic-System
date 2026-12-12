package com.example.Clinic.common;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValidation(MethodArgumentNotValidException e){
        String msg=e.getBindingResult().getFieldErrors()
                .stream().findFirst().map(FieldError::getDefaultMessage).orElse("参数不合法");
        return Result.error(msg);
    }
    @ExceptionHandler(DuplicateKeyException.class)
    public Result<Void> handleDuplicate(){
        return Result.error("数据已存在，请勿重复提交");
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public Result<Void> handleForeignKey(){
        return Result.error("该记录已被业务引用，不能删除");
    }
    @ExceptionHandler(Exception.class)
    public Result<Void> handleOther(Exception e){
        return Result.error("操作失败"+e.getMessage());
    }
}
