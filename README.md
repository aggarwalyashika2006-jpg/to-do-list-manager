# ✅ To-Do List Manager with Local Storage

A Java-based console application that helps users create, manage, organize, and track their daily tasks with permanent local storage.

This project demonstrates Object-Oriented Programming principles, file handling, CRUD operations, collections, exception handling, and software design practices using Core Java.

---

# 📌 Project Overview

The **To-Do List Manager with Local Storage** is a task management application developed using Java.

The application allows users to:

- Create new tasks
- View all tasks
- Update existing tasks
- Delete tasks
- Change task status
- Organize tasks using priority and categories
- Search and filter tasks
- Sort tasks
- Store tasks permanently using local file storage

The data remains available even after closing the application because tasks are stored locally.

---

# 🎯 Problem Statement

Managing personal and professional tasks manually can become difficult when there are multiple deadlines, priorities, and responsibilities.

This project solves the problem by providing a simple digital task management system where users can efficiently organize their work and track progress.

---

# 💡 Objectives

- Build a practical Java application using OOP concepts
- Implement CRUD operations
- Understand file-based data persistence
- Practice modular software architecture
- Create a GitHub-ready portfolio project
- Develop a foundation for backend and enterprise application development

---

# 🚀 Features

## Core Features

✅ Add Task  
✅ View All Tasks  
✅ Update Task  
✅ Delete Task  
✅ Mark Task Completed  
✅ Mark Task Pending  
✅ Mark Task In Progress  
✅ Generate Unique Task ID  
✅ Save Tasks Locally  
✅ Load Tasks Automatically On Startup  


---

# 📋 Task Information

Each task contains:

- Task ID
- Title
- Description
- Notes
- Priority
- Category
- Status
- Due Date
- Created Date
- Updated Date
- Completed Date


---

# ⭐ Priority Management

Tasks can have different priority levels:

- LOW
- MEDIUM
- HIGH
- CRITICAL


---

# 📂 Task Categories

Tasks can be organized into categories:

- PERSONAL
- STUDY
- WORK
- HEALTH
- SHOPPING
- OTHER


---

# 🔄 Task Status Workflow

```
PENDING
    |
    ↓
IN_PROGRESS
    |
    ↓
COMPLETED
```

---

# 🔍 Search and Filter

The application supports:

## Search

- Search tasks by title
- Search tasks by task ID


## Filter

- Filter by status
- Filter by priority
- Filter by category


---

# 📊 Sorting

Tasks can be sorted using:

- Due Date
- Priority


---

# 📈 Dashboard Summary

The application provides task statistics:

- Total Tasks
- Completed Tasks
- Pending Tasks
- Overdue Tasks


Example:

```
========== DASHBOARD ==========

Total Tasks : 10
Completed   : 4
Pending     : 5
Overdue     : 1

===============================
```

---

# 💾 Local Storage

The project uses Java Object Serialization for storing task data.

Storage location:

```
data/tasks.dat
```

Features:

- Automatic saving
- Automatic loading
- Backup recovery system
- Corrupted file handling


---

# 🏗️ Project Architecture

The project follows a layered architecture:

```
To-Do-List-Manager-Local-Storage

│
├── src
│
├── model
│     ├── Task.java
│     ├── TaskPriority.java
│     ├── TaskStatus.java
│     └── TaskCategory.java
│
├── service
│     └── TaskService.java
│
├── repository
│     └── FileTaskRepository.java
│
├── utility
│     ├── InputValidator.java
│     ├── LoggerUtility.java
│     ├── CSVTaskExporter.java
│     └── CSVTaskImporter.java
│
├── exception
│     ├── InvalidTaskException.java
│     └── StorageException.java
│
├── main
│     └── Main.java
│
├── data
│
├── outputs
│
├── logs
│
├── screenshots
│
└── docs
```

---

# 🛠️ Technologies Used

## Programming Language

- Java 25


## Concepts

- Object-Oriented Programming
- Collections Framework
- File Handling
- Serialization
- Exception Handling
- Date and Time API
- Lambda Expressions
- Stream API


## Tools

- VS Code
- Git
- GitHub


---

# 🧠 Java Concepts Implemented

## Classes and Objects

Used to represent real-world entities like tasks.

## Encapsulation

Task data is protected using private variables with getters and setters.

## Inheritance

Exception classes extend RuntimeException.

## Collections

ArrayList is used to store and manage tasks.

## Enums

Used for:

- Priority
- Category
- Status


## File Handling

Used for permanent data storage.

## Exception Handling

Handles invalid inputs and storage problems.


---

# 🔄 Application Workflow

```
Start Application

        ↓

Load Existing Tasks

        ↓

Display Menu

        ↓

User Performs Operation

        ↓

Update Task Data

        ↓

Save Changes

        ↓

Exit Application

        ↓

Reload Data Next Time
```

---

# 📸 Screenshots

Add screenshots here:

```
screenshots/

1. Main Menu
2. Add Task
3. View Tasks
4. Update Task
5. Completed Task
6. Dashboard
7. CSV Export
8. Restart Data Loading
```

---

# ▶️ How To Run

## Using Command Line


Compile:

```
javac -d out src/model/*.java src/service/*.java src/repository/*.java src/utility/*.java src/exception/*.java src/main/*.java
```


Run:

```
java -cp out main.Main
```


---

# 🖥️ Sample Menu

```
=================================
        TASK MANAGER MENU
=================================

1. Add Task
2. View All Tasks
3. Update Task
4. Delete Task
5. Mark Completed
6. Mark Pending
7. Mark In Progress
8. Search Task
9. Filter Tasks
10. Sort Tasks
11. Dashboard Summary
12. Export Tasks To CSV
13. Import Tasks From CSV
14. Save & Exit

=================================
```

---

# 📄 CSV Support

The project supports exporting and importing tasks.

Export location:

```
outputs/tasks_export.csv
```

Example:

```
Task ID,Title,Priority,Category,Status,Due Date

1,Complete Java Project,HIGH,STUDY,PENDING,2026-08-01
```

---

# 🧪 Testing

The application was tested for:

✅ Task creation  
✅ Empty input validation  
✅ Invalid dates  
✅ Task update  
✅ Task deletion  
✅ Status changes  
✅ Searching  
✅ Filtering  
✅ Sorting  
✅ File saving  
✅ File loading  
✅ CSV export/import  


---

# 🔮 Future Improvements

Future versions can include:

- Java Swing GUI
- JavaFX dashboard
- SQLite database
- JSON storage
- User authentication
- Password encryption
- Task reminders
- Calendar integration
- Cloud synchronization
- Mobile application


---

# 📚 Learning Outcomes

Through this project, I learned:

- Designing Java applications using OOP principles
- Creating modular software architecture
- Working with file persistence
- Handling exceptions professionally
- Implementing CRUD operations
- Using Java collections effectively
- Building a complete software project lifecycle


---

# 👩‍💻 Author

**Yashika Aggarwal**

B.Tech Computer Science Student

---

# ⭐ Project Status

✅ Completed Core Java Version

Future enhancements planned.

---

If you find this project useful, consider giving it a ⭐ on GitHub.
