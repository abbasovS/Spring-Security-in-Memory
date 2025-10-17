package com.example.taskmenu.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static lombok.AccessLevel.*;

@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class MenuProducer {
    KafkaTemplate<String, String> kafkaTemplate;

    public void sendMenuCreated(String menuName) {
        kafkaTemplate.send("menu-created-topic", menuName);
        log.info("📤 Kafka message sent: {}", menuName);
    }
}
