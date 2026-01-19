package com.kafka.consumer.listener;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.listener.AcknowledgingMessageListener;
import org.springframework.kafka.support.Acknowledgment;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kafka.consumer.model.Persona;

@Configuration
public class KafkaConsumerListener implements AcknowledgingMessageListener<String, String>{
	
    private Logger LOGGER = LoggerFactory.getLogger(KafkaConsumerListener.class);

    @Override
    @KafkaListener(topics = "${test.topic}", groupId = "my-group-id")
    public void onMessage(ConsumerRecord<String, String> consumerRecord, Acknowledgment acknowledgment) {
    	String json = consumerRecord.value();

        ObjectMapper mapper = new ObjectMapper();
        try {
            Persona persona = mapper.readValue(json, Persona.class);
            System.out.println("Recibido: " + persona);
        } catch (Exception e) {
        	LOGGER.error(e.getMessage());
        }

        acknowledgment.acknowledge();
    }
}