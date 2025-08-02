package com.example.kafkaproducer.service;

import com.example.kafkaproducer.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class KafkaProducerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topicName;

    public KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate, 
                               @Value("${app.kafka.topic}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    public void sendUser(User user) {
        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topicName, String.valueOf(user.getId()), user);
        
        future.whenComplete((result, ex) -> {
            if (ex == null) {
                logger.info("User sent successfully: {} with offset: {}", 
                        user, result.getRecordMetadata().offset());
            } else {
                logger.error("Unable to send user: {} due to: {}", user, ex.getMessage());
            }
        });
    }

    public void sendUsers(List<User> users) {
        users.forEach(this::sendUser);
        logger.info("Batch of {} users sent to Kafka topic: {}", users.size(), topicName);
    }
}