/**
 * 
 */
package com.anu.pam.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import com.anu.pam.dto.User;

/**
 * @author ambigo
 * 20-Jan-2026 12:46:01 am
 */
@Service
public class JsonKafkaProducer {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(JsonKafkaProducer.class);
	
	@Autowired
	private KafkaTemplate<String, User> kafkaTemplate;
	
	public void sendMessage(User user,String topic) {
		Message<User> message = MessageBuilder
				.withPayload(user)
				.setHeader(KafkaHeaders.TOPIC, topic)
				.build();
		LOGGER.info("Producing JSON message to topic: {} ,  message: {}", topic, message.getPayload());
		kafkaTemplate.send(topic, user);
	}
	

}
