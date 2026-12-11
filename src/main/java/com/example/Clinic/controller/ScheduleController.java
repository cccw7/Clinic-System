package com.example.Clinic.controller;

import com.example.Clinic.common.Result;
import com.example.Clinic.dto.CopyScheduleDTO;
import com.example.Clinic.entity.Schedule;
import com.example.Clinic.mapper.ScheduleMapper;
import com.example.Clinic.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {
    @Autowired
    private ScheduleService scheduleService;
    @PostMapping("/add")
    public Result<Void> add(@RequestBody Schedule schedule){
        scheduleService.addSchedule(schedule);
        return Result.success();
    }
    @GetMapping("/list")
    public Result<List<Schedule>> list(@RequestParam Integer doctorId,@RequestParam String workDate){
        return Result.success(scheduleService.listByDoctorAndDate(doctorId,workDate));
    }
    @PostMapping("/copy")
    public Result<Void> copy(@RequestBody CopyScheduleDTO dto){
        scheduleService.copySchedule(dto.getDoctorId(), dto.getSourceDate(), dto.getTargetDate());
        return Result.success();
    }
    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Integer id){
        scheduleService.deleteSchedule(id);
        return Result.success();
    }
    @PutMapping("/update")
    public Result<Void> update(@RequestBody Schedule schedule){
        scheduleService.updateSchedule(schedule);
        return Result.success();
    }
}
