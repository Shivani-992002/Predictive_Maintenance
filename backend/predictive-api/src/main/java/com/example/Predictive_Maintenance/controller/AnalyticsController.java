package com.example.Predictive_Maintenance.controller;

import com.example.Predictive_Maintenance.dto.AnalyticsDTO;
import com.example.Predictive_Maintenance.service.IAnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    @Autowired
    private IAnalyticsService analyticsService;

    @GetMapping("/global")
    public ResponseEntity<AnalyticsDTO> getGlobalAnalytics() {
        return ResponseEntity.ok(analyticsService.getGlobalAnalytics());
    }

    @GetMapping("/equipment/{id}")
    public ResponseEntity<AnalyticsDTO> getEquipmentAnalytics(@PathVariable Long id) {
        return ResponseEntity.ok(analyticsService.getEquipmentAnalytics(id));
    }

    @GetMapping("/history")
    public ResponseEntity<List<com.example.Predictive_Maintenance.dto.DowntimeRecordDTO>> getHistoricalDowntime() {
        return ResponseEntity.ok(analyticsService.getHistoricalDowntime());
    }

    @GetMapping("/export/excel")
    public ResponseEntity<byte[]> exportExcel() throws java.io.IOException {
        byte[] data = analyticsService.exportToExcel();
        return ResponseEntity.ok()
                .header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=predictive_maintenance_report.xlsx")
                .contentType(org.springframework.http.MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
    }
}
