package com.consumer.KafkaConsumer.consumer;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.producer.KafkaProducer.dto.Payment;

import tools.jackson.databind.ObjectMapper;

import java.util.function.Consumer;

@Component
public class KafkaConsumer {

	public static final String PAYMENT_TOPIC = "payment-topic";
	private final ObjectMapper objectMapper ;
	
	public KafkaConsumer(ObjectMapper objectMapper) {
		super();
		this.objectMapper = objectMapper;
	}

	@KafkaListener(topics = PAYMENT_TOPIC)
	public void consume(ConsumerRecord<String,String> record) throws Exception {
		Payment paymentKafka = objectMapper.readValue(record.value(), Payment.class);
		System.out.println(paymentKafka);
		System.out.println("Key: " + record.key());
		System.out.println("Partition: " + record.partition());
		System.out.println("Offset: " + record.offset());
	}
	
}
