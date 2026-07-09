# Smart Student Record Management System

Java Swing desktop application for managing student records, academic results, attendance, fee balances, and smart risk recommendations.

## Login

- Username: `admin`
- PIN: `1234`

## Features

- Administrator login validation
- Add, update, search, and delete student records
- Record programme, level, phone number, attendance, and fee balance
- Add course results with score-to-grade conversion
- Calculate student GPA and average score
- Generate a smart risk level: Good Standing, Watch List, or High Risk
- Show automatic recommendations for student support
- Export a student report as a text file

## OOP Concepts Used

- Encapsulation: private fields with public methods in model classes
- Inheritance: `Student` extends abstract `Person`
- Polymorphism: `Person.getRole()` is implemented by `Student`
- Abstraction: abstract `Person` class hides shared person details
- Exception handling: `InvalidInputException` validates user input
- Collections: `ArrayList` stores students and course results
- Event handling: Swing action listeners drive the interface

## Project Structure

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

## Run on Windows

Double-click:

```text
run.bat
```

Or from PowerShell:

```powershell
.\run.bat
```

## Run Formula and Smart Risk Test

```powershell
.\test.bat
```

## Upload to GitHub

The local repository remote is set to:

```text
https://github.com/oamoah-sys/students-record-management-system.git
```

After signing in to the GitHub account with access to the repository, run:

```powershell
cd C:\Users\Administrator\Desktop\students-record-management-system
git status
git add .
git commit -m "Update student record system"
git push -u origin main
```

If Git says there is nothing to commit, run only:

```powershell
git push -u origin main
```
