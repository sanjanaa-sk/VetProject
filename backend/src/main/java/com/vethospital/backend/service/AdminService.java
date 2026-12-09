package com.vethospital.backend.service;

import com.vethospital.backend.entity.Admin;
import com.vethospital.backend.repository.AdminRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public Admin setupFirstAdmin(String email, String password) {
        if (adminRepository.count() > 0) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Admin account is already configured");
        }

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email and password are required");
        }

        Admin admin = new Admin();
        admin.setEmail(email.trim());
        admin.setPasswordHash(passwordEncoder.encode(password));

        return adminRepository.save(admin);
    }

    public boolean verifyLogin(String email, String password) {
        if (email == null || password == null) {
            return false;
        }

        return adminRepository.findByEmail(email.trim())
                .map(admin -> passwordEncoder.matches(
                        password, admin.getPasswordHash()))
                .orElse(false);
    }
}