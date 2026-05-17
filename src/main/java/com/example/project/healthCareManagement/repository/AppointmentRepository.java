package com.example.project.healthCareManagement.repository;

import com.example.project.healthCareManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}