package com.example.Predictive_Maintenance.controller;

import com.example.Predictive_Maintenance.dto.SensorDataDTO;
import com.example.Predictive_Maintenance.service.ISensorDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensordata")
public class SensorDataController {

    @Autowired
    private ISensorDataService sensorDataService;

    @GetMapping
    public List<SensorDataDTO> getAllData() {
        return sensorDataService.getAllData();
    }

    @PostMapping
    public SensorDataDTO recordReading(@RequestBody SensorDataDTO dataDTO) {
        return sensorDataService.processAndSaveReading(dataDTO);
    }
}