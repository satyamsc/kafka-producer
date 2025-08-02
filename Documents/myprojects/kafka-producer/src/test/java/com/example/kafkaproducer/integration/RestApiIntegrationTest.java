package com.example.kafkaproducer.integration;

import com.example.kafkaproducer.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9092", "port=9092"})
public class RestApiIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testSendUserEndpoint() {
        // Arrange
        User user = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        String url = "http://localhost:" + port + "/api/users/send";

        // Act
        ResponseEntity<String> response = restTemplate.postForEntity(url, user, String.class);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("User sent to Kafka topic successfully", response.getBody());
    }

    @Test
    public void testSendUsersBatchEndpoint() {
        // Arrange
        User user1 = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        User user2 = new User(2L, "Jane Smith", "jane.smith@example.com", "456 Oak Ave");
        List<User> users = Arrays.asList(user1, user2);
        String url = "http://localhost:" + port + "/api/users/send-batch";

        // Act
        ResponseEntity<String> response = restTemplate.postForEntity(url, users, String.class);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Users batch sent to Kafka topic successfully", response.getBody());
    }
}