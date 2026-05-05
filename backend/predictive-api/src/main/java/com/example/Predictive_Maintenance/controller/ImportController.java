package com.example.Predictive_Maintenance.controller;

import com.example.Predictive_Maintenance.service.IImportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/import")
public class ImportController {

    @Autowired
    private IImportService importService;

    @PostMapping("/equipment")
    public ResponseEntity<?> importEquipment(@RequestParam("file") MultipartFile file) {
        try {
            importService.importEquipmentFromCsv(file);
            return ResponseEntity.ok("Bulk import successful.");
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Import failed: " + e.getMessage());
        } catch (Exception e) {
             return ResponseEntity.badRequest().body("Check CSV format (Name, Type, Manufacturer, Location): " + e.getMessage());
        }
    }
}
