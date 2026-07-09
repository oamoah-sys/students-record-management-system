# Technical Report

## Smart Student Record Management System

**Project Topic:** Smart Student Record Management System  
**Project Type:** Java Swing Desktop Application  
**Course:** INF811D Object Oriented Programming  
**Submission Date:** July 2026

---

## Table of Contents

1. Abstract
2. Introduction
3. Problem Statement
4. Aim and Objectives
5. Scope of the System
6. System Requirements
7. System Design
8. Object Oriented Programming Concepts Applied
9. Implementation Details
10. Testing and Validation
11. User Guide
12. Challenges and Solutions
13. Conclusion
14. Recommendations
15. References

---

## 1. Abstract

The Smart Student Record Management System is a Java Swing desktop application designed to help an administrator manage student records in a simple and organized way. The system stores student details, programme, level, contact information, attendance percentage, fee balance, course results, GPA, average score, risk level, and support recommendation.

The system is called smart because it does more than store records. It analyzes each student's academic performance, attendance, and fee balance, then classifies the student as Good Standing, Watch List, or High Risk. This helps school administrators identify students who may need academic support, counselling, attendance follow-up, or fee follow-up.

The project demonstrates Object Oriented Programming principles such as encapsulation, inheritance, polymorphism, abstraction, exception handling, collections, and event-driven programming.

---

## 2. Introduction

Schools need reliable systems for managing student information. Student records usually include personal details, programme, academic level, attendance, academic performance, and fee information. When these records are handled manually, it can be difficult to search, update, and analyze student progress quickly.

This project provides a desktop application that allows an administrator to manage student records through a graphical interface. The system uses Java Swing for the user interface and Java classes to represent real-world objects such as students, courses, and course results.

---

## 3. Problem Statement

Manual student record management may lead to the following challenges:

- Difficulty searching student records quickly.
- Repeated manual recording of student data.
- Poor tracking of academic performance.
- Lack of early warning for students with low scores or poor attendance.
- Difficulty combining academic, attendance, and fee data in one place.

The Smart Student Record Management System solves these problems by keeping student information in one application and generating a smart risk recommendation.

---

## 4. Aim and Objectives

### Aim

The aim of this project is to design and implement a Smart Student Record Management System using Java Swing and Object Oriented Programming.

### Objectives

1. Provide administrator login validation.
2. Add, update, search, and delete student records.
3. Record student programme, level, phone number, attendance, and fee balance.
4. Add course results for each student.
5. Convert raw scores to grades and grade points.
6. Calculate GPA and average score.
7. Generate smart risk status and recommendation.
8. Export student report information.
9. Demonstrate major OOP concepts in a working application.

---

## 5. Scope of the System

The system covers:

- Administrator login.
- Student record entry.
- Student record update.
- Student search.
- Student deletion.
- Course result entry.
- GPA calculation.
- Average score calculation.
- Attendance and fee tracking.
- Smart recommendation report.

The system uses in-memory storage. Data entered is available while the application is running. A future version may add database storage.

---

## 6. System Requirements

### Hardware Requirements

- Computer capable of running Java.
- At least 2 GB RAM.
- Keyboard and mouse.

### Software Requirements

- Java Development Kit 17 or later.
- Windows operating system.
- Git for version control.
- GitHub for repository hosting.

---

## 7. System Design

### 7.1 Package Structure

```text
src/com/oamoah/students/
  Main.java
  TestHarness.java
  exception/
  formatter/
  gui/
  model/
  service/
```

### 7.2 Main Packages

| Package | Purpose |
|---|---|
| `model` | Contains `Person`, `Student`, `Course`, `CourseResult`, and `Grade`. |
| `service` | Contains authentication, repository, and smart analytics logic. |
| `formatter` | Converts student data into a readable report. |
| `exception` | Contains custom validation exception. |
| `gui` | Contains Java Swing screens and interface styling. |

### 7.3 System Flow

1. Administrator opens the application.
2. Administrator logs in.
3. Administrator adds or selects a student.
4. Administrator updates student details if needed.
5. Administrator records course results.
6. System calculates GPA and average score.
7. System generates risk level and recommendation.
8. Administrator exports report if required.

---

## 8. Object Oriented Programming Concepts Applied

### 8.1 Encapsulation

Class fields are private and accessed through methods. For example, `Student` protects programme, level, attendance, fee balance, and course results.

### 8.2 Inheritance

`Student` extends the abstract `Person` class. This allows the system to reuse common person details such as ID, name, and phone.

### 8.3 Polymorphism

The abstract method `getRole()` is defined in `Person` and implemented by `Student`.

### 8.4 Abstraction

`Person` is abstract because a general person should not be created directly in this system. The specific concrete object is `Student`.

### 8.5 Exception Handling

`InvalidInputException` is used for invalid entries such as blank names, invalid scores, negative fees, and wrong login details.

### 8.6 Collections

`ArrayList` stores the list of students and each student's course results.

### 8.7 Event Handling

Swing buttons and search fields use event listeners to add records, update records, delete records, search, add results, and export reports.

---

## 9. Implementation Details

| Class | Purpose |
|---|---|
| `Main` | Starts the application. |
| `MainFrame` | Provides login, dashboard, form, table, and report area. |
| `AppTheme` | Defines fonts, colors, and button styling. |
| `Person` | Abstract parent class for person details. |
| `Student` | Stores student details and course results. |
| `Course` | Stores course code, title, and credits. |
| `CourseResult` | Stores course score and grade. |
| `Grade` | Converts score to grade and grade point. |
| `StudentRepository` | Stores and searches student records. |
| `StudentAnalyticsService` | Generates risk level and recommendation. |
| `StudentReportFormatter` | Produces a readable student report. |

---

## 10. Testing and Validation

The project includes `TestHarness.java` for checking calculation and smart recommendation logic.

Run:

```powershell
.\test.bat
```

Expected output includes:

```text
Student: Ama Ofori
Average Score: 79.0
GPA: 3.75
Risk Level: Good Standing
```

The system validates:

- Login details.
- Student ID.
- Student name.
- Programme.
- Level.
- Attendance range.
- Fee balance.
- Course code.
- Course score.

---

## 11. User Guide

### Login

```text
Username: admin
PIN: 1234
```

### Add Student

1. Enter ID, full name, phone, programme, level, attendance, and fee balance.
2. Click `Add`.

### Update Student

1. Select a student from the table.
2. Edit the details.
3. Click `Update`.

### Add Result

1. Select a student.
2. Enter course code, title, credit hours, and score.
3. Click `Add Result`.

### Export Report

1. Select a student.
2. Click `Export Report`.
3. Choose where to save the text report.

---

## 12. Challenges and Solutions

| Challenge | Solution |
|---|---|
| Keeping records organized | Used a repository class to manage students. |
| Showing OOP clearly | Used `Person` and `Student` inheritance. |
| Preventing wrong data | Used custom validation exceptions. |
| Adding smart behavior | Added an analytics service for risk level and recommendation. |
| Making the app easy to run | Added `run.bat` and `test.bat`. |

---

## 13. Conclusion

The Smart Student Record Management System demonstrates how Java and Object Oriented Programming can be used to build a useful school record application. It manages student details, course results, attendance, and fee balances while also providing smart risk analysis.

The project applies encapsulation, inheritance, polymorphism, abstraction, exception handling, collections, and event-driven programming in a practical desktop application.

---

## 14. Recommendations

Future improvements may include:

1. Adding database storage.
2. Adding user roles for admin, teacher, and accountant.
3. Exporting reports directly to PDF.
4. Adding charts for performance trends.
5. Adding guardian SMS or email alerts.
6. Adding backup and restore support.

---

## 15. References

1. Oracle Java Swing Documentation.
2. Oracle Java Platform Documentation.
3. INF811D Object Oriented Programming course material.
4. Project source code for Smart Student Record Management System.
