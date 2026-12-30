package com.example.rdvservice.services;

import com.example.rdvservice.entity.Rdv;

import java.util.List;

public interface IServiceRdv {

    Rdv getRdvById(int id);
    Rdv addRdv(Rdv rdv);
    List<Rdv> allRdv();

}