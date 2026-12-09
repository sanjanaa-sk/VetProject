package com.vethospital.backend.controller;

import com.vethospital.backend.entity.Appointment;
import com.vethospital.backend.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/owner/{ownerId}")
    public List<Appointment> getAppointmentsByOwner(
            @PathVariable Long ownerId) {
        return appointmentService.getAppointmentsByOwner(ownerId);
    }

    @PostMapping("/owner/{ownerId}")
    public Appointment saveAppointmentForOwner(
            @PathVariable Long ownerId,
            @RequestBody Appointment appointment) {
        return appointmentService.saveAppointmentForOwner(
                ownerId, appointment);
    }
}