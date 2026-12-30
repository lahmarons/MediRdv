package com.example.patientservice.service;

import com.example.patientservice.dto.PatientDTO;
import com.example.patientservice.dto.PatientPageDTO;
import com.example.patientservice.entity.Maladie;
import com.example.patientservice.entity.Patient;
import com.example.patientservice.mapper.PatientMapper;
import com.example.patientservice.repository.MaladieRepository;
import com.example.patientservice.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ServicePatient implements IServicePatient {

    private final PatientRepository patientRepository;
    private final MaladieRepository maladieRepository;
    private final PatientMapper patientMapper;

    @Override
    public PatientDTO addPatient(PatientDTO dto) {
        if (dto.getNom() == null || dto.getNom().isBlank()) throw new IllegalArgumentException("Le nom est obligatoire");
        if (dto.getPrenom() == null || dto.getPrenom().isBlank()) throw new IllegalArgumentException("Le prénom est obligatoire");
        Patient patient = patientMapper.toEntity(dto);
        return patientMapper.toDTO(patientRepository.save(patient));
    }

    @Override
    public PatientPageDTO getAllPatients(int page, int size) {
        if (page < 0) page = 0;
        if (size < 1) size = 5;
        Page<Patient> result = patientRepository.findAll(PageRequest.of(page, size));
        return new PatientPageDTO(patientMapper.toDTOList(result.getContent()), result.getNumber(),
                result.getSize(), result.getTotalElements(), result.getTotalPages());
    }

    @Override
    public PatientDTO getPatientById(int id) {
        return patientRepository.findById(id).map(patientMapper::toDTO).orElse(null);
    }

    @Override
    public Optional<PatientDTO> getPatientByTel(Integer tel) {
        return patientRepository.findByTel(tel).map(patientMapper::toDTO);
    }

    @Override
    public PatientDTO addMaladieToPatient(int patientId, int maladieId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new IllegalArgumentException("Patient introuvable"));
        Maladie maladie = maladieRepository.findById(maladieId).orElseThrow(() -> new IllegalArgumentException("Maladie introuvable"));
        if (patient.getMaladies() == null) patient.setMaladies(new ArrayList<>());
        if (!patient.getMaladies().contains(maladie)) patient.getMaladies().add(maladie);
        return patientMapper.toDTO(patientRepository.save(patient));
    }

    @Override
    public List<PatientDTO> getPatientsByMaladieNom(String nomMaladie) {
        List<PatientDTO> result = new ArrayList<>();
        for (Patient patient : patientRepository.findAll()) {
            if (patient.getMaladies() != null && patient.getMaladies().stream()
                    .anyMatch(m -> nomMaladie.equalsIgnoreCase(m.getNom()))) {
                result.add(patientMapper.toDTO(patient));
            }
        }
        return result;
    }
}
