package com.kafka.producer.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.kafka.producer.model.Persona;

@Service
public class KafkaMessageProducerService {

    private final KafkaTemplate<String, Persona> kafkaTemplate;

    @Value("${test.topic}")
    private String topic;

    public KafkaMessageProducerService(KafkaTemplate<String, Persona> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(Persona persona) {
    	kafkaTemplate.send(topic, persona)
    	.thenAccept(result -> {
    		System.out.println("Mensaje enviado correctamente a la partición " +
    				result.getRecordMetadata().partition() +
    				" con offset " + result.getRecordMetadata().offset());
    	})
    	.exceptionally(ex -> {
    		System.err.println("Error enviando mensaje: " + ex.getMessage());
    		return null;
    	});
    }
}