package com.producer.KafkaProducer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.producer.KafkaProducer.dto.Payment;

import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/api")
public class ProducerController {
	
	public static final String PAYMENT_TOPIC = "payment-topic";
	private final KafkaTemplate<String, String> kafkaTemplate;
	private final ObjectMapper objectMapper;
	
	public ProducerController(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
		super();
		this.kafkaTemplate = kafkaTemplate;
		this.objectMapper = objectMapper;
	}


	@PostMapping("/publish")
	public ResponseEntity<String> publishMessage(@RequestBody Payment payment) {
		String paymentString = objectMapper.writeValueAsString(payment);
		System.out.println("====================");
		System.out.println(payment.getPayerName());
		System.out.println(paymentString);
		System.out.println("====================");
		kafkaTemplate.send(PAYMENT_TOPIC, paymentString);
		return ResponseEntity.ok("Message sent to Kafka Topic:" + PAYMENT_TOPIC);
	}
}
