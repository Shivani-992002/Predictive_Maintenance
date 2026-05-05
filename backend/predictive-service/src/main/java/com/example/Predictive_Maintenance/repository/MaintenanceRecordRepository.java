package com.example.Predictive_Maintenance.repository; // FULL path

import com.example.Predictive_Maintenance.model.MaintenanceRecord; // Path to the model
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MaintenanceRecordRepository extends JpaRepository<MaintenanceRecord, Long> {
}