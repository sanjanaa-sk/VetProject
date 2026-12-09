package com.vethospital.backend.controller;

import com.vethospital.backend.repository.AnimalOwnerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/owners")
public class OwnerDeleteController {

    private final AnimalOwnerRepository animalOwnerRepository;

    public OwnerDeleteController(AnimalOwnerRepository animalOwnerRepository) {
        this.animalOwnerRepository = animalOwnerRepository;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOwner(@PathVariable Long id) {
        if (!animalOwnerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        animalOwnerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}