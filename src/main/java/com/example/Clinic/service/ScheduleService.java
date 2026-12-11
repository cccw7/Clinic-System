package com.example.Clinic.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Clinic.entity.Schedule;
import com.example.Clinic.mapper.ScheduleMapper;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class ScheduleService {
    @Autowired
    private ScheduleMapper scheduleMapper;
    public void addSchedule(Schedule schedule){
        schedule.setRemainNum(schedule.getTotalNum());
        scheduleMapper.insert(schedule);
    }
    public List<Schedule> listByDoctorAndDate(Integer doctorId,String workDate){
        QueryWrapper<Schedule> wrapper=new QueryWrapper<>();
        wrapper.eq("doctor_id",doctorId)
                .eq("work_date",workDate)
                .orderByAsc("start_time");
        return scheduleMapper.selectList(wrapper);
    }
    @Transactional(rollbackFor=Exception.class)
    public void copySchedule(Integer doctorId,String sourceDate,String targetDate){
        List<Schedule> sourceSchedule=listByDoctorAndDate(doctorId,sourceDate);
        if(sourceSchedule.isEmpty()){
            throw new RuntimeException("源日期没有排班，无法复制！");
        }
        for(Schedule source:sourceSchedule){
            Schedule newSchedule=new Schedule();
            newSchedule.setDoctorId(doctorId);
            newSchedule.setWorkDate(targetDate);
            newSchedule.setStartTime(source.getStartTime());
            newSchedule.setEndTime(source.getEndTime());
            newSchedule.setTotalNum(source.getTotalNum());
            newSchedule.setRemainNum(source.getTotalNum());
            scheduleMapper.insert(newSchedule);
        }
    }
    public void deleteSchedule(Integer id){
        scheduleMapper.deleteById(id);
    }
    public void updateSchedule(Schedule schedule){
        scheduleMapper.updateById(schedule);
    }
}
