package com.tmps.taskmanager.strategy;

import com.tmps.taskmanager.Task;

import java.util.List;

public interface SortStrategy {
    void sort(List<Task> tasks);
}
