package com.tmps.taskmanager;

import com.tmps.taskmanager.observer.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {
    @Test void twoSubscribersReceiveTheSameNotification() {
        TaskManager manager = new TaskManager();
        HistoryObserver first = new HistoryObserver();
        HistoryObserver second = new HistoryObserver();
        manager.subscribe(first);
        manager.subscribe(second);
        manager.add("Read");
        assertEquals(List.of("Added: Read"), first.getEvents());
        assertEquals(first.getEvents(), second.getEvents());
    }

    @Test void unsubscribedObserverStopsReceivingEvents() {
        TaskManager manager = new TaskManager();
        HistoryObserver log = new HistoryObserver();
        manager.subscribe(log);
        manager.add("First");
        manager.unsubscribe(log);
        manager.add("Second");
        assertEquals(List.of("Added: First"), log.getEvents());
    }
}
