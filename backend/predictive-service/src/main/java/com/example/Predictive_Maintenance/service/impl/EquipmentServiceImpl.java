package com.example.Predictive_Maintenance.service.impl;

import com.example.Predictive_Maintenance.dto.EquipmentDTO;
import com.example.Predictive_Maintenance.model.Equipment;
import com.example.Predictive_Maintenance.repository.EquipmentRepository;
import com.example.Predictive_Maintenance.service.IEquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Predictive_Maintenance.exception.ResourceNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipmentServiceImpl implements IEquipmentService {

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Override
    public List<EquipmentDTO> getAllEquipment() {
        return equipmentRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EquipmentDTO getEquipmentById(Long id) {
        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment not found with ID: " + id));
        return mapToDTO(equipment);
    }

    @Override
    public EquipmentDTO addEquipment(EquipmentDTO equipmentDTO) {
        Equipment equipment = mapToEntity(equipmentDTO);
        Equipment savedEquipment = equipmentRepository.save(equipment);
        return mapToDTO(savedEquipment);
    }

    private EquipmentDTO mapToDTO(Equipment equipment) {
        EquipmentDTO dto = new EquipmentDTO();
        dto.setEquipmentId(equipment.getEquipmentId());
        dto.setName(equipment.getName());
        dto.setType(equipment.getType());
        dto.setManufacturer(equipment.getManufacturer());
        dto.setInstallationDate(equipment.getInstallationDate());
        dto.setLocation(equipment.getLocation());
        dto.setCurrentStatus(equipment.getCurrentStatus());
        return dto;
    }

    private Equipment mapToEntity(EquipmentDTO dto) {
        Equipment equipment = new Equipment();
        equipment.setEquipmentId(dto.getEquipmentId());
        equipment.setName(dto.getName());
        equipment.setType(dto.getType());
        equipment.setManufacturer(dto.getManufacturer());
        equipment.setInstallationDate(dto.getInstallationDate());
        equipment.setLocation(dto.getLocation());
        equipment.setCurrentStatus(dto.getCurrentStatus());
        return equipment;
    }
}
