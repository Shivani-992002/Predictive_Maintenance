package com.example.Predictive_Maintenance.service;

import com.example.Predictive_Maintenance.dto.MaintenanceRecordDTO;
import java.util.List;

public interface IMaintenanceRecordService {
    List<MaintenanceRecordDTO> getAllRecords();
    MaintenanceRecordDTO logMaintenance(MaintenanceRecordDTO recordDTO);
}
