package com.example.project.healthCareManagement.repository;

import com.example.project.healthCareManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}