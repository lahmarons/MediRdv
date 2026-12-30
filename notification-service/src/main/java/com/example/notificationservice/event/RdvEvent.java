package com.example.notificationservice.event;

import lombok.*;

/**
 * Même structure que RdvEvent de rdv-service : c'est le message reçu.
 */
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RdvEvent {
    private int id;
    private int patientId;
    private int medecinId;
    private String date;
    private String heure;
}
