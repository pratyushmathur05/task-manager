package com.example.taskmanager;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a single task in the Task Manager.
 */
public class Task {
    private int id;
    private String description;
    private Priority priority;
    private LocalDate dueDate;
    private boolean isComplete;

    public enum Priority {
        HIGH, MEDIUM, LOW
    }

    /**
     * Constructs a new Task.
     *
     * @param id          The unique ID of the task.
     * @param description The description of the task.
     * @param priority    The priority of the task (HIGH, MEDIUM, LOW).
     * @param dueDate     The due date of the task.
     */
    public Task(int id, String description, Priority priority, LocalDate dueDate) {
        this.id = id;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.isComplete = false; // Tasks are incomplete by default
    }

    // Overloaded constructor for backward compatibility or simpler task creation
    public Task(int id, String description) {
        this(id, description, Priority.MEDIUM, null); // Default to MEDIUM priority and no due date
    }

    public Task(int id, String description, boolean isComplete, Priority priority, LocalDate dueDate) {
        this.id = id;
        this.description = description;
        this.isComplete = isComplete;
        this.priority = priority;
        this.dueDate = dueDate;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isComplete() {
        return isComplete;
    }

    public void setComplete(boolean complete) {
        if (this.isComplete != complete) { // Only update if status changes
            System.out.println("Task " + id + " status changed to " + (complete ? "Complete" : "Incomplete"));
        }
        isComplete = complete;
    }

    @Override
    public String toString() {
        String dueDateStr = (dueDate != null) ? dueDate.toString() : "N/A";
        return String.format("ID: %d, Description: '%s', Priority: %s, Due Date: %s, Status: %s",
                             id, description, priority, dueDateStr, (isComplete ? "Complete" : "Incomplete"));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return id == task.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}