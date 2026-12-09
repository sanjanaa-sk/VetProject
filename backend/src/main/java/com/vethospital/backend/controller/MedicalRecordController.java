package com.vethospital.backend.controller;

import com.vethospital.backend.entity.MedicalRecord;
import com.vethospital.backend.service.MedicalRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(
            MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    @GetMapping
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordService.getAllRecords();
    }

    @GetMapping("/owner/{ownerId}")
    public List<MedicalRecord> getRecordsByOwner(
            @PathVariable Long ownerId) {
        return medicalRecordService.getRecordsByOwner(ownerId);
    }

    @PostMapping("/animal/{animalId}")
    public MedicalRecord saveMedicalRecordForAnimal(
            @PathVariable Long animalId,
            @RequestBody MedicalRecord medicalRecord) {
        return medicalRecordService.saveRecordForAnimal(
                animalId, medicalRecord);
    }
}
