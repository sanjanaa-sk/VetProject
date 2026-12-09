package com.vethospital.backend.controller;

import com.vethospital.backend.entity.MedicalRecord;
import com.vethospital.backend.repository.MedicalRecordRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/medical-records")
public class MedicalRecordCrudController {

    private final MedicalRecordRepository medicalRecordRepository;

    public MedicalRecordCrudController(
            MedicalRecordRepository medicalRecordRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
    }

    @PutMapping("/{id}")
    public MedicalRecord updateRecord(
            @PathVariable Long id,
            @RequestBody MedicalRecord updatedRecord) {

        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Medical record not found"));

        record.setAnimalName(updatedRecord.getAnimalName());
        record.setDoctorName(updatedRecord.getDoctorName());
        record.setDiagnosis(updatedRecord.getDiagnosis());
        record.setTreatment(updatedRecord.getTreatment());
        record.setPrescription(updatedRecord.getPrescription());
        record.setVisitDate(updatedRecord.getVisitDate());

        return medicalRecordRepository.save(record);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        if (!medicalRecordRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        medicalRecordRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}