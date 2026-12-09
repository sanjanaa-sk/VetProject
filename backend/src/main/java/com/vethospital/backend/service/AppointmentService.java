package com.vethospital.backend.service;

import com.vethospital.backend.entity.AnimalOwner;
import com.vethospital.backend.entity.Appointment;
import com.vethospital.backend.repository.AnimalOwnerRepository;
import com.vethospital.backend.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AnimalOwnerRepository animalOwnerRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            AnimalOwnerRepository animalOwnerRepository) {
        this.appointmentRepository = appointmentRepository;
        this.animalOwnerRepository = animalOwnerRepository;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment saveAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsByOwner(Long ownerId) {
        return appointmentRepository.findByAnimalOwner_Id(ownerId);
    }

    public Appointment saveAppointmentForOwner(
            Long ownerId, Appointment appointment) {
        AnimalOwner owner = animalOwnerRepository.findById(ownerId)
                .orElseThrow(() ->
                        new RuntimeException("Animal owner not found"));

        appointment.setAnimalOwner(owner);
        return appointmentRepository.save(appointment);
    }
}