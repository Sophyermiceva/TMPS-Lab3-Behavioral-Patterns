package com.tmps.taskmanager.facade;

import com.tmps.taskmanager.TaskManager;
import com.tmps.taskmanager.command.AddTaskCommand;
import com.tmps.taskmanager.command.CommandHistory;
import com.tmps.taskmanager.command.CompleteTaskCommand;
import com.tmps.taskmanager.strategy.SortStrategy;

// Facade (Lab 2 concept): Main uses one simple entry point to the subsystems.
public class TaskFacade {
    private final TaskManager manager;
    private final CommandHistory history = new CommandHistory();

    public TaskFacade(TaskManager manager) {
        this.manager = manager;
    }

    public boolean addTask(String title) {
        return history.run(new AddTaskCommand(manager, title));
    }

    public boolean completeTask(int id) {
        return history.run(new CompleteTaskCommand(manager, id));
    }

    public boolean undo() {
        return history.undoLast();
    }

    public void listTasks(SortStrategy strategy) {
        manager.show(strategy);
    }
}
