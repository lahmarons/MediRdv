package com.example.rdvservice.services;

import com.example.rdvservice.config.RabbitConfig;
import com.example.rdvservice.entity.Rdv;
import com.example.rdvservice.event.RdvEvent;
import com.example.rdvservice.repositories.RdvRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceRdv implements IServiceRdv {

    private final RdvRepository rdvRepository;
    private final RabbitTemplate rabbitTemplate;

    public ServiceRdv(RdvRepository rdvRepository, RabbitTemplate rabbitTemplate) {
        this.rdvRepository = rdvRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public Rdv getRdvById(int id) {
        return rdvRepository.findById(id).orElse(null);
    }

    @Override
    public Rdv addRdv(Rdv rdv) {
        Rdv rdv3 = rdvRepository.save(rdv);

        // Création du message à partir du RDV sauvegardé (qui contient l'id généré)
        RdvEvent rdvEvent = new RdvEvent(
                rdv3.getId(),
                rdv3.getPatientId(),
                rdv3.getMedecinId(),
                rdv3.getDate(),
                rdv3.getHeure());

        // Publication asynchrone vers l'exchange avec la clé de routage
        rabbitTemplate.convertAndSend(
                RabbitConfig.RDVS_EXCHANGE,
                RabbitConfig.ROUTING_KEY_RDV_CREATED,
                rdvEvent);

        return rdv3;
    }

    @Override
    public List<Rdv> allRdv() {
        return rdvRepository.findAll();
    }
}
