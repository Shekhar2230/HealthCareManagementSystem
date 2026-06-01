package com.example.project.healthCareManagement.service;

import com.example.project.healthCareManagement.dto.DoctorResponseDto;
import com.example.project.healthCareManagement.entity.Doctor;
import com.example.project.healthCareManagement.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public List<DoctorResponseDto> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    private DoctorResponseDto convertToDto(Doctor doctor) {

        return new DoctorResponseDto(
                doctor.getId(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getEmail()
        );
    }
}