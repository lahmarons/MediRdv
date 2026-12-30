package com.example.patientservice.mapper;

import com.example.patientservice.dto.PatientDTO;
import com.example.patientservice.entity.Maladie;
import com.example.patientservice.entity.Patient;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PatientMapper {

    public Patient toEntity(PatientDTO dto) {
        if (dto == null) {
            return null;
        }

        Patient patient = new Patient();
        patient.setId(dto.getId());
        patient.setNom(dto.getNom());
        patient.setPrenom(dto.getPrenom());
        patient.setAge(dto.getAge());
        patient.setTel(dto.getTel());
        patient.setMaladies(new ArrayList<>());
        return patient;
    }

    public PatientDTO toDTO(Patient patient) {
        if (patient == null) {
            return null;
        }

        PatientDTO dto = new PatientDTO();
        dto.setId(patient.getId());
        dto.setNom(patient.getNom());
        dto.setPrenom(patient.getPrenom());
        dto.setAge(patient.getAge());
        dto.setTel(patient.getTel());
        dto.setMaladies(patient.getMaladies() == null ? new ArrayList<>() :
                patient.getMaladies().stream().map(Maladie::getNom).collect(Collectors.toList()));

        return dto;
    }

    public List<PatientDTO> toDTOList(List<Patient> patients) {
        if (patients == null) {
            return List.of();
        }

        return patients.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
