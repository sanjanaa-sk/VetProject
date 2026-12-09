package com.vethospital.backend.controller;

import com.vethospital.backend.entity.Vaccination;
import com.vethospital.backend.service.VaccinationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vaccinations")
public class VaccinationController {

    private final VaccinationService vaccinationService;

    public VaccinationController(VaccinationService vaccinationService) {
        this.vaccinationService = vaccinationService;
    }

    @GetMapping
    public List<Vaccination> getAllVaccinations() {
        return vaccinationService.getAllVaccinations();
    }

    @PostMapping
    public Vaccination saveVaccination(@RequestBody Vaccination vaccination) {
        return vaccinationService.saveVaccination(vaccination);
    }
}