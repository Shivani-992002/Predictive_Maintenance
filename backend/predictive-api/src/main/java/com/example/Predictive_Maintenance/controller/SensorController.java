package com.example.Predictive_Maintenance.controller;

import com.example.Predictive_Maintenance.dto.SensorDTO;
import com.example.Predictive_Maintenance.service.ISensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/sensors")
public class SensorController {

    @Autowired
    private ISensorService sensorService;

    @GetMapping
    public List<SensorDTO> getAllSensors() {
        return sensorService.getAllSensors();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SensorDTO> getSensorById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(sensorService.getSensorById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public SensorDTO addSensor(@RequestBody SensorDTO sensorDTO) {
        return sensorService.addSensor(sensorDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SensorDTO> updateSensor(@PathVariable Long id, @RequestBody SensorDTO sensorDTO) {
        try {
            return ResponseEntity.ok(sensorService.updateSensor(id, sensorDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
