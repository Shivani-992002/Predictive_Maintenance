package com.example.Predictive_Maintenance.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long equipmentId;

    private String name;

    private String type;
    private String manufacturer;
    private LocalDate installationDate;
    private String location;
    private String currentStatus;

    // cascade = CascadeType.ALL means if you delete equipment, its sensors are deleted too
    @OneToMany(mappedBy = "equipment", cascade = CascadeType.ALL)
    private List<Sensor> sensors;

    @OneToMany(mappedBy = "equipment", cascade = CascadeType.ALL)
    private List<MaintenanceRecord> maintenanceRecords;
}