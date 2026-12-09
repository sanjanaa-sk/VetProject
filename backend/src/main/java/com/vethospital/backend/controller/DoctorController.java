package com.vethospital.backend.controller;

import com.vethospital.backend.entity.Doctor;
import com.vethospital.backend.repository.DoctorRepository;
import com.vethospital.backend.service.DoctorService;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;
    private final DoctorRepository doctorRepository;

    public DoctorController(
            DoctorService doctorService,
            DoctorRepository doctorRepository) {
        this.doctorService = doctorService;
        this.doctorRepository = doctorRepository;
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        return doctorService.getDoctorById(id);
    }

    @PostMapping
    public Doctor saveDoctor(@RequestBody Doctor doctor) {
        return doctorService.saveDoctor(doctor);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor doctor) {
        return doctorService.updateDoctor(id, doctor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    public Map<String, Object> loginDoctor(
            @RequestBody Map<String, String> loginData,
            HttpSession session) {

        String email = loginData.get("email");
        String password = loginData.get("password");

        boolean success =
                doctorService.verifyDoctorLogin(email, password);

        Map<String, Object> response = new HashMap<>();
        response.put("success", success);

        if (success) {
            Doctor doctor = doctorRepository.findByEmail(email)
                    .orElseThrow(() ->
                            new RuntimeException("Doctor not found"));

            response.put("message", "Login successful!");
            response.put("doctorId", doctor.getId());
            session.setAttribute("userRole", "DOCTOR");
            session.setAttribute("doctorId", doctor.getId());
        } else {
            response.put("message", "Invalid email or password.");
        }

        return response;
    }
}
