package com.example.kafkaproducer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(properties = {"app.kafka.topic=test-topic"})
public class KafkaConfigTest {

    @Autowired
    private KafkaConfig kafkaConfig;

    @Test
    public void testUsersTopicCreation() {
        // Act
        NewTopic topic = kafkaConfig.usersTopic();
        
        // Assert
        assertNotNull(topic);
        assertEquals("test-topic", topic.name());
        assertEquals(3, topic.numPartitions());
        assertEquals((short) 1, topic.replicationFactor());
    }
}