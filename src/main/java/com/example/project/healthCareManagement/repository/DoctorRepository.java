package com.example.project.healthCareManagement.repository;

import com.example.project.healthCareManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}