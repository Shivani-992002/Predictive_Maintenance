package com.example.Predictive_Maintenance.controller;

import com.example.Predictive_Maintenance.dto.MaintenanceRecordDTO;
import com.example.Predictive_Maintenance.service.IMaintenanceRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceRecordController {

    @Autowired
    private IMaintenanceRecordService maintenanceService;

    @GetMapping
    public List<MaintenanceRecordDTO> getAllRecords() {
        return maintenanceService.getAllRecords();
    }

    @PostMapping
    public MaintenanceRecordDTO logMaintenance(@RequestBody MaintenanceRecordDTO recordDTO) {
        return maintenanceService.logMaintenance(recordDTO);
    }
}
