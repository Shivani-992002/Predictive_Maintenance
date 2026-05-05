package com.example.Predictive_Maintenance.config;

import com.example.Predictive_Maintenance.model.*;
import com.example.Predictive_Maintenance.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Autowired
    private SensorRepository sensorRepository;

    @Autowired
    private DowntimeEventRepository downtimeRepository;

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        // 1. Seed Roles
        if (roleRepository.count() == 0) {
            roleRepository.save(new Role(null, ERole.ROLE_USER));
            roleRepository.save(new Role(null, ERole.ROLE_TECHNICIAN));
            roleRepository.save(new Role(null, ERole.ROLE_ADMIN));
        }

        // 2. Force refresh and seed 15 Assets & 20+ Alerts for visibility
        System.out.println("🧹 [RESET] Clearing existing assets/alerts for fresh seed...");
        alertRepository.deleteAll();
        downtimeRepository.deleteAll();
        sensorRepository.deleteAll();
        equipmentRepository.deleteAll();
        
        // Seed Admin User if not exists (keep persistent users)
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User("admin", "admin@example.com", encoder.encode("admin"));
            Set<Role> roles = new HashSet<>();
            Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
            roles.add(adminRole);
            admin.setRoles(roles);
            userRepository.save(admin);
        }

        // Seed Users
        seedUser("tech1", "tech@example.com", "tech1", ERole.ROLE_TECHNICIAN);
        seedUser("prod1", "prod@example.com", "prod1", ERole.ROLE_USER);

        // 3. Seed 15 Diverse Industrial Assets if count is low
        long currentCount = equipmentRepository.count();
        if (currentCount < 15) {
            System.out.println("🚀 [ANTIGRAVITY] SEEDING ADDITIONAL DUMMY ASSETS (" + currentCount + " -> 15) 🚀");
            String[][] newAssets = {
                {"CNC Machine - Floor A1", "Production Wing 1", "Operational"},
                {"Robotic Arm VR-20", "Assembly Line 4", "Operational"},
                {"Hydraulic Press P-500", "Forging Section", "Operational"},
                {"Conveyor System Beta", "Logistics Hub", "Maintenance Required"},
                {"Air Compressor AC-12", "Utility Bld", "Operational"},
                {"Welding Cell Unit 3", "Fabrication", "Down"},
                {"CNC Spinner - XR", "Production Wing 2", "Operational"},
                {"Packaging Station P2", "Final Pack", "Operational"},
                {"Industrial Oven H-9", "Coating Line", "Maintenance Required"},
                {"Generator G-100", "Power Substation", "Operational"},
                {"Centrifugal Pump CP-2", "Cooling Plant", "Operational"},
                {"Laser Cutter LX-5", "Precision Lab", "Operational"},
                {"Forklift Autonomous X1", "Warehouse B", "Operational"},
                {"HVAC Unit South", "Roof Top", "Operational"},
                {"Injection Molder IM-15", "Plastic Molding", "Down"}
            };

            for (int i = (int)currentCount; i < 15; i++) {
                seedEquipment(newAssets[i][0], newAssets[i][1], newAssets[i][2]);
            }
        }

        // 4. Seed Historical Downtime for Analytics (always seed for 15 assets)
        equipmentRepository.findAll().forEach(e -> {
            seedDowntime(e, "Unscheduled Component Failure", 2);
            seedDowntime(e, "Routine Safety Check", 1);
        });

        // 5. Seed 20+ Dynamic Alerts for Dashboard Visibility
        equipmentRepository.findAll().stream()
            .filter(e -> !"Operational".equalsIgnoreCase(e.getCurrentStatus()))
            .limit(20)
            .forEach(e -> {
                seedAlert(e, "Critical", "System Anomaly: High heat/vibration detected (" + e.getName() + ")");
                seedAlert(e, "Warning", "Parameter drift: Sensor recalibration needed (" + e.getName() + ")");
            });
    }

    private void seedUser(String username, String email, String password, ERole roleName) {
        if (!userRepository.existsByUsername(username)) {
            User user = new User(username, email, encoder.encode(password));
            Set<Role> roles = new HashSet<>();
            Role role = roleRepository.findByName(roleName)
                    .orElseThrow(() -> new RuntimeException("Error: Role " + roleName + " not found."));
            roles.add(role);
            user.setRoles(roles);
            userRepository.save(user);
        }
    }

    private void seedAlert(Equipment equipment, String severity, String message) {
        Alert alert = new Alert();
        alert.setEquipment(equipment);
        alert.setSeverity(severity);
        alert.setMessage(message);
        alert.setTimestamp(java.time.LocalDateTime.now().minusMinutes(30));
        alert.setStatus("Active");
        alertRepository.save(alert);
    }

    private void seedDowntime(Equipment equipment, String reason, int hours) {
        DowntimeEvent event = new DowntimeEvent();
        event.setEquipment(equipment);
        event.setStartTime(java.time.LocalDateTime.now().minusDays(1).minusHours(hours));
        event.setEndTime(java.time.LocalDateTime.now().minusDays(1));
        event.setReason(reason);
        event.setCostImpact(hours * 1250.0);
        downtimeRepository.save(event);
    }

    private void seedEquipment(String name, String location, String status) {
        Equipment equipment = new Equipment();
        equipment.setName(name);
        equipment.setLocation(location);
        equipment.setCurrentStatus(status);
        Equipment savedEquipment = equipmentRepository.save(equipment);

        // Add Sensors with thresholds
        addSensor(savedEquipment, "Vibration", "mm/s", 0.0, 8.5);
        addSensor(savedEquipment, "Temperature", "°C", 10.0, 85.0);
        addSensor(savedEquipment, "Pressure", "PSI", 30.0, 120.0);
    }

    private void addSensor(Equipment equipment, String type, String unit, Double min, Double max) {
        Sensor sensor = new Sensor();
        sensor.setSensorType(type);
        sensor.setUnitOfMeasure(unit);
        sensor.setMinThreshold(min);
        sensor.setMaxThreshold(max);
        sensor.setEquipment(equipment);
        sensorRepository.save(sensor);
    }
}
