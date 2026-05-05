package com.example.Predictive_Maintenance.service;

import com.example.Predictive_Maintenance.dto.AnalyticsDTO;
import java.util.List;

public interface IAnalyticsService {
    AnalyticsDTO getGlobalAnalytics();
    AnalyticsDTO getEquipmentAnalytics(Long equipmentId);
    List<com.example.Predictive_Maintenance.dto.DowntimeRecordDTO> getHistoricalDowntime();
    byte[] exportToExcel() throws java.io.IOException;
}
