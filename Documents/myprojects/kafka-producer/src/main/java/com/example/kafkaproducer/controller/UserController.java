package com.example.kafkaproducer.controller;

import com.example.kafkaproducer.model.User;
import com.example.kafkaproducer.service.KafkaProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final KafkaProducerService kafkaProducerService;

    public UserController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendUser(@RequestBody User user) {
        kafkaProducerService.sendUser(user);
        return new ResponseEntity<>("User sent to Kafka topic successfully", HttpStatus.OK);
    }

    @PostMapping("/send-batch")
    public ResponseEntity<String> sendUsers(@RequestBody List<User> users) {
        kafkaProducerService.sendUsers(users);
        return new ResponseEntity<>("Users batch sent to Kafka topic successfully", HttpStatus.OK);
    }
}