package com.tmps.taskmanager.observer;

import java.util.ArrayList;
import java.util.List;

public class HistoryObserver implements TaskObserver {
    private final List<String> events = new ArrayList<>();

    public void onChange(String message) {
        events.add(message);
    }

    public List<String> getEvents() {
        return List.copyOf(events);
    }
}
