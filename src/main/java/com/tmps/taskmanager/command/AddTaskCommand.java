package com.tmps.taskmanager.command;

import com.tmps.taskmanager.Task;
import com.tmps.taskmanager.TaskManager;

public class AddTaskCommand implements Command {
    private final TaskManager manager;
    private final String title;
    private Task createdTask;

    public AddTaskCommand(TaskManager manager, String title) {
        this.manager = manager;
        this.title = title;
    }

    public boolean execute() {
        createdTask = manager.add(title);
        return createdTask != null;
    }

    public void undo() {
        if (createdTask != null) manager.remove(createdTask.getId());
    }
}
