package com.example.Predictive_Maintenance.service;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface IImportService {
    void importEquipmentFromCsv(MultipartFile file) throws IOException;
}
