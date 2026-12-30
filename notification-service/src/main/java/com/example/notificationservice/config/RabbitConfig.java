package com.example.notificationservice.config;

import com.example.notificationservice.event.RdvEvent;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class RabbitConfig {

    public static final String RDVS_EXCHANGE = "rdvs.exchange";
    public static final String RDV_CREATED_QUEUE = "rdv.created.notification.queue";
    public static final String ROUTING_KEY_RDV_CREATED = "rdv.created";

    // 1. L'exchange (de type topic) qui reçoit les messages de rdv-service
    @Bean
    public TopicExchange rdvsExchange() {
        return new TopicExchange(RDVS_EXCHANGE);
    }

    // 2. La file d'attente durable (elle survit à un redémarrage de RabbitMQ)
    @Bean
    public Queue rdvCreatedQueue() {
        return QueueBuilder.durable(RDV_CREATED_QUEUE).build();
    }

    // 3. Le binding : les messages avec la clé "rdv.created" vont dans la queue
    @Bean
    public Binding rdvCreatedBinding(Queue rdvCreatedQueue, TopicExchange rdvsExchange) {
        return BindingBuilder.bind(rdvCreatedQueue).to(rdvsExchange).with(ROUTING_KEY_RDV_CREATED);
    }

    // 4. Conversion JSON -> RdvEvent.
    // rdv-service envoie le type "com.example.rdvservice.event.RdvEvent" dans l'en-tête du message :
    // on le fait correspondre à la classe RdvEvent locale de notification-service.
    @Bean
    public MessageConverter jsonMessageConverter() {
        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
        DefaultClassMapper classMapper = new DefaultClassMapper();
        classMapper.setTrustedPackages("com.example.rdvservice.event");
        classMapper.setIdClassMapping(
                Map.of("com.example.rdvservice.event.RdvEvent", RdvEvent.class)
        );
        converter.setClassMapper(classMapper);
        return converter;
    }
}
