package com.example.rdvservice.repositories;

import com.example.rdvservice.entity.Rdv;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RdvRepository extends JpaRepository<Rdv, Integer> {
}