package com.vethospital.backend.controller;

import com.vethospital.backend.entity.Appointment;
import com.vethospital.backend.repository.AppointmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentCrudController {

    private final AppointmentRepository appointmentRepository;

    public AppointmentCrudController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @PutMapping("/{id}")
    public Appointment updateAppointment(
            @PathVariable Long id,
            @RequestBody Appointment updatedAppointment) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Appointment not found"));

        appointment.setAnimalName(updatedAppointment.getAnimalName());
        appointment.setOwnerName(updatedAppointment.getOwnerName());
        appointment.setDoctorName(updatedAppointment.getDoctorName());
        appointment.setAppointmentDate(updatedAppointment.getAppointmentDate());
        appointment.setReason(updatedAppointment.getReason());
        appointment.setStatus(updatedAppointment.getStatus());

        return appointmentRepository.save(appointment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        if (!appointmentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        appointmentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}