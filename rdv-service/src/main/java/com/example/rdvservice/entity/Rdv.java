package com.example.rdvservice.entity;

import com.example.rdvservice.model.Medecin;
import com.example.rdvservice.model.Patient;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Rdv {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String date;
    private String heure;
    private int patientId;
    private int medecinId;
    @Transient
    private Patient patient;

    @Transient
    private Medecin medecin;
}