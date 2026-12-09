package com.vethospital.backend.service;

import com.vethospital.backend.entity.Vaccination;
import com.vethospital.backend.repository.VaccinationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VaccinationService {

    private final VaccinationRepository vaccinationRepository;

    public VaccinationService(VaccinationRepository vaccinationRepository) {
        this.vaccinationRepository = vaccinationRepository;
    }

    public List<Vaccination> getAllVaccinations() {
        return vaccinationRepository.findAll();
    }

    public Vaccination saveVaccination(Vaccination vaccination) {
        return vaccinationRepository.save(vaccination);
    }
}