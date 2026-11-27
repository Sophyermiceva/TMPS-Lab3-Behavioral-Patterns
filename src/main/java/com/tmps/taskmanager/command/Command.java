package com.tmps.taskmanager.command;

public interface Command {
    boolean execute();
    void undo();
}
