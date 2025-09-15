package com.spark.springboot_rabbitmq_demo.controller;

import com.spark.springboot_rabbitmq_demo.producer.MessageProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rabbit")
public class RabbitController {

    private final MessageProducer producer;

    public RabbitController(MessageProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public ResponseEntity<String> send(@RequestParam String msg) {
        producer.sendMessage(msg);
        return ResponseEntity.ok("Message sent: " + msg);
    }
}


