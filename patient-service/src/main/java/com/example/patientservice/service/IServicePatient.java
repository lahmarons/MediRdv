package com.example.patientservice.service;

import com.example.patientservice.dto.PatientDTO;
import com.example.patientservice.dto.PatientPageDTO;

import java.util.List;
import java.util.Optional;

public interface IServicePatient {
    PatientDTO addPatient(PatientDTO dto);
    PatientPageDTO getAllPatients(int page, int size);
    PatientDTO getPatientById(int id);
    Optional<PatientDTO> getPatientByTel(Integer tel);
    PatientDTO addMaladieToPatient(int patientId, int maladieId);
    List<PatientDTO> getPatientsByMaladieNom(String nomMaladie);
}

