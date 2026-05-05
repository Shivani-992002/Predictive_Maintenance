package com.example.Predictive_Maintenance.service.impl;

import com.example.Predictive_Maintenance.model.Equipment;
import com.example.Predictive_Maintenance.repository.EquipmentRepository;
import com.example.Predictive_Maintenance.service.IImportService;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ImportServiceImpl implements IImportService {

    @Autowired
    private EquipmentRepository equipmentRepository;

    @Override
    @Transactional
    public void importEquipmentFromCsv(MultipartFile file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));
             CSVParser csvParser = new CSVParser(reader, CSVFormat.Builder.create(CSVFormat.DEFAULT)
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .setIgnoreHeaderCase(true)
                     .setTrim(true)
                     .build())) {

            List<Equipment> equipmentList = new ArrayList<>();
            for (CSVRecord csvRecord : csvParser) {
                Equipment equipment = new Equipment();
                equipment.setName(csvRecord.get("Name"));
                equipment.setType(csvRecord.get("Type"));
                equipment.setManufacturer(csvRecord.get("Manufacturer"));
                equipment.setLocation(csvRecord.get("Location"));
                equipment.setCurrentStatus("Operational"); // Default status

                equipmentList.add(equipment);
            }

            equipmentRepository.saveAll(equipmentList);
        }
    }
}
