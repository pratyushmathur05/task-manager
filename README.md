# Command-Line Task Manager

## Overview

This is a robust, command-line based Task Management application built in Java. It allows users to create, manage, and organize their tasks efficiently. The application supports task prioritization, due dates, and persists all data to a local CSV file, ensuring that no information is lost between sessions.

This project is designed to demonstrate core Java concepts, object-oriented principles, file I/O, and data handling in a practical, real-world context.

## Features

This application provides a comprehensive set of features for effective task management:

*   **Task Management (CRUD):**
    *   **Add:** Create new tasks with a description, priority, and due date.
    *   **View:** Display tasks with multiple filtering and sorting options.
    *   **Update:** Mark tasks as complete, or change their priority and due date.
    *   **Delete:** Remove tasks that are no longer needed.
*   **Task Attributes:**
    *   **Priority:** Assign `HIGH`, `MEDIUM`, or `LOW` priority to tasks.
    *   **Due Date:** Set a specific due date for time-sensitive tasks using the `YYYY-MM-DD` format.
*   **Data Persistence:**
    *   Tasks are automatically saved to a `tasks.csv` file upon modification or exit.
    *   Tasks are automatically loaded from `tasks.csv` when the application starts.
*   **Advanced Viewing & Filtering:**
    *   View all tasks sorted by ID.
    *   View only incomplete tasks, sorted by the nearest due date.
    *   View only completed tasks.
    *   View all tasks sorted by priority level.

## Technologies & Tools Used

*   **Language:** Java (JDK 8 or higher)
*   **Core Concepts:**
    *   Object-Oriented Programming (OOP)
    *   Data Structures (HashMap)
    *   Java Stream API for sorting and filtering
    *   Java Time API (`LocalDate`) for handling dates
    *   File I/O (`BufferedReader`, `BufferedWriter`)
    *   Exception Handling

## Project Structure

The project is organized into a standard Java project structure to ensure modularity and clarity.

```
/project java/
|
├── src/com/example/taskmanager/
|   ├── Task.java             # Data model for a single task.
|   ├── TaskManager.java      # Main application logic and user interface.
|   └── TaskFileHandler.java  # Handles saving and loading tasks from a file.
|
├── bin/                      # Contains compiled .class files.
|
└── tasks.csv                 # Data file where tasks are stored.
```

## Steps to Install & Run

### Prerequisites

*   Java Development Kit (JDK) 8 or a newer version must be installed on your system. You can verify this by running `java -version` and `javac -version` in your terminal.

### Compilation

1.  Open a terminal or command prompt.
2.  Navigate to the root directory of the project (`c:\Users\ASUS\Desktop\project java\`).
3.  Compile all the Java source files using the following command. This command places the compiled `.class` files into the `bin` directory.

    ```sh
    javac -d bin src\com\example\taskmanager\*.java
    ```

### Execution

1.  In the same terminal, run the application using the `java` command.
2.  You must specify the classpath (`-cp`) so Java knows where to find the compiled files.

    ```sh
    java -cp bin com.example.taskmanager.TaskManager
    ```

## How to Use

Once the application is running, you will be presented with a menu of options.

```
--- Task Manager ---
1. Add a new task
2. View all tasks
3. Mark a task as complete
4. Delete a task
5. Set task priority
6. Set task due date
7. Save tasks to file
8. Load tasks from file
9. Exit
--------------------
Enter your choice (1-9):
```

Simply enter the number corresponding to the action you wish to perform and press Enter. The application will guide you through each step. For example, to add a task, type `1` and follow the prompts for the description, priority, and due date.

### Example Screenshot

Here is an example of what the "View all tasks" output looks like:

```
--- Your Tasks ---
ID: 1, Description: 'Finalize project report', Priority: HIGH, Due Date: 2024-12-15, Status: Incomplete
ID: 2, Description: 'Submit project to GitHub', Priority: HIGH, Due Date: 2024-12-16, Status: Incomplete
ID: 3, Description: 'Buy groceries', Priority: LOW, Due Date: N/A, Status: Complete
------------------
```