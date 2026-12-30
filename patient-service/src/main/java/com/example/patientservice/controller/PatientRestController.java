package com.example.patientservice.controller;

import com.example.patientservice.dto.PatientDTO;
import com.example.patientservice.dto.PatientPageDTO;
import com.example.patientservice.service.IServicePatient;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
@AllArgsConstructor
public class PatientRestController {

    private final IServicePatient iServicePatient;

    // GET : Liste paginée des patients
    // Exemple : /api/patient/all?page=0&size=5
    @GetMapping("/all")
    public PatientPageDTO getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return iServicePatient.getAllPatients(page, size);
    }

    // POST : Ajouter un patient
    @PostMapping("/add")
    public ResponseEntity<?> addPatient(@RequestBody PatientDTO dto) {
        try {
            PatientDTO saved = iServicePatient.addPatient(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Erreur : " + e.getMessage());
        }
    }

    // GET : Rechercher un patient par ID
    @GetMapping("/id/{id}")
    public ResponseEntity<?> getPatientById(@PathVariable int id) {
        PatientDTO patient = iServicePatient.getPatientById(id);

        if (patient != null) {
            return ResponseEntity.ok(patient);
        }

        return ResponseEntity.notFound().build();
    }

    // GET : Rechercher un patient par téléphone
    @ApiResponses({
            @ApiResponse(
                    responseCode = "302",
                    description = "Patient trouvé",
                    content = {}
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Patient introuvable",
                    content = {}
            )
    })
    @GetMapping("/tel/{tel}")
    public ResponseEntity<?> getPatientByTel(@PathVariable Integer tel) {
        var patient = iServicePatient.getPatientByTel(tel);

        if (patient.isPresent()) {
            return ResponseEntity.status(HttpStatus.FOUND)
                    .body(patient.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Aucun patient trouvé avec le numéro : " + tel);
    }

    // PUT : Ajouter une maladie à un patient
    // Exemple : /api/patient/addMaladie/1/2
    @PutMapping("/addMaladie/{patientId}/{maladieId}")
    public ResponseEntity<?> addMaladieToPatient(
            @PathVariable int patientId,
            @PathVariable int maladieId) {
        try {
            return ResponseEntity.ok(iServicePatient.addMaladieToPatient(patientId, maladieId));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur : " + e.getMessage());
        }
    }

    // GET : Récupérer les patients ayant une maladie donnée
    // Exemple : /api/patient/maladie/Diabete
    @GetMapping("/maladie/{nomMaladie}")
    public ResponseEntity<?> getPatientsByMaladieNom(
            @PathVariable String nomMaladie) {
        List<PatientDTO> patients = iServicePatient.getPatientsByMaladieNom(nomMaladie);
        return patients.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(patients);
    }
}
