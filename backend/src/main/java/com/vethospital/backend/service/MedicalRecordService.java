package com.vethospital.backend.service;

import com.vethospital.backend.entity.Animal;
import com.vethospital.backend.entity.MedicalRecord;
import com.vethospital.backend.repository.AnimalRepository;
import com.vethospital.backend.repository.MedicalRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final AnimalRepository animalRepository;

    public MedicalRecordService(
            MedicalRecordRepository medicalRecordRepository,
            AnimalRepository animalRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.animalRepository = animalRepository;
    }

    public List<MedicalRecord> getAllRecords() {
        return medicalRecordRepository.findAll();
    }

    public MedicalRecord saveRecord(MedicalRecord record) {
        return medicalRecordRepository.save(record);
    }

    public List<MedicalRecord> getRecordsByOwner(Long ownerId) {
        return medicalRecordRepository
                .findByAnimal_AnimalOwner_Id(ownerId);
    }

    public MedicalRecord saveRecordForAnimal(
            Long animalId, MedicalRecord record) {
        Animal animal = animalRepository.findById(animalId)
                .orElseThrow(() ->
                        new RuntimeException("Animal not found"));

        record.setAnimal(animal);
        record.setAnimalName(animal.getAnimalName());

        return medicalRecordRepository.save(record);
    }
}