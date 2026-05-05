package com.example.Predictive_Maintenance.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "equipment_id")
    private Equipment equipment;

    private String severity; // e.g., Critical, Warning, Info
    private String message;
    private LocalDateTime timestamp;
    private String status; // e.g., Active, Acknowledged, Scheduled, Resolved
    private Long maintenanceRecordId; // Link to the scheduled repair
}
