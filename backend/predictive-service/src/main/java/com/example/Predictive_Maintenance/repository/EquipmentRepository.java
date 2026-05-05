package com.example.Predictive_Maintenance.repository;

import com.example.Predictive_Maintenance.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
    // This interface gives you findAll(), save(), delete(), etc. for free!
}