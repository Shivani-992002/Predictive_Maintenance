package com.example.Predictive_Maintenance.repository;

import com.example.Predictive_Maintenance.model.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findByStatus(String status);
    List<Alert> findByEquipment_EquipmentId(Long id);
}
