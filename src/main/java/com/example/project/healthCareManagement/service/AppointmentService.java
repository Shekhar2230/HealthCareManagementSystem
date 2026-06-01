package com.example.project.healthCareManagement.service;

import com.example.project.healthCareManagement.dto.CreateAppointmentRequestDto;
import com.example.project.healthCareManagement.entity.Appointment;
import com.example.project.healthCareManagement.entity.Doctor;
import com.example.project.healthCareManagement.entity.Patient;
import com.example.project.healthCareManagement.repository.AppointmentRepository;
import com.example.project.healthCareManagement.repository.DoctorRepository;
import com.example.project.healthCareManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createNewAppointment(
            CreateAppointmentRequestDto requestDto
    ) {

        Doctor doctor = doctorRepository
                .findById(requestDto.getDoctorId())
                .orElseThrow();

        Patient patient = patientRepository
                .findById(requestDto.getPatientId())
                .orElseThrow();

        Appointment appointment = new Appointment();

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentTime(
                requestDto.getAppointmentTime()
        );

        // Only if Appointment entity has reason field
        appointment.setReason(
                requestDto.getReason()
        );

        patient.getAppointments().add(appointment);
        doctor.getAppointments().add(appointment);

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(
            Long appointmentId,
            Long doctorId
    ) {

        Appointment appointment = appointmentRepository
                .findById(appointmentId)
                .orElseThrow();

        Doctor doctor = doctorRepository
                .findById(doctorId)
                .orElseThrow();

        appointment.setDoctor(doctor);

        doctor.getAppointments().add(appointment);

        return appointment;
    }

    public List<Appointment> getAllAppointmentsOfDoctor(
            Long doctorId
    ) {

        Doctor doctor = doctorRepository
                .findById(doctorId)
                .orElseThrow();

        return doctor.getAppointments();
    }
}