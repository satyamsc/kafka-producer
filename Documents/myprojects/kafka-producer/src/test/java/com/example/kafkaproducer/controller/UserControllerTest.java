package com.example.kafkaproducer.controller;

import com.example.kafkaproducer.model.User;
import com.example.kafkaproducer.service.KafkaProducerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private KafkaProducerService kafkaProducerService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testSendUser() throws Exception {
        // Arrange
        User user = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        doNothing().when(kafkaProducerService).sendUser(user);

        // Act & Assert
        mockMvc.perform(post("/api/users/send")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(content().string("User sent to Kafka topic successfully"));

        verify(kafkaProducerService).sendUser(user);
    }

    @Test
    public void testSendUsers() throws Exception {
        // Arrange
        User user1 = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        User user2 = new User(2L, "Jane Smith", "jane.smith@example.com", "456 Oak Ave");
        List<User> users = Arrays.asList(user1, user2);

        doNothing().when(kafkaProducerService).sendUsers(users);

        // Act & Assert
        mockMvc.perform(post("/api/users/send-batch")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(users)))
                .andExpect(status().isOk())
                .andExpect(content().string("Users batch sent to Kafka topic successfully"));

        verify(kafkaProducerService).sendUsers(users);
    }
}