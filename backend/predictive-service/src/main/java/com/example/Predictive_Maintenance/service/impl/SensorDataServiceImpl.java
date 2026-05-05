package com.example.Predictive_Maintenance.service.impl;

import com.example.Predictive_Maintenance.model.Equipment;
import com.example.Predictive_Maintenance.model.Sensor;
import com.example.Predictive_Maintenance.model.SensorData;
import com.example.Predictive_Maintenance.repository.EquipmentRepository;
import com.example.Predictive_Maintenance.repository.SensorDataRepository;
import com.example.Predictive_Maintenance.repository.SensorRepository;
import com.example.Predictive_Maintenance.service.ISensorDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Predictive_Maintenance.dto.SensorDataDTO;
import com.example.Predictive_Maintenance.dto.MaintenanceRecordDTO;
import com.example.Predictive_Maintenance.service.IMaintenanceRecordService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SensorDataServiceImpl implements ISensorDataService {

    @Autowired
    private SensorDataRepository sensorDataRepository;
    @Autowired
    private SensorRepository sensorRepository;
    @Autowired
    private EquipmentRepository equipmentRepository;
    @Autowired
    private IMaintenanceRecordService maintenanceRecordService;
    @Autowired
    private com.example.Predictive_Maintenance.repository.AlertRepository alertRepository;

    @Override
    public List<SensorDataDTO> getAllData() {
        return sensorDataRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SensorDataDTO processAndSaveReading(SensorDataDTO incomingDataDTO) {
        SensorData incomingData = mapToEntity(incomingDataDTO);

        if (incomingDataDTO.getSensorId() != null) {
            sensorRepository.findById(incomingDataDTO.getSensorId()).ifPresent(incomingData::setSensor);
        }

        SensorData savedData = sensorDataRepository.save(incomingData);

        Sensor sensor = incomingData.getSensor();
        if (sensor == null && incomingDataDTO.getSensorId() != null) {
            sensor = sensorRepository.findById(incomingDataDTO.getSensorId()).orElse(null);
        }

        if (sensor != null && sensor.getEquipment() != null) {
            Equipment equipment = sensor.getEquipment();
            boolean isAnomaly = false;
            String reason = "";

            
            if ("Vibration".equalsIgnoreCase(sensor.getSensorType()) && incomingData.getValue() > 8.5) {
                isAnomaly = true;
                reason = "High vibration detected (" + incomingData.getValue() + " mm/s). Possible bearing failure.";
            } else if ("Temperature".equalsIgnoreCase(sensor.getSensorType()) && incomingData.getValue() > 85.0) {
                isAnomaly = true;
                reason = "Overheating detected (" + incomingData.getValue() + " °C). Possible cooling system failure.";
            } else if ("Pressure".equalsIgnoreCase(sensor.getSensorType()) && (incomingData.getValue() < 30.0 || incomingData.getValue() > 120.0)) {
                isAnomaly = true;
                reason = "Abnormal pressure levels (" + incomingData.getValue() + " PSI). Check valves and seals.";
            }

            // If the dummy ML model flags an anomaly, update equipment status
            if (isAnomaly && !"WARNING: MAINTENANCE REQUIRED".equals(equipment.getCurrentStatus())) {
                equipment.setCurrentStatus("WARNING: MAINTENANCE REQUIRED");
                equipmentRepository.save(equipment);
                
                // Automatically dispatch a MaintenanceRecord
                MaintenanceRecordDTO recordDTO = new MaintenanceRecordDTO();
                recordDTO.setEquipmentId(equipment.getEquipmentId());
                recordDTO.setDescription("AUTOMATED PREDICTIVE ALERT: " + reason);
                recordDTO.setDatePerformed(java.time.LocalDate.now()); // Date is required
                maintenanceRecordService.logMaintenance(recordDTO);

                System.out.println("PREDICTIVE ALERT TRIGGERED for Equipment ID " + equipment.getEquipmentId() + ": " + reason);

                // PERSIST ALERT FOR SIDEBAR
                com.example.Predictive_Maintenance.model.Alert alert = new com.example.Predictive_Maintenance.model.Alert();
                alert.setEquipment(equipment);
                alert.setSeverity("Critical");
                alert.setMessage(reason);
                alert.setTimestamp(java.time.LocalDateTime.now());
                alert.setStatus("Active");
                alertRepository.save(alert);
            }
        }
        return mapToDTO(savedData);
    }

    private SensorDataDTO mapToDTO(SensorData data) {
        SensorDataDTO dto = new SensorDataDTO();
        dto.setDataId(data.getDataId());
        dto.setValue(data.getValue());
        dto.setTimestamp(data.getTimestamp());
        if (data.getSensor() != null) {
            dto.setSensorId(data.getSensor().getSensorId());
        }
        return dto;
    }

    private SensorData mapToEntity(SensorDataDTO dto) {
        SensorData data = new SensorData();
        data.setDataId(dto.getDataId());
        data.setValue(dto.getValue());
        data.setTimestamp(dto.getTimestamp());
        return data;
    }
}