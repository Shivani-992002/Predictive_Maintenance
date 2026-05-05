package com.example.Predictive_Maintenance.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EquipmentDTO {
    private Long equipmentId;
    private String name;
    private String type;
    private String manufacturer;
    private LocalDate installationDate;
    private String location;
    private String currentStatus;
}
