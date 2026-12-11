package com.example.Clinic.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Clinic.dto.RegistrationDTO;
import com.example.Clinic.entity.Patient;
import com.example.Clinic.entity.RegCategory;
import com.example.Clinic.entity.Registration;
import com.example.Clinic.entity.Schedule;
import com.example.Clinic.mapper.PatientMapper;
import com.example.Clinic.mapper.RegCategoryMapper;
import com.example.Clinic.mapper.RegistrationMapper;
import com.example.Clinic.mapper.ScheduleMapper;
import com.example.Clinic.vo.RegistrationDetailVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationService {
    @Autowired
    private RegistrationMapper registrationMapper;
    @Autowired
    private ScheduleMapper scheduleMapper;
    @Autowired
    private RegCategoryMapper regCategoryMapper;
    @Autowired
    private PatientMapper patientMapper;

    @Transactional(rollbackFor = Exception.class)
    public void createRegistration(RegistrationDTO dto){
        RegCategory category=regCategoryMapper.selectById(dto.getCategoryId());
        if(category==null){
            throw new RuntimeException("挂号类别不存在！");
        }
        Schedule schedule=scheduleMapper.selectById(dto.getScheduleId());
        if(schedule==null){
            throw new RuntimeException("排班不存在！");
        }
        if(schedule.getRemainNum()<=0){
            throw new RuntimeException("该时段号源已取完，请选择其他时段！");
        }
        QueryWrapper<Registration> regWrapper=new QueryWrapper<>();
        regWrapper.eq("patient_id", dto.getPatientId())
                  .eq("schedule_id", dto.getScheduleId())
                  .ne("status", "已取消");
        if(registrationMapper.selectCount(regWrapper)>0){
            throw new RuntimeException("您已经挂过该时段的号了，请勿重复挂号！");
        }
        schedule.setRemainNum(schedule.getRemainNum()-1);
        scheduleMapper.updateById(schedule);
        Registration reg=new Registration();
        reg.setPatientId(dto.getPatientId());
        reg.setDoctorId(dto.getDoctorId());
        reg.setScheduleId(dto.getScheduleId());
        reg.setScheduleId(dto.getScheduleId());
        reg.setCategoryId(dto.getCategoryId());
        reg.setRegTime(LocalDateTime.now());
        reg.setStatus("未就诊");
        reg.setFee(category.getFee());
        registrationMapper.insert(reg);
    }
    public void updateStatus(Integer regId,String status){
        Registration reg=registrationMapper.selectById(regId);
        if(reg==null){
            throw new RuntimeException("挂号记录不存在！");
        }
        if("已完成".equals(reg.getStatus())||"已取消".equals(reg.getStatus())){
            throw new RuntimeException("该挂号单已结束，无法再次修改状态！");
        }
        if("失约".equals(reg.getStatus())){
            Patient patient=patientMapper.selectById(reg.getPatientId());
            if(patient!=null){
                patient.setMissCount(patient.getMissCount()==null?0:patient.getMissCount()+1);
                patientMapper.updateById(patient);
            }
        }
        reg.setStatus(status);
        registrationMapper.updateById(reg);
    }
    public List<RegistrationDetailVO> listDetails(Integer patientId){
        return registrationMapper.selectRegistrationDetail(patientId);
    }
}
