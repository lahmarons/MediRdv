package com.example.medecinservice.controller;

import com.example.medecinservice.entity.Medecin;
import com.example.medecinservice.service.IServiceMedecin;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/medecin")
@AllArgsConstructor
public class MedecinRestController {

    private final IServiceMedecin iServiceMedecin;

    // GET http://localhost:8082/api/medecin/all
    @GetMapping("/all")
    public List<Medecin> getAllMedecins() {
        return iServiceMedecin.getAllMedecins();
    }
    @GetMapping("/id/{id}")
    public ResponseEntity<?> getMedecinById(@PathVariable int id) {
        Medecin medecin = iServiceMedecin.getMedecinById(id);

        if (medecin != null) {
            return ResponseEntity.ok(medecin);
        }

        return ResponseEntity.notFound().build();
    }

    // POST http://localhost:8082/api/medecin/add
    @PostMapping("/add")
    public ResponseEntity<?> addMedecin(@RequestBody Medecin medecin) {
        try {
            // Validation des champs obligatoires
            if (medecin == null || medecin.getNom() == null || medecin.getNom().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Le nom est obligatoire");
            }
            if (medecin.getPrenom() == null || medecin.getPrenom().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Le prénom est obligatoire");
            }
            if (medecin.getSpecialite() == null || medecin.getSpecialite().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La spécialité est obligatoire");
            }
            if (medecin.getAdresse() == null || medecin.getAdresse().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("L'adresse est obligatoire");
            }

            Medecin saved = iServiceMedecin.addMedecin(medecin);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }
}