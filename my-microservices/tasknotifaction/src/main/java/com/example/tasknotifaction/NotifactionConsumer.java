package com.example.tasknotifaction;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import static lombok.AccessLevel.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotifactionConsumer {

    private final JavaMailSender mailSender;

    @KafkaListener(topics = "restaurant-created-topic", groupId = "notification-group")
    public void consumeRestaurant(String restaurantName) {
        log.info("📩 Kafka message received (restaurant): {}", restaurantName);
        sendEmail(restaurantName);
        log.info("✅ Notification sent for restaurant '{}'", restaurantName);
    }

    @KafkaListener(topics = "menu-created-topic", groupId = "notification-group")
    public void consumeMenu(String menuName) {
        log.info("📩 Kafka message received (menu): {}", menuName);
        sendEmail(menuName);
        log.info("✅ Notification sent for menu '{}'", menuName);
    }

    private void sendEmail(String restaurantName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("abbasovsenan90@gmail.com");
        message.setSubject("New Restaurant Created");
        message.setText("A new restaurant was created: " + restaurantName);
        mailSender.send(message);
    }
}




