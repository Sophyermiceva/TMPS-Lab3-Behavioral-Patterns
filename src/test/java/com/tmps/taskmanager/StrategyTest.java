package com.tmps.taskmanager;

import com.tmps.taskmanager.strategy.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {
    @Test void byTitleSortsAlphabetically() {
        TaskManager manager = new TaskManager();
        manager.add("Zoo");
        manager.add("apple");
        assertEquals(List.of("apple", "Zoo"),
            manager.sorted(new ByTitle()).stream().map(Task::getTitle).toList());
    }

    @Test void byStatusSortsUnfinishedBeforeFinished() {
        TaskManager manager = new TaskManager();
        manager.add("First");
        manager.add("Second");
        manager.complete(1);
        assertEquals(List.of(2, 1),
            manager.sorted(new ByStatus()).stream().map(Task::getId).toList());
    }

    @Test void strategyCanBeSwitchedAtRuntime() {
        TaskManager manager = new TaskManager();
        manager.add("Zoo");
        manager.add("Apple");
        manager.complete(2);
        SortStrategy strategy = new ByTitle();
        assertEquals(2, manager.sorted(strategy).get(0).getId());
        strategy = new ByStatus();
        assertEquals(1, manager.sorted(strategy).get(0).getId());
    }
}
