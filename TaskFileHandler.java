package com.example.taskmanager;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;

/**
 * Handles reading and writing tasks to/from a CSV file.
 */
public class TaskFileHandler {

    private static final String CSV_HEADER = "ID,Description,IsComplete,Priority,DueDate";

    /**
     * Saves the given map of tasks to a CSV file.
     *
     * @param tasks    The map of tasks to save.
     * @param filename The name of the file to save to.
     * @throws IOException If an I/O error occurs.
     */
    public static void saveTasks(Map<Integer, Task> tasks, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(CSV_HEADER);
            writer.newLine();
            for (Task task : tasks.values()) {
                String dueDateStr = (task.getDueDate() != null) ? task.getDueDate().toString() : "";
                writer.write(String.format("%d,\"%s\",%b,%s,%s",
                        task.getId(),
                        task.getDescription().replace("\"", "\"\""), // Escape double quotes
                        task.isComplete(),
                        task.getPriority().name(),
                        dueDateStr));
                writer.newLine();
            }
        }
    }

    /**
     * Loads tasks from a CSV file into a map.
     *
     * @param filename The name of the file to load from.
     * @return A map of loaded tasks, or an empty map if the file is not found or empty.
     * @throws IOException If an I/O error occurs.
     */
    public static Map<Integer, Task> loadTasks(String filename) throws IOException {
        Map<Integer, Task> tasks = new HashMap<>();
        File file = new File(filename);
        if (!file.exists() || file.length() == 0) {
            System.out.println("No existing task file found or file is empty. Starting with an empty task list.");
            return tasks;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine(); // Read header
            if (line == null || !line.equals(CSV_HEADER)) {
                System.err.println("Warning: CSV header mismatch or empty file. Attempting to load anyway.");
                // Optionally, throw an exception or handle differently if header is critical
            }

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)"); // Split by comma, ignore commas inside quotes
                if (parts.length >= 5) { // Expecting at least 5 parts: ID, Description, IsComplete, Priority, DueDate
                    try {
                        int id = Integer.parseInt(parts[0]);
                        String description = parts[1].replace("\"\"", "\"").replaceAll("^\"|\"$", ""); // Unescape and remove surrounding quotes
                        boolean isComplete = Boolean.parseBoolean(parts[2]);
                        Task.Priority priority = Task.Priority.valueOf(parts[3]);
                        LocalDate dueDate = parts[4].isEmpty() ? null : LocalDate.parse(parts[4]);
                        tasks.put(id, new Task(id, description, isComplete, priority, dueDate));
                    } catch (IllegalArgumentException | DateTimeParseException e) {
                        System.err.println("Error parsing task line: " + line + " - " + e.getMessage());
                    }
                }
            }
        }
        return tasks;
    }
}