package com.example.Predictive_Maintenance.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DowntimeRecordDTO {
    private Long id;
    private String equipmentName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String reason;
    private Double costImpact;
}
