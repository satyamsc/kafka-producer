package com.example.kafkaproducer;

import com.example.kafkaproducer.config.KafkaConfig;
import com.example.kafkaproducer.controller.UserController;
import com.example.kafkaproducer.service.KafkaProducerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"})
public class KafkaProducerApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    public void contextLoads() {
        // Verify that the application context loads successfully
        assertNotNull(applicationContext);
    }

    @Test
    public void testMainComponents() {
        // Verify that all main components are loaded in the application context
        assertNotNull(applicationContext.getBean(KafkaProducerApplication.class));
        assertNotNull(applicationContext.getBean(KafkaConfig.class));
        assertNotNull(applicationContext.getBean(KafkaProducerService.class));
        assertNotNull(applicationContext.getBean(UserController.class));
    }

    @Test
    public void testMainMethod() {
        // Test the main method (for code coverage)
        KafkaProducerApplication.main(new String[]{});
        // No assertion needed, just verifying it doesn't throw an exception
    }
}