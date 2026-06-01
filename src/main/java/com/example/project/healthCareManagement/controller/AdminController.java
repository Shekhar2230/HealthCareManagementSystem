package com.example.project.healthCareManagement.controller;

import com.example.project.healthCareManagement.entity.Patient;
import com.example.project.healthCareManagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

      private final PatientService patientService;

      @GetMapping("/patients")
      public ResponseEntity<Page<Patient>> getAllPatients(

              @RequestParam(value = "page", defaultValue = "0")
              Integer pageNumber,

              @RequestParam(value = "size", defaultValue = "10")
              Integer pageSize
      ) {

            return ResponseEntity.ok(
                    patientService.getAllPatients(
                            pageNumber,
                            pageSize
                    )
            );
      }
}