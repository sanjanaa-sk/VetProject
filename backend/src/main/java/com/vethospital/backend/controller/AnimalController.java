package com.vethospital.backend.controller;

import com.vethospital.backend.entity.Animal;
import com.vethospital.backend.service.AnimalService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/animals")
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping
    public List<Map<String, Object>> getAllAnimals() {
        List<Map<String, Object>> result = new ArrayList<>();

        for (Animal animal : animalService.getAllAnimals()) {
            Map<String, Object> item = new HashMap<>();

            item.put("id", animal.getId());
            item.put("animalName", animal.getAnimalName());
            item.put("species", animal.getSpecies());
            item.put("breed", animal.getBreed());
            item.put("age", animal.getAge());
            item.put("gender", animal.getGender());

            String ownerName = animal.getAnimalOwner() == null
                    ? ""
                    : animal.getAnimalOwner().getOwnerName();

            item.put("ownerName", ownerName);
            result.add(item);
        }

        return result;
    }

    @GetMapping("/owner/{ownerId}")
    public List<Animal> getAnimalsByOwner(@PathVariable Long ownerId) {
        return animalService.getAnimalsByOwner(ownerId);
    }

    @PostMapping("/owner/{ownerId}")
    public Animal saveAnimalForOwner(
            @PathVariable Long ownerId,
            @RequestBody Animal animal) {
        return animalService.saveAnimalForOwner(ownerId, animal);
    }
}