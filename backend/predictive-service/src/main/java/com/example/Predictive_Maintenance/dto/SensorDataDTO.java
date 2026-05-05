package com.example.Predictive_Maintenance.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SensorDataDTO {
    private Long dataId;
    private Double value;
    private LocalDateTime timestamp;
    private Long sensorId;
}
