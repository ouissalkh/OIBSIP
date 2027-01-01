# Task 4 — Online Examination System (Java OOP)

A console-based **Online Examination System** built in **Java** using **Object-Oriented Programming (OOP)** principles as part of the **AICTE Oasis Infobyte Internship Program (OIBSIP)**.

## Features

- **User Authentication** with login and password (maximum 3 attempts).
- **Profile & Password Management** allowing students to update their full name and password securely.
- **Multiple-Choice Exam (MCQ)** with 5 Java/OOP questions.
- **Built-in Countdown Timer** (60 seconds) with **automatic submission** when time expires.
- **Instant Score Calculation** at the end of the exam.

## Project Structure

```text
Java-Task4-OnlineExamination/
├── src/
│   ├── Question.java     # Immutable MCQ question model
│   ├── User.java         # Student model with profile & password updates
│   ├── ExamSystem.java   # Auth, profile menu, quiz logic, timer & scoring
│   └── ExamMain.java     # Application entry point
└── README.md