package com.kafka.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootProducerApplication {
	
	@Value("${test.topic}")
	private String topic;

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProducerApplication.class, args);
	}
}
