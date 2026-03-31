# University Course Management System (UCMS)

This is a Java-based console application built to handle course management and student enrollment at universities effectively. The project demonstrates the usage of core concepts of **Object-Oriented Programming (OOP)**, **File Handling**, **Modular Design**, and **Data Persistence**.

![Application Output](output.png)

---

## Project Overview
The system allows administrators and students to interact with university data efficiently. It replaces manual record-keeping with a digital solution that:
* **Adds new courses** to the curriculum.
* **Stores data permanently** using file handling (`courses.txt`).
* **Displays fee structures** clearly.
* **Simulates student enrollment** workflows.

Data is saved automatically, ensuring persistence across application restarts.

---

## Key Features

### 1. Course Management Module
* Add new courses with specific IDs, Names, and Fees.
* Validates course data to ensure integrity.
* Lists all available courses in a formatted console view.

### 2. Student Enrollment Module
* Simulates student detection and enrollment events.
* Processes course registration automatically.
* Calculates and displays pending fee details.

### 3. Persistent Storage (File I/O)
* All course data is written to `courses.txt`.
* Data is appended safely without overwriting existing records.
* Demonstrates the use of `FileWriter` and `IOException` handling.

### 4. Modular Architecture
* Built using strict OOP principles:
    * **Inheritance:** `Student` extends `User`.
    * **Encapsulation:** Private fields with public getters/setters.
    * **Separation of Concerns:** Distinct classes for Logic (`CourseManager`), Data (`Course`), and Storage (`FileManager`).

---

## Tech Stack
* **Language:** Java (JDK 17+)
* **Concepts:** OOP, Collections Framework (ArrayList), Exception Handling, File I/O.
* **Tools:** VS Code, Git/GitHub.

---

## Project Structure

```text
src/
 └── com/university/management/
      ├── Main.java           // Entry point & workflow simulation
      ├── Course.java         // Data model for Courses
      ├── Student.java        // Data model for Students (inherits User)
      ├── User.java           // Parent class for actors
      ├── CourseManager.java  // Business logic (Add/List courses)
      └── FileManager.java    // File persistence logic
courses.txt                   // Data storage file
README.md                     // Project documentation
statement.md                  // Problem statement & requirements
Project_Report.md             // Detailed project report with reflections
```
---

## Installation & How to Run

1. Clone the Repository

```bash
git clone https://github.com/Dipansh-Bareja-AI/University-Course-System.git
cd University-Course-System
```

2. Compile the Source Code

```bash
javac src/com/university/management/*.java
```

3. Run the Application

```bash
java -cp src com.university.management.Main
```

---

## Testing Instructions

To verify the system works correctly, follow these steps:

1. **Launch the Application:** Run `Main.java` from the `src` directory.
   - Expected: Console displays "University Course Management System" header and lists all available courses.

2. **Verify Course Display:** Check that all 14 courses are listed with their IDs, names, and fees.
   - Expected: Courses like CSE2006, CSA2001, MAT1003, etc. are displayed with proper formatting.

3. **Student Enrollment Simulation:** Check the bottom of the console output.
   - Expected: Student "Dipansh Bareja" detected, enrollment success for CSE2006, fee pending shown.

4. **Test Data Persistence:** After running, open `courses.txt` in your editor.
   - Expected: The file contains all courses that were added by the program.

---

## Future Enhancements

* User Authentication: Login systems for Admin vs. Student.
* Database Integration: replacing text files with MySQL/PostgreSQL.
* GUI: Implementing a graphical interface using JavaFX.
* Search Functionality: Finding courses by ID or Name.

---

## Author

Name : Dipansh Bareja

Registration Number : 24BAI10053

University: VIT Bhopal University

Course: Java Programming (flipped evaluation)