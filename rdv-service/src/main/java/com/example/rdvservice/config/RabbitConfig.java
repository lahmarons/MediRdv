package com.example.rdvservice.config;

import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String RDVS_EXCHANGE = "rdvs.exchange";
    public static final String ROUTING_KEY_RDV_CREATED = "rdv.created";

    // Convertit l'objet RdvEvent en JSON avant l'envoi
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter("com.example.rdvservice.event");
    }
}
