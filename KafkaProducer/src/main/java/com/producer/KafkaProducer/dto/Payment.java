package com.producer.KafkaProducer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Payment {

	private String paymentId;
	private String payerName;
	private Double amount;
	private String status;
	private String method;
}

