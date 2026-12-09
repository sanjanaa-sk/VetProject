package com.vethospital.backend.service;

import com.vethospital.backend.entity.AnimalOwner;
import com.vethospital.backend.repository.AnimalOwnerRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;
import java.util.Optional;

@Service
public class AnimalOwnerService {

    private final AnimalOwnerRepository ownerRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public AnimalOwnerService(AnimalOwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    public List<AnimalOwner> getAllOwners() {
        return ownerRepository.findAll();
    }

    public AnimalOwner saveOwner(AnimalOwner owner) {

        String encodedPassword =
                passwordEncoder.encode(owner.getPasswordHash());

        owner.setPasswordHash(encodedPassword);

        return ownerRepository.save(owner);
    }

    public boolean verifyOwnerLogin(String email, String password) {

        Optional<AnimalOwner> owner =
                ownerRepository.findByEmail(email);

        if (owner.isEmpty()) {
            return false;
        }

        return passwordEncoder.matches(
                password,
                owner.get().getPasswordHash()
        );
    }
    public AnimalOwner getOwnerById(Long ownerId) {
    return ownerRepository.findById(ownerId)
            .orElseThrow(() ->
                    new RuntimeException("Animal owner not found"));
}

public AnimalOwner updateOwnerProfile(
        Long ownerId,
        String ownerName,
        String email,
        String phone,
        String address) {

    AnimalOwner owner = getOwnerById(ownerId);

    owner.setOwnerName(ownerName);
    owner.setEmail(email);
    owner.setPhone(phone);
    owner.setAddress(address);

    return ownerRepository.save(owner);
}
}