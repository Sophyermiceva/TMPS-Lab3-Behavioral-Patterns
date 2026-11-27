package com.tmps.taskmanager.strategy;

import com.tmps.taskmanager.Task;

import java.util.Comparator;
import java.util.List;

public class ByStatus implements SortStrategy {
    @Override
    public void sort(List<Task> tasks) {
        tasks.sort(Comparator.comparing(Task::isDone).thenComparing(Task::getId));
    }
}
