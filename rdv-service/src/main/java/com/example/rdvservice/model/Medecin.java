package com.example.rdvservice.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Medecin {
    private int id;
    private String nom;
    private String prenom;
    private String specialite;
    private String adresse;
}