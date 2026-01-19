/**
 * 
 */
package com.anu.pam.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.anu.pam.dto.User;

/**
 * @author ambigo
 * 19-Jan-2026 12:39:08 am
 */
@Service
public class KafkaConsumer {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumer.class);
	
	// Consumer logic will be implemented here in future
	@KafkaListener(topics = "myFirstTopic", groupId = "myConsumerGroup-1")
	public void consumeMessage(String message) {
		LOGGER.info("Consumed message: {}", message);
	}
	
	@KafkaListener(topics = "myJsonFirstTopic", groupId = "myConsumerGroup-1")
	public void consumeJsonMessage(User user) {
		LOGGER.info("Consumed JSON message: {}", user.toString());
	}

}
