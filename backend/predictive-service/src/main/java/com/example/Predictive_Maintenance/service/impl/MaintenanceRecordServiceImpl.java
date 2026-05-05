package com.example.Predictive_Maintenance.service.impl;

import com.example.Predictive_Maintenance.dto.MaintenanceRecordDTO;
import com.example.Predictive_Maintenance.model.MaintenanceRecord;
import com.example.Predictive_Maintenance.repository.EquipmentRepository;
import com.example.Predictive_Maintenance.repository.MaintenanceRecordRepository;
import com.example.Predictive_Maintenance.service.IMaintenanceRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaintenanceRecordServiceImpl implements IMaintenanceRecordService {

    @Autowired
    private MaintenanceRecordRepository maintenanceRepository;

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Override
    public List<MaintenanceRecordDTO> getAllRecords() {
        return maintenanceRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MaintenanceRecordDTO logMaintenance(MaintenanceRecordDTO recordDTO) {
        MaintenanceRecord record = mapToEntity(recordDTO);
        if (recordDTO.getEquipmentId() != null) {
            equipmentRepository.findById(recordDTO.getEquipmentId()).ifPresent(record::setEquipment);
        }
        MaintenanceRecord savedRecord = maintenanceRepository.save(record);
        return mapToDTO(savedRecord);
    }

    private MaintenanceRecordDTO mapToDTO(MaintenanceRecord record) {
        MaintenanceRecordDTO dto = new MaintenanceRecordDTO();
        dto.setRecordId(record.getRecordId());
        dto.setDatePerformed(record.getDatePerformed());
        dto.setDescription(record.getDescription());
        dto.setTechnicianName(record.getTechnicianName());
        dto.setCost(record.getCost());
        dto.setStatus(record.getStatus());
        if (record.getEquipment() != null) {
            dto.setEquipmentId(record.getEquipment().getEquipmentId());
        }
        return dto;
    }

    private MaintenanceRecord mapToEntity(MaintenanceRecordDTO dto) {
        MaintenanceRecord record = new MaintenanceRecord();
        record.setRecordId(dto.getRecordId());
        record.setDatePerformed(dto.getDatePerformed());
        record.setDescription(dto.getDescription());
        record.setTechnicianName(dto.getTechnicianName());
        record.setCost(dto.getCost());
        record.setStatus(dto.getStatus());
        return record;
    }
}
