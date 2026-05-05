package com.example.Predictive_Maintenance.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MaintenanceRecordDTO {
    private Long recordId;
    private LocalDate datePerformed;
    private String description;
    private String technicianName;
    private Double cost;
    private Long equipmentId;
    private String status;
}
