package com.example.notification;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class NotificationListenerTest {

    private final NotificationStore store = new NotificationStore();
    private final NotificationListener listener = new NotificationListener(store);

    @Test
    void paymentCompleted() {
        listener.onPaymentCompleted("1, 10, 2, 500");
        assertEquals(List.of("Order 1 paid: 2 x product 10, total 500"), store.all());
    }

    @Test
    void paymentFailed() {
        listener.onPaymentFailed("1,10,2,500");
        assertEquals(List.of("Order 1 payment FAILED: 2 x product 10, total 500. The stock was released."), store.all());
    }

    @Test
    void stockRejected() {
        listener.onStockRejected("1,10,2,500");
        assertEquals(List.of("Order 1 rejected: not enough stock for 2 x product 10."), store.all());
    }
}
