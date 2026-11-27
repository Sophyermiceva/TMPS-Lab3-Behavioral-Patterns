package com.tmps.taskmanager.observer;

public class ConsoleObserver implements TaskObserver {
    @Override
    public void onChange(String message) {
        System.out.println("[Notification] " + message);
    }
}
