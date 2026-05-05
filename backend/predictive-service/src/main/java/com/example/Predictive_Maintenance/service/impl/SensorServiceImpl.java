package com.example.Predictive_Maintenance.service.impl;

import com.example.Predictive_Maintenance.dto.SensorDTO;
import com.example.Predictive_Maintenance.model.Sensor;
import com.example.Predictive_Maintenance.repository.EquipmentRepository;
import com.example.Predictive_Maintenance.repository.SensorRepository;
import com.example.Predictive_Maintenance.service.ISensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SensorServiceImpl implements ISensorService {

    @Autowired
    private SensorRepository sensorRepository;

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Override
    public List<SensorDTO> getAllSensors() {
        return sensorRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SensorDTO addSensor(SensorDTO sensorDTO) {
        Sensor sensor = mapToEntity(sensorDTO);
        if (sensorDTO.getEquipmentId() != null) {
            equipmentRepository.findById(sensorDTO.getEquipmentId()).ifPresent(sensor::setEquipment);
        }
        Sensor savedSensor = sensorRepository.save(sensor);
        return mapToDTO(savedSensor);
    }

    @Override
    public SensorDTO updateSensor(Long id, SensorDTO sensorDTO) {
        return sensorRepository.findById(id).map(sensor -> {
            sensor.setMinThreshold(sensorDTO.getMinThreshold());
            sensor.setMaxThreshold(sensorDTO.getMaxThreshold());
            if (sensorDTO.getSensorType() != null) sensor.setSensorType(sensorDTO.getSensorType());
            if (sensorDTO.getUnitOfMeasure() != null) sensor.setUnitOfMeasure(sensorDTO.getUnitOfMeasure());
            
            Sensor saved = sensorRepository.save(sensor);
            return mapToDTO(saved);
        }).orElseThrow(() -> new RuntimeException("Sensor not found"));
    }

    @Override
    public SensorDTO getSensorById(Long id) {
        return sensorRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Sensor not found"));
    }

    private SensorDTO mapToDTO(Sensor sensor) {
        SensorDTO dto = new SensorDTO();
        dto.setSensorId(sensor.getSensorId());
        dto.setSensorType(sensor.getSensorType());
        dto.setUnitOfMeasure(sensor.getUnitOfMeasure());
        dto.setMinThreshold(sensor.getMinThreshold());
        dto.setMaxThreshold(sensor.getMaxThreshold());
        if (sensor.getEquipment() != null) {
            dto.setEquipmentId(sensor.getEquipment().getEquipmentId());
        }
        return dto;
    }

    private Sensor mapToEntity(SensorDTO dto) {
        Sensor sensor = new Sensor();
        sensor.setSensorId(dto.getSensorId());
        sensor.setSensorType(dto.getSensorType());
        sensor.setUnitOfMeasure(dto.getUnitOfMeasure());
        sensor.setMinThreshold(dto.getMinThreshold());
        sensor.setMaxThreshold(dto.getMaxThreshold());
        return sensor;
    }
}
