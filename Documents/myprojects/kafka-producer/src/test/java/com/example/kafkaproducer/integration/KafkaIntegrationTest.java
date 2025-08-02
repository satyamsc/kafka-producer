package com.example.kafkaproducer.integration;

import com.example.kafkaproducer.model.User;
import com.example.kafkaproducer.service.KafkaProducerService;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.kafka.test.utils.KafkaTestUtils;
import org.springframework.test.annotation.DirtiesContext;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"})
public class KafkaIntegrationTest {

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @Autowired
    private EmbeddedKafkaBroker embeddedKafkaBroker;

    @Value("${app.kafka.topic}")
    private String topicName;

    private Consumer<String, User> consumer;

    @BeforeEach
    public void setUp() {
        // Configure the consumer
        Map<String, Object> consumerProps = new HashMap<>(KafkaTestUtils.consumerProps("test-group", "true", embeddedKafkaBroker));
        consumerProps.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        
        // Create the consumer factory
        DefaultKafkaConsumerFactory<String, User> consumerFactory = new DefaultKafkaConsumerFactory<>(
                consumerProps,
                new StringDeserializer(),
                new JsonDeserializer<>(User.class, false));
        
        // Create the consumer
        consumer = consumerFactory.createConsumer();
        
        // Subscribe to the topic
        consumer.subscribe(Collections.singleton(topicName));
    }

    @AfterEach
    public void tearDown() {
        // Close the consumer
        consumer.close();
    }

    @Test
    public void testSendAndReceiveUser() {
        // Arrange
        User user = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        
        // Act
        kafkaProducerService.sendUser(user);
        
        // Assert
        ConsumerRecord<String, User> singleRecord = KafkaTestUtils.getSingleRecord(consumer, topicName, Duration.ofSeconds(10));
        assertNotNull(singleRecord);
        assertEquals("1", singleRecord.key());
        User receivedUser = singleRecord.value();
        assertNotNull(receivedUser);
        assertEquals(user.getId(), receivedUser.getId());
        assertEquals(user.getName(), receivedUser.getName());
        assertEquals(user.getEmail(), receivedUser.getEmail());
        assertEquals(user.getAddress(), receivedUser.getAddress());
    }
}