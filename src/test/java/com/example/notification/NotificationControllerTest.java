package com.example.notification;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.Test;

class NotificationControllerTest {

    @Test
    void returnsAllNotifications() {
        NotificationStore store = mock(NotificationStore.class);
        when(store.all()).thenReturn(List.of("hello"));

        assertEquals(List.of("hello"), new NotificationController(store).getAll());
    }
}
