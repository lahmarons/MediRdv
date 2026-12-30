package com.example.rdvservice.event;

import lombok.*;

/**
 * Structure du message envoyé à RabbitMQ lorsqu'un nouveau RDV est créé.
 * date et heure sont des String, comme dans l'entité Rdv.
 */
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RdvEvent {
    private int id;
    private int patientId;
    private int medecinId;
    private String date;
    private String heure;
}
