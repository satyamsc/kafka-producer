package com.example.kafkaproducer.service;

import com.example.kafkaproducer.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class KafkaProducerServiceTest {

    @Mock
    private KafkaTemplate<String, Object> kafkaTemplate;

    private KafkaProducerService kafkaProducerService;
    private final String topicName = "test-topic";

    @BeforeEach
    public void setup() {
        kafkaProducerService = new KafkaProducerService(kafkaTemplate, topicName);
    }

    @Test
    public void testSendUser() {
        // Arrange
        User user = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        CompletableFuture<SendResult<String, Object>> future = new CompletableFuture<>();
        when(kafkaTemplate.send(anyString(), anyString(), any(User.class))).thenReturn(future);

        // Act
        kafkaProducerService.sendUser(user);

        // Assert
        ArgumentCaptor<String> topicCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> keyCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<User> valueCaptor = ArgumentCaptor.forClass(User.class);

        verify(kafkaTemplate).send(topicCaptor.capture(), keyCaptor.capture(), valueCaptor.capture());

        assertEquals(topicName, topicCaptor.getValue());
        assertEquals("1", keyCaptor.getValue());
        assertEquals(user, valueCaptor.getValue());
    }

    @Test
    public void testSendUsers() {
        // Arrange
        User user1 = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        User user2 = new User(2L, "Jane Smith", "jane.smith@example.com", "456 Oak Ave");
        List<User> users = Arrays.asList(user1, user2);

        CompletableFuture<SendResult<String, Object>> future = new CompletableFuture<>();
        when(kafkaTemplate.send(anyString(), anyString(), any(User.class))).thenReturn(future);

        // Act
        kafkaProducerService.sendUsers(users);

        // Assert
        verify(kafkaTemplate, times(2)).send(anyString(), anyString(), any(User.class));
    }

    @Test
    public void testSendUserSuccess() {
        // Arrange
        User user = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        CompletableFuture<SendResult<String, Object>> future = new CompletableFuture<>();
        when(kafkaTemplate.send(anyString(), anyString(), any(User.class))).thenReturn(future);

        // Act
        kafkaProducerService.sendUser(user);

        // Complete the future successfully
        SendResult<String, Object> sendResult = mock(SendResult.class);
        when(sendResult.getRecordMetadata()).thenReturn(mock(org.apache.kafka.clients.producer.RecordMetadata.class));
        future.complete(sendResult);

        // Assert - No exceptions should be thrown
        verify(kafkaTemplate).send(anyString(), anyString(), any(User.class));
    }

    @Test
    public void testSendUserFailure() {
        // Arrange
        User user = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        CompletableFuture<SendResult<String, Object>> future = new CompletableFuture<>();
        when(kafkaTemplate.send(anyString(), anyString(), any(User.class))).thenReturn(future);

        // Act
        kafkaProducerService.sendUser(user);

        // Complete the future with an exception
        future.completeExceptionally(new RuntimeException("Test exception"));

        // Assert - No exceptions should be thrown, error should be logged
        verify(kafkaTemplate).send(anyString(), anyString(), any(User.class));
    }
}