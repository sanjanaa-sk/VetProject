package com.vethospital.backend.controller;

import com.vethospital.backend.entity.AnimalOwner;
import com.vethospital.backend.repository.AnimalOwnerRepository;
import com.vethospital.backend.service.AnimalOwnerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/owners")
public class AnimalOwnerController {

    private final AnimalOwnerService animalOwnerService;
    private final AnimalOwnerRepository animalOwnerRepository;

    public AnimalOwnerController(
            AnimalOwnerService animalOwnerService,
            AnimalOwnerRepository animalOwnerRepository) {
        this.animalOwnerService = animalOwnerService;
        this.animalOwnerRepository = animalOwnerRepository;
    }

    @GetMapping
    public List<Map<String, Object>> getAllOwners() {
        return animalOwnerService.getAllOwners()
                .stream()
                .map(this::toOwnerDetails)
                .toList();
    }

    @PostMapping
    public Map<String, Object> saveOwner(@RequestBody AnimalOwner owner) {
        AnimalOwner savedOwner = animalOwnerService.saveOwner(owner);
        return toOwnerDetails(savedOwner);
    }

    @PostMapping("/login")
    public Map<String, Object> loginOwner(
            @RequestBody Map<String, String> loginData,
            HttpSession session) {

        String email = loginData.get("email");
        String password = loginData.get("password");

        boolean loginSuccess =
                animalOwnerService.verifyOwnerLogin(email, password);

        Map<String, Object> response = new HashMap<>();
        response.put("success", loginSuccess);

        if (loginSuccess) {
            AnimalOwner owner = animalOwnerRepository.findByEmail(email)
                    .orElseThrow(() ->
                            new RuntimeException("Animal owner not found"));

            response.put("message", "Login successful!");
            response.put("ownerId", owner.getId());
            session.setAttribute("userRole", "OWNER");
            session.setAttribute("ownerId", owner.getId());
        } else {
            response.put("message", "Invalid email or password.");
        }

        return response;
    }

    @GetMapping("/{ownerId}")
    public Map<String, Object> getOwnerProfile(
            @PathVariable Long ownerId) {
        return toOwnerDetails(animalOwnerService.getOwnerById(ownerId));
    }

    @PutMapping("/{ownerId}")
    public Map<String, Object> updateOwnerProfile(
            @PathVariable Long ownerId,
            @RequestBody Map<String, String> profileData) {

        AnimalOwner owner = animalOwnerService.updateOwnerProfile(
                ownerId,
                profileData.get("ownerName"),
                profileData.get("email"),
                profileData.get("phone"),
                profileData.get("address")
        );

        return toOwnerDetails(owner);
    }

    private Map<String, Object> toOwnerDetails(AnimalOwner owner) {
        Map<String, Object> details = new HashMap<>();
        details.put("id", owner.getId());
        details.put("ownerName", owner.getOwnerName());
        details.put("email", owner.getEmail());
        details.put("phone", owner.getPhone());
        details.put("address", owner.getAddress());
        return details;
    }
}
