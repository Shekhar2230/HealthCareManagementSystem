package com.example.project.healthCareManagement.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private LocalDateTime appointmentTime;

    @Column(length=500)
    private String reason;

        @ManyToOne
        @JoinColumn(name = "patient_id")
        @JsonBackReference
        private Patient patient;

        @ManyToOne
        @JoinColumn(name = "doctor_id")
        @JsonBackReference
        private Doctor doctor;

}
