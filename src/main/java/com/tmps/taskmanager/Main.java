package com.tmps.taskmanager;

import com.tmps.taskmanager.facade.TaskFacade;
import com.tmps.taskmanager.observer.ConsoleObserver;
import com.tmps.taskmanager.observer.HistoryObserver;
import com.tmps.taskmanager.strategy.ByStatus;
import com.tmps.taskmanager.strategy.ByTitle;
import com.tmps.taskmanager.strategy.SortStrategy;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        TaskFacade app = new TaskFacade(manager);
        manager.subscribe(new ConsoleObserver());
        HistoryObserver log = new HistoryObserver();
        manager.subscribe(log);
        boolean recording = true;
        SortStrategy sorting = new ByTitle();
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== TASK MANAGER ===");
            System.out.println("1. Add  2. Complete  3. List  4. Change sorting");
            System.out.println("5. Undo  6. Toggle history observer  7. View history  0. Exit");
            System.out.print("Choose: ");
            switch (input.nextLine().trim()) {
                case "1" -> {
                    System.out.print("Task title: ");
                    if (!app.addTask(input.nextLine().trim()))
                        System.out.println("Title cannot be empty.");
                }
                case "2" -> {
                    System.out.print("Task ID: ");
                    try {
                        int id = Integer.parseInt(input.nextLine().trim());
                        if (!app.completeTask(id)) System.out.println("Task not found or already completed.");
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid numeric ID.");
                    }
                }
                case "3" -> app.listTasks(sorting);
                case "4" -> {
                    sorting = sorting instanceof ByTitle ? new ByStatus() : new ByTitle();
                    System.out.println("Sorting: " + (sorting instanceof ByTitle ? "title" : "status"));
                }
                case "5" -> System.out.println(app.undo() ? "Undone." : "Nothing to undo.");
                case "6" -> {
                    if (recording) manager.unsubscribe(log);
                    else manager.subscribe(log);
                    recording = !recording;
                    System.out.println("History observer: " + (recording ? "on" : "off"));
                }
                case "7" -> log.getEvents().forEach(System.out::println);
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
