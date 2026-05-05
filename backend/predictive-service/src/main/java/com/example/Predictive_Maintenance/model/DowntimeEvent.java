package com.example.Predictive_Maintenance.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "downtime_events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DowntimeEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "equipment_id")
    private Equipment equipment;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String reason; // e.g., Unscheduled, Scheduled Maintenance
    private Double costImpact; // Estimated USD loss
}
