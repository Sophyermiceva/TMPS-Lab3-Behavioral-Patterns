package com.tmps.taskmanager;

import com.tmps.taskmanager.observer.TaskObserver;
import com.tmps.taskmanager.strategy.SortStrategy;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();
    private final List<TaskObserver> observers = new ArrayList<>();
    private int nextId = 1;

    // Observer: both subscribe and unsubscribe work while the program is running.
    public void subscribe(TaskObserver observer) {
        if (!observers.contains(observer)) observers.add(observer);
    }

    public void unsubscribe(TaskObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (TaskObserver observer : List.copyOf(observers)) observer.onChange(message);
    }git init
    git branch -M main

    public Task add(String title) {
        if (title == null || title.isBlank()) return null;
        Task task = new Task(nextId++, title);
        tasks.add(task);
        notifyObservers("Added: " + title);
        return task;
    }

    public boolean remove(int id) {
        Task task = find(id);
        if (task == null) return false;
        tasks.remove(task);
        notifyObservers("Removed: " + task.getTitle());
        return true;
    }

    public boolean complete(int id) {
        Task task = find(id);
        if (task == null || task.isDone()) return false;
        task.complete();
        notifyObservers("Completed: " + task.getTitle());
        return true;
    }

    public boolean reopen(int id) {
        Task task = find(id);
        if (task == null || !task.isDone()) return false;
        task.reopen();
        notifyObservers("Reopened: " + task.getTitle());
        return true;
    }

    public Task find(int id) {
        for (Task task : tasks) if (task.getId() == id) return task;
        return null;
    }

    public List<Task> sorted(SortStrategy strategy) {
        List<Task> result = new ArrayList<>(tasks);
        strategy.sort(result);
        return result;
    }

    public void show(SortStrategy strategy) {
        List<Task> result = sorted(strategy);
        if (result.isEmpty()) System.out.println("No tasks yet.");
        else result.forEach(System.out::println);
    }
}
