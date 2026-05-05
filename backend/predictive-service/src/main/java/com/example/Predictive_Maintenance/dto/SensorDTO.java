package com.example.Predictive_Maintenance.dto;

import lombok.Data;

@Data
public class SensorDTO {
    private Long sensorId;
    private String sensorType;
    private String unitOfMeasure;
    private Long equipmentId;
    private Double minThreshold;
    private Double maxThreshold;
}
