package com.tmps.taskmanager;

import com.tmps.taskmanager.command.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CommandTest {
    @Test void addAndUndoRestoresEmptyManager() {
        TaskManager manager = new TaskManager();
        CommandHistory history = new CommandHistory();
        assertTrue(history.run(new AddTaskCommand(manager, "Study")));
        assertNotNull(manager.find(1));
        assertTrue(history.undoLast());
        assertNull(manager.find(1));
    }

    @Test void completeAndUndoRestoresUncompletedTask() {
        TaskManager manager = new TaskManager();
        manager.add("Study");
        CommandHistory history = new CommandHistory();
        assertTrue(history.run(new CompleteTaskCommand(manager, 1)));
        assertTrue(manager.find(1).isDone());
        assertTrue(history.undoLast());
        assertFalse(manager.find(1).isDone());
    }

    @Test void failedCommandsDoNotEnterHistory() {
        TaskManager manager = new TaskManager();
        CommandHistory history = new CommandHistory();
        assertFalse(history.run(new CompleteTaskCommand(manager, 100)));
        assertFalse(history.undoLast());
    }
}
