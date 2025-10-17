package com.example.tasknotifaction;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j

public class RestaurantProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendRestaurantCreated(String restaurantName) {
        kafkaTemplate.send("restaurant-created-topic", restaurantName);
        log.info("📤 Kafka message sent: {}", restaurantName);
    }

    }

