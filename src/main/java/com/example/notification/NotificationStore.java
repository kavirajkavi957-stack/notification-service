package com.example.notification;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class NotificationStore {

    private final List<String> notifications = new ArrayList<>();

    public synchronized void add(String notification) {
        notifications.add(notification);
    }

    public synchronized List<String> all() {
        return List.copyOf(notifications);
    }
}