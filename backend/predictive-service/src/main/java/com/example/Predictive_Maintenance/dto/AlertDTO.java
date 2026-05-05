package com.example.Predictive_Maintenance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlertDTO {
    private Long id;
    private Long equipmentId;
    private String equipmentName;
    private String severity;
    private String message;
    private LocalDateTime timestamp;
    private String status;
    private Long maintenanceRecordId;
}
