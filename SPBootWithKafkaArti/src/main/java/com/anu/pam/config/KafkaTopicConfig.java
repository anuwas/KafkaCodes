/**
 * 
 */
package com.anu.pam.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * @author ambigo
 * 18-Jan-2026 8:54:16 pm
 * This class is used to create Kafka Topics, its a configuration class. Inside this class we will define beans for each topic we want to create.
 * We will use NewTopic class to create topics.
 */

@Configuration
public class KafkaTopicConfig {
	
	@Bean
	public NewTopic myFirstTopic() {
		return TopicBuilder.name("myFirstTopic")
				//.partitions(3) // we can specify number of partitions, default is 1
				//.replicas(1) // we can specify number of replicas, default is 1 
				.build();
	}
	
	@Bean
	public NewTopic myFirstJsonTopic() {
		return TopicBuilder.name("myJsonFirstTopic")
				//.partitions(3) // we can specify number of partitions, default is 1
				//.replicas(1) // we can specify number of replicas, default is 1 
				.build();
	}

}
