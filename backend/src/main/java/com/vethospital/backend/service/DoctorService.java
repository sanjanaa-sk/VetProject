package com.vethospital.backend.service;

import com.vethospital.backend.entity.Doctor;
import com.vethospital.backend.repository.DoctorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Doctor not found"));
    }

    public Doctor saveDoctor(Doctor doctor) {
        String password = doctor.getPasswordHash();

        if (password != null && !password.isBlank()) {
            doctor.setPasswordHash(passwordEncoder.encode(password));
        }

        return doctorRepository.save(doctor);
    }

    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        Doctor doctor = getDoctorById(id);

        doctor.setDoctorName(updatedDoctor.getDoctorName());
        doctor.setEmail(updatedDoctor.getEmail());
        doctor.setPhone(updatedDoctor.getPhone());
        doctor.setSpecialization(updatedDoctor.getSpecialization());
        doctor.setQualification(updatedDoctor.getQualification());
        doctor.setExperience(updatedDoctor.getExperience());
        doctor.setAddress(updatedDoctor.getAddress());

        String newPassword = updatedDoctor.getPasswordHash();
        if (newPassword != null && !newPassword.isBlank()) {
            doctor.setPasswordHash(passwordEncoder.encode(newPassword));
        }

        return doctorRepository.save(doctor);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = getDoctorById(id);
        doctorRepository.delete(doctor);
    }

    public boolean verifyDoctorLogin(String email, String password) {
        Optional<Doctor> result = doctorRepository.findByEmail(email);

        if (result.isEmpty()) {
            return false;
        }

        Doctor doctor = result.get();
        String storedPassword = doctor.getPasswordHash();

        if (storedPassword == null || password == null) {
            return false;
        }

        if (storedPassword.startsWith("$2a$")
                || storedPassword.startsWith("$2b$")
                || storedPassword.startsWith("$2y$")) {
            return passwordEncoder.matches(password, storedPassword);
        }

        // பழைய plain-text password சரியாக இருந்தால், அதை hash செய்து சேமிக்கும்.
        if (password.equals(storedPassword)) {
            doctor.setPasswordHash(passwordEncoder.encode(password));
            doctorRepository.save(doctor);
            return true;
        }

        return false;
    }
}