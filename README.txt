# Task Manager – Console Application (Core Java)

A simple yet powerful **Task Manager / To-Do List** application built using **pure Core Java**.
The app runs in the terminal and allows users to add, view, complete, delete, and search tasks — with **persistent file storage** so tasks remain saved even after the program is closed.

---

## Features

* Add new tasks with title and description
* Auto-generated unique task IDs
* Mark tasks as completed
* Delete tasks by ID
* View all tasks with status indicator
* View only completed tasks
* Search tasks by keyword (title/description)
* Tasks are automatically saved to a local text file (`tasks.txt`)
* Tasks are loaded automatically when the application starts

---

## Tech Stack & Concepts Used

| Concept            | Usage                                                          |
| ------------------ | -------------------------------------------------------------- |
| Core Java          | Entire project                                                 |
| OOP                | `Task`, `TaskManager`, `Main`                                  |
| Encapsulation      | Private fields + public methods                                |
| Collections        | `ArrayList<Task>`                                              |
| File I/O           | `BufferedReader`, `BufferedWriter`, `FileReader`, `FileWriter` |
| CLI input handling | `Scanner`                                                      |
| Exception handling | Invalid input & file handling                                  |

---

## Project Structure

```
src/
└── task_manager/
    ├── Task.java
    ├── TaskManager.java
    └── Main.java
tasks.txt   ← created automatically on exit
```

---

## 🧪 How to Run the Program

### 1. Compile

```bash
javac src/task_manager/*.java
```

### 2. Run

```bash
java -cp src task_manager.Main
```

### 3. Follow the menu

```
1) Add task
2) Delete task
3) Mark task completed
4) View all tasks
5) View completed tasks
6) Search tasks
7) Exit (this saves tasks to file)
```

---

## Example Output

```
=== Task Manager ===
1) Add task
2) Delete task
3) Mark task completed
4) View all tasks
5) View completed tasks
6) Search tasks
7) Exit
```

Printed task format:

```
[3] ( ) 07:30 AM | Study | DSA Revision
[5] (x) 09:00 PM | Workout | 30-minute session completed
```

---

## What This Project Demonstrates (Interview Value)

* Able to design and build real software instead of tutorial clones
* Strong command of Core Java fundamentals
* Clean separation of concerns (model, logic, UI)
* Ability to implement persistent storage
* Working with data structures and user inputs
* Production-ready thinking (error handling, structure, readability)

---

## Potential Future Enhancements

* Convert file storage to MySQL database
* Add GUI or Web UI
* Convert to REST API using Spring Boot
* Mobile app reminder system
* Export/import tasks to JSON

---

##Author

**Teja Budati**

---

## ⭐ Support

If you like this project, consider giving it a ⭐ on GitHub.
It helps the repo grow and makes the project more visible to recruiters.