# Project Statement: Command-Line Task Manager

## Problem Statement

In today's fast-paced environment, individuals often juggle numerous tasks, from academic assignments and work deadlines to personal errands. Without a proper system, it is easy to lose track of what needs to be done, leading to missed deadlines, increased stress, and decreased productivity. Simple methods like physical notebooks or basic text files lack features for prioritization, sorting, and persistent tracking, making them inefficient for managing a dynamic workload.

This project aims to solve this problem by providing a simple yet powerful digital tool for task management that is accessible, organized, and easy to use.

## Scope of the Project

The project focuses on developing a standalone, command-line based task management application for a single user.

### In Scope:

*   **Core Task Operations:** Full CRUD (Create, Read, Update, Delete) functionality for tasks.
*   **Task Attributes:** Each task will have a description, a priority level (High, Medium, Low), a due date, and a completion status.
*   **Data Persistence:** The application will save all tasks to a local CSV file (`tasks.csv`) and load them upon startup, ensuring user data is not lost between sessions.
*   **Command-Line Interface (CLI):** All user interactions will occur through a text-based menu in the command line.
*   **Advanced Viewing:** Users can view tasks with several filtering and sorting options, such as viewing by priority, by due date, or by completion status.

### Out of Scope:

*   A Graphical User Interface (GUI).
*   Multi-user support, user accounts, or authentication.
*   Cloud synchronization or any web-based features.
*   Advanced features like recurring tasks, sub-tasks, or calendar integration.

## Target Users

This application is designed for individuals who need a straightforward and efficient way to manage their personal or professional tasks. The target users include:

*   **Students:** To keep track of homework, project deadlines, and study schedules.
*   **Developers & IT Professionals:** Who are comfortable with and often prefer command-line tools for their daily workflow.
*   **Freelancers & Professionals:** Who need a simple, local tool to manage a list of to-dos without the complexity of larger project management software.
*   **Anyone:** Seeking a lightweight, offline-first to-do list application that is fast and resource-efficient.

## High-Level Features

The project will deliver the following key features:

*   **Task Creation:** Add new tasks with a description, priority, and an optional due date.
*   **Task Viewing and Filtering:** View the task list sorted by ID, priority, or due date. Filter to show all, incomplete, or completed tasks.
*   **Task Modification:** Update a task's status to "complete," or change its priority and due date.
*   **Task Deletion:** Remove tasks that are no longer needed.
*   **Persistent Storage:** Automatically save all changes to a local file to ensure data integrity across sessions.
*   **Menu-Driven Interface:** A simple, numbered menu for easy navigation and operation.