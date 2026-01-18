/**
 * 
 */
package com.anu.pam.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.anu.pam.kafka.KafkaProducer;

/**
 * @author ambigo
 * 18-Jan-2026 9:22:06 pm
 */
@RestController
@RequestMapping("/api/v1/kafka")
public class MessageController {
	
	@Autowired
	private KafkaProducer kafkaProducer;
	
		
	@GetMapping("/test")
	public String hello() {
		return "Hello from Kafka MessageController";
	}	
	
	@GetMapping("/publish")
	public ResponseEntity<String> publishMessage(@RequestParam("message") String message){
		kafkaProducer.sendMessage("myFirstTopic", message);
		return ResponseEntity.ok("Message published to Kafka topic successfully");
	}	

}
