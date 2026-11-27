package com.tmps.taskmanager.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandHistory {
    private final Deque<Command> history = new ArrayDeque<>();

    public boolean run(Command command) {
        if (!command.execute()) return false;
        history.push(command);
        return true;
    }

    public boolean undoLast() {
        if (history.isEmpty()) return false;
        history.pop().undo();
        return true;
    }
}
