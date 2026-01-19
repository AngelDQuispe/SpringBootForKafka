package com.kafka.producer.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.kafka.producer.model.Persona;
import com.kafka.producer.service.KafkaMessageProducerService;

@RestController
public class TestController {

    private final KafkaMessageProducerService service;

    public TestController(KafkaMessageProducerService service) {
        this.service = service;
    }

    @PostMapping("/send")
    public ResponseEntity<?> sendMessage(@RequestBody Persona persona){
        service.sendMessage(persona);
        return ResponseEntity.status(HttpStatus.CREATED).body("Mensaje enviado");
    }
}