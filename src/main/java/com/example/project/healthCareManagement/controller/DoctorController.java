package com.example.project.healthCareManagement.controller;

import com.example.project.healthCareManagement.entity.Appointment;
import com.example.project.healthCareManagement.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final AppointmentService appointmentService;

    @GetMapping("/appointments")
    public ResponseEntity<List<Appointment>> getAllAppointmentsOfDoctors() {

        return ResponseEntity.ok(
                appointmentService.getAllAppointmentsOfDoctor(1L)
        );
    }
}