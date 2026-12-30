package com.example.medecinservice.service;

import com.example.medecinservice.entity.Medecin;
import java.util.List;

public interface IServiceMedecin {

    Medecin addMedecin(Medecin medecin);

    List<Medecin> getAllMedecins();

    Medecin getMedecinById(int id);
}