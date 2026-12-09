package com.vethospital.backend.controller;

import com.vethospital.backend.entity.Animal;
import com.vethospital.backend.repository.AnimalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/animals")
public class AnimalCrudController {

    private final AnimalRepository animalRepository;

    public AnimalCrudController(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    @PutMapping("/{id}")
    public Animal updateAnimal(
            @PathVariable Long id,
            @RequestBody Animal updatedAnimal) {

        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Animal not found"));

        animal.setAnimalName(updatedAnimal.getAnimalName());
        animal.setSpecies(updatedAnimal.getSpecies());
        animal.setBreed(updatedAnimal.getBreed());
        animal.setAge(updatedAnimal.getAge());
        animal.setGender(updatedAnimal.getGender());

        return animalRepository.save(animal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnimal(@PathVariable Long id) {
        if (!animalRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        animalRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}