package com.example.patientservice.repository;

import com.example.patientservice.entity.Maladie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaladieRepository extends JpaRepository<Maladie, Integer> {
}

