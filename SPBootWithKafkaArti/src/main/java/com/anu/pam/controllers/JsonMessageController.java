/**
 * 
 */
package com.anu.pam.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anu.pam.dto.User;
import com.anu.pam.kafka.JsonKafkaProducer;

/**
 * @author ambigo
 * 20-Jan-2026 12:53:30 am
 */
@RestController
@RequestMapping("/api/v1/kafkaj")
public class JsonMessageController {
	
	// This controller can be extended to include endpoints for producing JSON messages using JsonKafkaProducer.
	@Autowired
	private JsonKafkaProducer jsonKafkaProducer;
	
	@PostMapping("/publish")
	public ResponseEntity<String> publishJsonMessage(@RequestBody User user){
		jsonKafkaProducer.sendMessage(user, "myJsonFirstTopic");
		return ResponseEntity.ok("JSON Message published to Kafka topic successfully");
	}
	

}
