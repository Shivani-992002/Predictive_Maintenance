package com.example.Predictive_Maintenance.service;

import com.example.Predictive_Maintenance.dto.SensorDataDTO;
import java.util.List;

public interface ISensorDataService {
    List<SensorDataDTO> getAllData();
    SensorDataDTO processAndSaveReading(SensorDataDTO incomingDataDTO);
}
