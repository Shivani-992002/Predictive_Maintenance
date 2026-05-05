package com.example.Predictive_Maintenance.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sensor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sensorId;

    @ManyToOne
    @JoinColumn(name = "equipment_id")
    private Equipment equipment;

    private String sensorType; // e.g., Temp, Vibration
    private String unitOfMeasure;
    
    private Double minThreshold;
    private Double maxThreshold;

    @OneToMany(mappedBy = "sensor", cascade = CascadeType.ALL)
    private List<SensorData> sensorDataList;
}
