
# To-Do List App

A simple Android task management application developed using Kotlin. It helps users organize their daily activities by allowing them to add, edit, delete and complete tasks. All tasks are stored locally on the device.

## Project Description

The To-Do List App is designed to help users manage their daily tasks in an organized manner.

Users can add new tasks, view existing tasks, edit task names and delete tasks.

The application also allows users to mark tasks as completed using checkboxes.

RecyclerView is used to display tasks efficiently in a scrollable list.

Room Database provides local data storage so that tasks remain saved even after closing the application.

ViewBinding is used to access UI elements conveniently and safely.

## Technologies Used

- Kotlin
- XML Layouts
- RecyclerView
- ViewBinding
- Room Database
- SQLite
- Kotlin Coroutines
- Gradle
- KSP

## Core Features

- Add new tasks.
- View all saved tasks.
- Edit existing tasks.
- Delete tasks.
- Mark tasks as completed.
- Save tasks locally using Room Database.

## How to Run

### Requirements

- JDK 17 or newer
- Android SDK (Platform 36)
- Android phone with USB debugging enabled

### Windows

```bash
.\gradlew installDebug
```

### Linux / macOS

```bash
./gradlew installDebug
```

## Project Structure

- `MainActivity.kt` – Handles the main application screen and task operations.
- `Data.kt` – Contains the task entity, DAO and Room Database.
- `TaskAdapter.kt` – Displays tasks using RecyclerView.
- `activity_main.xml` – Defines the main screen layout.
- `item_task.xml` – Defines individual task item layouts.

## Team

- **Team Member 1:** Name (Roll Number)
- **Team Member 2:** Name (Roll Number)
- **Course:** Course Name
- **Semester:** Semester Number
- **Submission Date:** DD-MM-YYYY

