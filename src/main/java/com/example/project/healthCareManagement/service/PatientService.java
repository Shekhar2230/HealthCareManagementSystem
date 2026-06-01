package com.example.project.healthCareManagement.service;

import com.example.project.healthCareManagement.entity.Patient;
import com.example.project.healthCareManagement.repository.PatientRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    //private final EntityManager entityManager;

    public Page<Patient> getAllPatients(int pageNumber, int pageSize){

        return patientRepository.findAll(
                PageRequest.of(pageNumber, pageSize)
        );
    }

    @Transactional
    public Patient getPatientById(Long id){

        Patient p1 = patientRepository.findById(id).orElseThrow();

        Patient p2 = patientRepository.findById(id).orElseThrow();

        System.out.println(p1 == p2);

        p1.setName("Yoyo");

        //patientRepository.save(p1);

        return p1;
    }
}
