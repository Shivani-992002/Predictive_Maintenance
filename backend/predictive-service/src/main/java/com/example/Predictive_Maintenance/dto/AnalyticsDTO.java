package com.example.Predictive_Maintenance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsDTO {
    private Double availability; // Percentage (e.g. 98.5)
    private Double mtbf; // Mean Time Between Failures in hours
    private Double mttr; // Mean Time To Repair in hours
    private Double totalCostSavings; // Estimated USD
    private Map<String, Double> costBreakdown; // Avoided vs. Realized
}
