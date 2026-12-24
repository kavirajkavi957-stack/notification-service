package com.example.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private static final Logger log = LoggerFactory.getLogger(NotificationListener.class);

    private final NotificationStore store;

    public NotificationListener(NotificationStore store) {
        this.store = store;
    }

    @KafkaListener(topics = "order-created")
    public void onOrderCreated(String message) {
        String[] parts = message.split(",");
        String text = "Order " + parts[0].trim() + " confirmed: "
                + parts[2].trim() + " x product " + parts[1].trim();
        log.info("Sending notification: {}", text);
        store.add(text);
    }
}