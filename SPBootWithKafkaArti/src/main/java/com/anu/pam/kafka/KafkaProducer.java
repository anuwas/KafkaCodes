/**
 * 
 */
package com.anu.pam.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * @author ambigo
 * 18-Jan-2026 9:01:40 pm
 */

@Service
public class KafkaProducer {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(KafkaProducer.class);
	
	// To produce and send messages to Kafka topics, we will use KafkaTemplate class provided by Spring Kafka.
	
	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;
	
	/*
	 * public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
	 * this.kafkaTemplate = kafkaTemplate; }
	 */
	
	
	public void sendMessage(String topic, String message) {
		LOGGER.info("Producing to topic: {} ,  message: {}",topic,message);
		kafkaTemplate.send(topic, message);
	}
	
	

}
