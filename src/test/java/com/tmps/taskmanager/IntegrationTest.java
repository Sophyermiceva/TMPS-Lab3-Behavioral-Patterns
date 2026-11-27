package com.tmps.taskmanager;

import com.tmps.taskmanager.facade.TaskFacade;
import com.tmps.taskmanager.observer.HistoryObserver;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class IntegrationTest {
    @Test void facadeCommandObserverAndUndoWorkTogether() {
        TaskManager manager = new TaskManager();
        TaskFacade app = new TaskFacade(manager);
        HistoryObserver observer = new HistoryObserver();
        manager.subscribe(observer);
        assertTrue(app.addTask("Prepare lab"));
        assertTrue(app.completeTask(1));
        assertTrue(app.undo());
        assertFalse(manager.find(1).isDone());
        assertEquals(List.of("Added: Prepare lab", "Completed: Prepare lab", "Reopened: Prepare lab"), observer.getEvents());
    }
}
