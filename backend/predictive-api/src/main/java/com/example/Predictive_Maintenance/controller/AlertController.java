package com.example.Predictive_Maintenance.controller;

import com.example.Predictive_Maintenance.dto.AlertDTO;
import com.example.Predictive_Maintenance.model.Alert;
import com.example.Predictive_Maintenance.repository.AlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private com.example.Predictive_Maintenance.repository.MaintenanceRecordRepository maintenanceRepository;

    @GetMapping
    public List<AlertDTO> getAllAlerts() {
        return alertRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/active")
    public List<AlertDTO> getActiveAlerts() {
        return alertRepository.findByStatus("Active").stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @PostMapping("/{id}/acknowledge")
    public ResponseEntity<?> acknowledgeAlert(@PathVariable Long id) {
        return alertRepository.findById(id).map(alert -> {
            alert.setStatus("Acknowledged");
            alertRepository.save(alert);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/schedule")
    public ResponseEntity<?> scheduleRepair(@PathVariable Long id, @RequestBody com.example.Predictive_Maintenance.dto.MaintenanceRecordDTO recordDTO) {
        return alertRepository.findById(id).map(alert -> {
            com.example.Predictive_Maintenance.model.MaintenanceRecord record = new com.example.Predictive_Maintenance.model.MaintenanceRecord();
            record.setEquipment(alert.getEquipment());
            record.setStatus("SCHEDULED");
            record.setTechnicianName(recordDTO.getTechnicianName());
            record.setDatePerformed(java.time.LocalDate.now().plusDays(1)); // Default for demo
            record.setDescription("Repair scheduled from alert: " + alert.getMessage());
            
            com.example.Predictive_Maintenance.model.MaintenanceRecord saved = maintenanceRepository.save(record);
            
            alert.setStatus("Scheduled");
            alert.setMaintenanceRecordId(saved.getRecordId());
            alertRepository.save(alert);
            
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<?> completeRepair(@PathVariable Long id) {
        return alertRepository.findById(id).map(alert -> {
            if (alert.getMaintenanceRecordId() != null) {
                maintenanceRepository.findById(alert.getMaintenanceRecordId()).ifPresent(record -> {
                    record.setStatus("COMPLETED");
                    record.setDatePerformed(java.time.LocalDate.now());
                    maintenanceRepository.save(record);
                });
            }
            alert.setStatus("Resolved");
            alertRepository.save(alert);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    private AlertDTO mapToDTO(Alert alert) {
        AlertDTO dto = new AlertDTO();
        dto.setId(alert.getId());
        dto.setSeverity(alert.getSeverity());
        dto.setMessage(alert.getMessage());
        dto.setTimestamp(alert.getTimestamp());
        dto.setStatus(alert.getStatus());
        dto.setMaintenanceRecordId(alert.getMaintenanceRecordId());
        if (alert.getEquipment() != null) {
            dto.setEquipmentId(alert.getEquipment().getEquipmentId());
            dto.setEquipmentName(alert.getEquipment().getName());
        }
        return dto;
    }
}
