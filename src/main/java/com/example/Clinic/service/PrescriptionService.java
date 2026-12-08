package com.example.Clinic.service;

import com.example.Clinic.dto.CreatePrescriptionDTO;
import com.example.Clinic.dto.PrescriptionItemDTO;
import com.example.Clinic.entity.Drug;
import com.example.Clinic.entity.Prescription;
import com.example.Clinic.entity.PrescriptionItem;
import com.example.Clinic.entity.Registration;
import com.example.Clinic.mapper.DrugMapper;
import com.example.Clinic.mapper.PrescriptionItemMapper;
import com.example.Clinic.mapper.PrescriptionMapper;
import com.example.Clinic.mapper.RegistrationMapper;
import com.example.Clinic.vo.PrescriptionDetailVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PrescriptionService {
    @Autowired
    private RegistrationMapper registrationMapper;
    @Autowired
    private PrescriptionMapper prescriptionMapper;
    @Autowired
    private PrescriptionItemMapper prescriptionItemMapper;
    @Autowired
    private DrugMapper drugMapper;
    @Transactional(rollbackFor = Exception.class)
    public void createPrescription(CreatePrescriptionDTO dto){
        Prescription presc=new Prescription();
        presc.setRegId(dto.getRegId());
        presc.setDiagnosis(dto.getDiagnosis());
        presc.setPrescTime(LocalDateTime.now());
        prescriptionMapper.insert(presc);
        Integer prescId=presc.getPrescId();
        for(PrescriptionItemDTO itemDto:dto.getItems()){
            Drug drug=drugMapper.selectById(itemDto.getDrugId());
            if(drug==null){
                throw new RuntimeException("药品不存在！");
            }
            if(drug.getStock()<itemDto.getQuantity()){
                throw new RuntimeException("药品【" +drug.getDrugName()+"】库存不足,当前仅剩"+drug.getStock()+drug.getUnit());
            }
            drug.setStock(drug.getStock()- itemDto.getQuantity());
            drugMapper.updateById(drug);
            PrescriptionItem item=new PrescriptionItem();
            item.setPrescId(prescId);
            item.setDrugId(itemDto.getDrugId());
            item.setQuantity(itemDto.getQuantity());
            item.setDosage(itemDto.getDosage());
            item.setFrequency(itemDto.getFrequency());
            prescriptionItemMapper.insert(item);
        }
        Registration reg=new Registration();
        reg.setRegId(dto.getRegId());
        reg.setStatus("已就诊");
        registrationMapper.updateById(reg);
    }
    public List<PrescriptionDetailVO> list(Integer prescId){
        return prescriptionMapper.selectPrescriptionDetail(prescId);
    }
}
