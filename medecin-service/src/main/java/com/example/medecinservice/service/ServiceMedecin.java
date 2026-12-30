package com.example.medecinservice.service;

import com.example.medecinservice.entity.Medecin;
import com.example.medecinservice.repository.MedecinRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceMedecin implements IServiceMedecin {

    private final MedecinRepository medecinRepository;

    public ServiceMedecin(MedecinRepository medecinRepository) {
        this.medecinRepository = medecinRepository;
    }

    @Override
    public Medecin addMedecin(Medecin medecin) {
        return medecinRepository.save(medecin);
    }

    @Override
    public List<Medecin> getAllMedecins() {
        return medecinRepository.findAll();
    }
    @Override
    public Medecin getMedecinById(int id) {
        return medecinRepository.findById(id).orElse(null);
    }
}