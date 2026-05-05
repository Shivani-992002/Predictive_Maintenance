package com.example.Predictive_Maintenance.service;

import com.example.Predictive_Maintenance.dto.SensorDTO;
import java.util.List;

public interface ISensorService {
    List<SensorDTO> getAllSensors();
    SensorDTO addSensor(SensorDTO sensorDTO);
    SensorDTO updateSensor(Long id, SensorDTO sensorDTO);
    SensorDTO getSensorById(Long id);
}
