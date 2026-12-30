package com.example.notification;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NotificationStoreTest {

    @Test
    void startsEmpty() {
        assertTrue(new NotificationStore().all().isEmpty());
    }

    @Test
    void keepsNotificationsInTheOrderTheyWereAdded() {
        NotificationStore store = new NotificationStore();

        store.add("first");
        store.add("second");

        assertEquals(List.of("first", "second"), store.all());
    }

    @Test
    void returnedListIsACopyThatCannotBeChanged() {
        NotificationStore store = new NotificationStore();
        store.add("first");

        assertThrows(UnsupportedOperationException.class, () -> store.all().add("hacked"));
        assertEquals(1, store.all().size());
    }
}