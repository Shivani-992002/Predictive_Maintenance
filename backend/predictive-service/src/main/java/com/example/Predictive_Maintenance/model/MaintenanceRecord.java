package com.example.Predictive_Maintenance.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recordId;

    @ManyToOne
    @JoinColumn(name = "equipment_id")
    private Equipment equipment;

    private LocalDate datePerformed;
    private String description;
    private String technicianName;
    private Double cost;
    private String status; // e.g., SCHEDULED, COMPLETED
}
