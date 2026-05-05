package com.example.Predictive_Maintenance.repository;

import com.example.Predictive_Maintenance.model.DowntimeEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DowntimeEventRepository extends JpaRepository<DowntimeEvent, Long> {
    List<DowntimeEvent> findByEquipment_EquipmentId(Long id);
}
