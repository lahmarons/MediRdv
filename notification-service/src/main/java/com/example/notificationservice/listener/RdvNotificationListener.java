package com.example.notificationservice.listener;

import com.example.notificationservice.config.RabbitConfig;
import com.example.notificationservice.event.RdvEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RdvNotificationListener {

    @RabbitListener(queues = RabbitConfig.RDV_CREATED_QUEUE)
    public void handleRdvCreated(RdvEvent rdvEvent) {
        System.out.println("Nouveau rendez-vous reçu !");
        System.out.println("ID : " + rdvEvent.getId());
        System.out.println("Patient : " + rdvEvent.getPatientId());
        System.out.println("Médecin : " + rdvEvent.getMedecinId());
        System.out.println("Date : " + rdvEvent.getDate() + " " + rdvEvent.getHeure());
    }
}
