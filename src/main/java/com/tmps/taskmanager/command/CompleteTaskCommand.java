package com.tmps.taskmanager.command;

import com.tmps.taskmanager.TaskManager;

public class CompleteTaskCommand implements Command {
    private final TaskManager manager;
    private final int id;
    private boolean executed;

    public CompleteTaskCommand(TaskManager manager, int id) {
        this.manager = manager;
        this.id = id;
    }

    public boolean execute() {
        executed = manager.complete(id);
        return executed;
    }

    public void undo() {
        if (executed) manager.reopen(id);
    }
}
