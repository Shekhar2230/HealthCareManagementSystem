package com.example.project.healthCareManagement.controller;

import com.example.project.healthCareManagement.dto.CreateAppointmentRequestDto;
import com.example.project.healthCareManagement.entity.Appointment;
import com.example.project.healthCareManagement.entity.Patient;
import com.example.project.healthCareManagement.service.AppointmentService;
import com.example.project.healthCareManagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final AppointmentService appointmentService;

    @PostMapping("/appointments")
    public ResponseEntity<Appointment> createNewAppointment(
            @RequestBody CreateAppointmentRequestDto createAppointmentRequestDto
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        appointmentService.createNewAppointment(
                                createAppointmentRequestDto
                        )
                );
    }

    @GetMapping("/profile")
    public ResponseEntity<Patient> getPatientProfile() {

        Long patientId = 4L;

        return ResponseEntity.ok(
                patientService.getPatientById(patientId)
        );
    }
}