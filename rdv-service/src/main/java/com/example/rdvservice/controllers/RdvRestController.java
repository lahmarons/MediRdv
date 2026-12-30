package com.example.rdvservice.controllers;

import com.example.rdvservice.entity.Rdv;
import com.example.rdvservice.services.IServiceRdv;
import com.example.rdvservice.clients.PatientRestClient;
import com.example.rdvservice.clients.MedecinRestClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rdv")
public class RdvRestController {

    private final IServiceRdv serviceRdv;
    private final PatientRestClient patientRestClient;
    private final MedecinRestClient medecinRestClient;

    public RdvRestController(
            IServiceRdv serviceRdv,
            PatientRestClient patientRestClient,
            MedecinRestClient medecinRestClient) {
        this.serviceRdv = serviceRdv;
        this.patientRestClient = patientRestClient;
        this.medecinRestClient = medecinRestClient;
    }

    @GetMapping("/all")
    public List<Rdv> allRdv() {
        List<Rdv> rdvs = serviceRdv.allRdv();

        for (Rdv rdv : rdvs) {
            rdv.setPatient(patientRestClient.getPatientById(rdv.getPatientId()));
            rdv.setMedecin(medecinRestClient.getMedecinById(rdv.getMedecinId()));
        }

        return rdvs;
    }

    @PostMapping("/add")
    public Rdv addRdv(@RequestBody Rdv rdv) {
        return serviceRdv.addRdv(rdv);
    }

    @GetMapping("/{id}")
    public Rdv getRdvById(@PathVariable int id) {
        Rdv rdv = serviceRdv.getRdvById(id);

        if (rdv != null) {
            rdv.setPatient(patientRestClient.getPatientById(rdv.getPatientId()));
            rdv.setMedecin(medecinRestClient.getMedecinById(rdv.getMedecinId()));
        }

        return rdv;
    }
}