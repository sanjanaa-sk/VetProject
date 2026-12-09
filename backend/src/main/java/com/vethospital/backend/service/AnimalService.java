package com.vethospital.backend.service;

import com.vethospital.backend.entity.Animal;
import com.vethospital.backend.entity.AnimalOwner;
import com.vethospital.backend.repository.AnimalOwnerRepository;
import com.vethospital.backend.repository.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    private final AnimalRepository animalRepository;
    private final AnimalOwnerRepository animalOwnerRepository;

    public AnimalService(
            AnimalRepository animalRepository,
            AnimalOwnerRepository animalOwnerRepository) {
        this.animalRepository = animalRepository;
        this.animalOwnerRepository = animalOwnerRepository;
    }

    public List<Animal> getAllAnimals() {
        return animalRepository.findAll();
    }

    public Animal saveAnimal(Animal animal) {
        return animalRepository.save(animal);
    }

    public List<Animal> getAnimalsByOwner(Long ownerId) {
        return animalRepository.findByAnimalOwner_Id(ownerId);
    }

    public Animal saveAnimalForOwner(Long ownerId, Animal animal) {
        AnimalOwner owner = animalOwnerRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Animal owner not found"));

        animal.setAnimalOwner(owner);
        return animalRepository.save(animal);
    }
}