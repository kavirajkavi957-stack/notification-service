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

    // message format: orderId,productId,quantity,total
    @KafkaListener(topics = "payment-completed")
    public void onPaymentCompleted(String message) {
        String[] p = message.split(",");
        add("Order " + p[0].trim() + " paid: " + p[2].trim() + " x product " + p[1].trim()
                + ", total " + p[3].trim());
    }

    @KafkaListener(topics = "payment-failed")
    public void onPaymentFailed(String message) {
        String[] p = message.split(",");
        add("Order " + p[0].trim() + " payment FAILED: " + p[2].trim() + " x product " + p[1].trim()
                + ", total " + p[3].trim() + ". The stock was released.");
    }

    @KafkaListener(topics = "stock-rejected")
    public void onStockRejected(String message) {
        String[] p = message.split(",");
        add("Order " + p[0].trim() + " rejected: not enough stock for " + p[2].trim()
                + " x product " + p[1].trim() + ".");
    }

    private void add(String text) {
        log.info("Sending notification: {}", text);
        store.add(text);
    }
}