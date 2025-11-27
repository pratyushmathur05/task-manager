package com.example.taskmanager;

import com.example.taskmanager.Task.Priority;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * A command-line task management application with CRUD, prioritization, due dates, and persistence.
 */
public class TaskManager {

    // Using a HashMap to store tasks with their ID as the key
    private static final Map<Integer, Task> tasks = new HashMap<>();
    private static int taskIdCounter = 1;
    private static Scanner scanner = new Scanner(System.in);
    private static final String DATA_FILE = "tasks.csv";

    public static void main(String[] args) {
        loadTasksFromFile(); // Load tasks on startup
        // Ensure taskIdCounter is higher than any loaded task ID
        taskIdCounter = tasks.keySet().stream().mapToInt(Integer::intValue).max().orElse(0) + 1;

        while (true) {
            displayMenu();
            System.out.print("Enter your choice (1-9): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addTask();
                    break;
                case "2":
                    viewTasks();
                    break;
                case "3":
                    markTaskComplete();
                    break;
                case "4":
                    deleteTask();
                    break;
                case "5":
                    setTaskPriority();
                    break;
                case "6":
                    setTaskDueDate();
                    break;
                case "7":
                    saveTasksToFile();
                    break;
                case "8":
                    loadTasksFromFile(); // Re-load, potentially overwriting current in-memory state
                    break;
                case "9":
                    System.out.println("Exiting Task Manager. Goodbye!");
                    saveTasksToFile(); // Save tasks before exiting
                    System.exit(0); // Exit the main method, terminating the program
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 9.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n--- Task Manager ---");
        System.out.println("1. Add a new task");
        System.out.println("2. View all tasks");
        System.out.println("3. Mark a task as complete");
        System.out.println("4. Delete a task");
        System.out.println("5. Set task priority");
        System.out.println("6. Set task due date");
        System.out.println("7. Save tasks to file");
        System.out.println("8. Load tasks from file");
        System.out.println("9. Exit");
        System.out.println("--------------------");
    }

    private static void addTask() {
        System.out.print("Enter the task description: ");
        String description = scanner.nextLine().trim();
        if (description.isEmpty()) {
            System.out.println("Error: Task description cannot be empty.");
            return;
        }

        Priority priority = promptForPriority();
        LocalDate dueDate = promptForDueDate();

        Task newTask = new Task(taskIdCounter, description, priority, dueDate);
        tasks.put(taskIdCounter, newTask);
        System.out.println("Task " + taskIdCounter + " added successfully.");
        taskIdCounter++;
    }

    private static void viewTasks() {
        System.out.println("\n--- Your Tasks ---");
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet. Add one!");
        } else {
            System.out.println("How would you like to view tasks?");
            System.out.println("  1. All tasks (sorted by ID)");
            System.out.println("  2. Incomplete tasks (sorted by Due Date)");
            System.out.println("  3. Complete tasks (sorted by ID)");
            System.out.println("  4. Tasks by Priority (High, Medium, Low)");
            System.out.print("Enter your view choice (1-4): ");
            String viewChoice = scanner.nextLine().trim();

            switch (viewChoice) {
                case "1":
                    tasks.values().stream()
                            .sorted(Comparator.comparing(Task::getId))
                            .forEach(System.out::println);
                    break;
                case "2":
                    tasks.values().stream()
                            .filter(task -> !task.isComplete())
                            .sorted(Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder())))
                            .forEach(System.out::println);
                    break;
                case "3":
                    tasks.values().stream()
                            .filter(Task::isComplete)
                            .sorted(Comparator.comparing(Task::getId))
                            .forEach(System.out::println);
                    break;
                case "4":
                    tasks.values().stream()
                            .sorted(Comparator.comparing(Task::getPriority)
                                    .thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                                    .thenComparing(Task::getId))
                            .forEach(System.out::println);
                    break;
                default:
                    System.out.println("Invalid view choice. Displaying all tasks sorted by ID.");
                    tasks.values().stream()
                            .sorted(Comparator.comparing(Task::getId))
                            .forEach(System.out::println);
                    break;
            }
        }
        System.out.println("------------------");
    }

    private static void markTaskComplete() {
        try {
            System.out.print("Enter the task ID to mark as complete: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Error: Task ID cannot be empty.");
                return;
            }
            int taskId = Integer.parseInt(input);
            Task task = tasks.get(taskId);

            if (task != null) {
                task.setComplete(true);
                System.out.println("Task " + taskId + " marked as complete.");
                saveTasksToFile(); // Save changes immediately
            } else {
                System.out.println("Error: Task ID not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for the task ID.");
        }
    }

    private static void deleteTask() {
        try {
            System.out.print("Enter the task ID to delete: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Error: Task ID cannot be empty.");
                return;
            }
            int taskId = Integer.parseInt(input);

            if (tasks.containsKey(taskId)) {
                tasks.remove(taskId);
                System.out.println("Task " + taskId + " deleted successfully.");
                saveTasksToFile(); // Save changes immediately
            } else {
                System.out.println("Error: Task ID not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for the task ID.");
        }
    }

    private static void setTaskPriority() {
        try {
            System.out.print("Enter the task ID to set priority for: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Error: Task ID cannot be empty.");
                return;
            }
            int taskId = Integer.parseInt(input);
            Task task = tasks.get(taskId);

            if (task != null) {
                Priority newPriority = promptForPriority();
                task.setPriority(newPriority);
                System.out.println("Task " + taskId + " priority set to " + newPriority + ".");
                saveTasksToFile(); // Save changes immediately
            } else {
                System.out.println("Error: Task ID not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for the task ID.");
        }
    }

    private static void setTaskDueDate() {
        try {
            System.out.print("Enter the task ID to set due date for: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Error: Task ID cannot be empty.");
                return;
            }
            int taskId = Integer.parseInt(input);
            Task task = tasks.get(taskId);

            if (task != null) {
                LocalDate newDueDate = promptForDueDate();
                task.setDueDate(newDueDate);
                System.out.println("Task " + taskId + " due date set to " + (newDueDate != null ? newDueDate : "N/A") + ".");
                saveTasksToFile(); // Save changes immediately
            } else {
                System.out.println("Error: Task ID not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for the task ID.");
        }
    }

    private static Priority promptForPriority() {
        while (true) {
            System.out.print("Enter priority (HIGH, MEDIUM, LOW, or leave blank for MEDIUM): ");
            String priorityInput = scanner.nextLine().trim().toUpperCase();
            if (priorityInput.isEmpty()) {
                return Priority.MEDIUM;
            }
            try {
                return Priority.valueOf(priorityInput);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid priority. Please choose from HIGH, MEDIUM, LOW.");
            }
        }
    }

    private static LocalDate promptForDueDate() {
        while (true) {
            System.out.print("Enter due date (YYYY-MM-DD, or leave blank for no due date): ");
            String dateInput = scanner.nextLine().trim();
            if (dateInput.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dateInput);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
    }

    private static void saveTasksToFile() {
        try {
            TaskFileHandler.saveTasks(tasks, DATA_FILE);
            System.out.println("Tasks saved successfully to " + DATA_FILE);
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
        }
    }

    private static void loadTasksFromFile() {
        try {
            Map<Integer, Task> loadedTasks = TaskFileHandler.loadTasks(DATA_FILE);
            tasks.clear(); // Clear current in-memory tasks
            tasks.putAll(loadedTasks); // Add loaded tasks
            System.out.println("Tasks loaded successfully from " + DATA_FILE);
        } catch (IOException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
        }
    }
}
