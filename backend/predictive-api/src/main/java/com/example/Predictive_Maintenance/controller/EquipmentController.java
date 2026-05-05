package com.example.Predictive_Maintenance.controller;

import com.example.Predictive_Maintenance.dto.EquipmentDTO;
import com.example.Predictive_Maintenance.service.IEquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    @Autowired
    private IEquipmentService equipmentService;

    // 1. Get all equipment: http://localhost:8080/api/equipment
    @GetMapping
    public List<EquipmentDTO> getAllEquipment() {
        return equipmentService.getAllEquipment();
    }

    @GetMapping("/{id}")
    public EquipmentDTO getEquipmentById(@PathVariable Long id) {
        return equipmentService.getEquipmentById(id);
    }

    // 2. Add new equipment (This usually requires a POST request)
    @PostMapping
    public EquipmentDTO addEquipment(@RequestBody EquipmentDTO equipmentDTO) {
        return equipmentService.addEquipment(equipmentDTO);
    }
}