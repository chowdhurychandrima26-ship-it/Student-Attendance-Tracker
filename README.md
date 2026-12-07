# Student Attendance Tracker

A Java-based Student Attendance Tracker developed using **Object-Oriented Programming (OOP)** concepts. This project provides two different interfaces: a Terminal (Console) Version and a Graphical User Interface (GUI) Version.

Both versions allow users to manage students, track attendance, and generate attendance reports.

## Project Versions

### 1. Terminal Version (Console-Based)
The terminal version provides a menu-driven interface through the command line.

**Main Class:** `Main.java`

**Features:**
- User Registration and Login
- Forgot Password System
- OTP Verification
- Add and View Students
- Mark Student Attendance
- View Attendance Records
- Attendance Dashboard
- Monthly Attendance Reports
- File Handling for Data Storage

### 2. GUI Version (Graphical User Interface)
The GUI version provides a user-friendly graphical interface developed using Java Swing.

**Main Class:** `MainGUI.java`

**Features:**
- Graphical Login and Registration
- Forgot Password System
- OTP Verification
- Student Management
- Attendance Management
- Attendance Records in Table Format
- Monthly Attendance Reports
- Attendance Analytics
- Modern and Consistent UI Design

## Technologies Used

- Java
- Java Swing (GUI)
- Object-Oriented Programming (OOP)
- File Handling
- ArrayList
- Exception Handling
- Java Date and Time API

## Project Structure

```text
StudentAttendanceTracker/
│
├── Main.java
├── MainGUI.java
│
├── Attendance.java
├── AttendanceManager.java
├── AttendanceGUI.java
│
├── Dashboard.java
├── DashboardGUI.java
│
├── LoginGUI.java
├── StudentGUI.java
├── MainGUI.java
│
├── Student.java
├── User.java
├── Person.java
│
├── UserManager.java
├── FileManager.java
├── OTPManager.java
│
├── StudentRegistration.java
├── MarkAttendance.java
│
├── EmailValidator.java
├── PhoneValidator.java
├── PasswordValidator.java
│
├── UITheme.java
│
├── students.txt
├── attendance.txt
├── users.txt
│
└── bin/
```

## How to Run

### Requirements
- Java Development Kit (JDK 8 or later)
- Any Java IDE (VS Code, IntelliJ IDEA, or Eclipse) or Command Prompt/Terminal.

### Compile the Project

Open a terminal inside the project folder and run:

```bash
javac -d bin *.java
```

### Run Terminal Version

```bash
java -cp bin Main
```

### Run GUI Version

```bash
java -cp bin MainGUI
```

## Data Storage

The project uses text files to store information:

- `students.txt` – Student information
- `attendance.txt` – Attendance records
- `users.txt` – User account information

Data is managed using Java File Handling.

## Key Highlights

- Two different application interfaces in one project.
- Demonstrates Object-Oriented Programming concepts.
- Prevents duplicate student IDs and attendance entries.
- Includes input validation and exception handling.
- Supports persistent data storage using text files.
- Provides attendance summaries and analytical reports.

## Project Objective

The main objective of this project is to develop a simple and practical Student Attendance Management System while demonstrating Java programming, Object-Oriented Programming, GUI development, and file handling concepts.

---

**Project Name:** Student Attendance Tracker  
**Language:** Java  
**Interfaces:** Terminal & GUI  
**Developed for:** Java and Object-Oriented Programming Learning# Student-Attendance-Tracker
