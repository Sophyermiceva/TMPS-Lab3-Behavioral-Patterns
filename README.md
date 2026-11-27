# TMPS Laboratory 3 — Task Manager

A small Java 17 console application demonstrating **Command**, **Observer**, and **Strategy** together. A minimal **Facade** (from the structural patterns studied in Laboratory 2) provides a simple entry point for the menu. No database or external service is needed.

## Requirements
- JDK 17 or newer
- Maven 3.8 or newer

## Build and run
```bash
mvn clean package
java -jar target/task-manager-lab3-1.0.0.jar
```

## Run unit tests
```bash
mvn test
```

## Menu
1. Add task — Command stores the operation in undo history; Observer notifies listeners.
2. Complete task — Command changes the task and notifies observers.
3. List tasks — Strategy sorts without modifying the stored order.
4. Change sorting — switch between title and status during runtime.
5. Undo — restore the previous task state.
6. Toggle history observer — subscribe/unsubscribe at runtime.
7. View history — show recorded notifications.
0. Exit.

## Design
- **Command**: `Command`, `AddTaskCommand`, `CompleteTaskCommand`, `CommandHistory`.
- **Observer**: `TaskObserver`, `ConsoleObserver`, `HistoryObserver`, and `TaskManager` (subject).
- **Strategy**: `SortStrategy`, `ByTitle`, `ByStatus`; selected by the menu at runtime.
- **Facade**: `TaskFacade` coordinates the command subsystem and task manager; it is a small Lab 2 structural-pattern connection.
- **Interaction**: `Main -> TaskFacade -> CommandHistory -> Command -> TaskManager -> TaskObserver`.

All data is kept in memory. Task IDs increase as new tasks are created; undo of an add does not reuse its ID. The report is intentionally not included and will be prepared separately.
