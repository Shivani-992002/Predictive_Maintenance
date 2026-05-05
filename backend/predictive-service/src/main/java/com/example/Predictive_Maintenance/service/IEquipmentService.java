package com.example.Predictive_Maintenance.service;

import com.example.Predictive_Maintenance.dto.EquipmentDTO;
import java.util.List;

public interface IEquipmentService {
    List<EquipmentDTO> getAllEquipment();
    EquipmentDTO getEquipmentById(Long id);
    EquipmentDTO addEquipment(EquipmentDTO equipmentDTO);
}
