# Project Report: University Course Management System (UCMS)

**Author:** Dipansh Bareja
**Registration Number:** 24BAI10053
**University:** VIT Bhopal University
**Course:** Programming in Java

---

## 1. Problem Statement

Manual course registration and fee management in universities are often inefficient, error-prone, and time-consuming. Librarians and administrators struggle to maintain up-to-date records of available courses and their respective fees using paper-based methods or disconnected spreadsheets.

Students face challenges when trying to find accurate information about available courses, and the enrollment process lacks transparency and real-time feedback. This problem is observed daily in educational institutions where administrative overhead reduces productivity.

---

## 2. Proposed Solution

The **University Course Management System (UCMS)** is a digital solution that automates the tracking of course offerings. It provides a centralized platform where administrators can add new courses and students can view the complete curriculum along with accurate fee details.

The system features:
- A **console-based simulation** demonstrating course management workflow
- **Persistent data storage** using file I/O
- **Automated course enrollment simulation** with fee display
- **Modular architecture** following OOP principles

---

## 3. Key Decisions Made

### Why Java?
Java was chosen as the programming language because:
- It is the core focus of this course (Programming in Java)
- Java's strong OOP support (classes, inheritance, encapsulation) aligns with maintaining clean, scalable code
- Platform independence allows the application to run on any system with JVM

### Why ArrayList Instead of Arrays?
I chose `ArrayList` from the Java Collections Framework instead of primitive arrays because:
- **Dynamic sizing:** ArrayList grows automatically, whereas arrays have fixed sizes
- **Built-in methods:** Methods like `add()`, `get()`, and iteration support simplify code
- **Maintainability:** Easier to manage a dynamic list of courses without worrying about array index bounds

### Why File I/O Instead of a Database?
For this project scope, file-based persistence was selected because:
- **Simplicity:** No external dependencies or database setup required
- **Portability:** The data file (`courses.txt`) can be easily shared and inspected
- **Learning focus:** Demonstrates Java's `FileWriter` and `IOException` handling without overcomplicating the project
- **Sufficient for scale:** For a small university system prototype, text file storage meets the requirements

---

## 4. Challenges Faced

### Challenge 1: Handling IOException During File Operations
When implementing the `FileManager` class, I encountered difficulties with proper exception handling. Initially, the program would crash if the file couldn't be created. I learned to use `try-catch` blocks effectively and understood the importance of closing file streams to prevent resource leaks.

### Challenge 2: Structuring the Workflow Simulation
While designing the main program flow, I faced decisions about how to demonstrate the system's capabilities effectively. I needed to balance showing enough functionality (adding courses, listing them, simulating enrollment) while keeping the code readable. This taught me the importance of planning program flow before coding.

### Challenge 3: Designing Modular Code
Separating concerns between `Course`, `CourseManager`, and `FileManager` required careful thought about which class should handle which responsibility. I refactored the code multiple times to achieve clean separation, ultimately improving code readability and maintainability.

---

## 5. What I Learned

### Object-Oriented Programming (OOP)
This project reinforced my understanding of:
- **Inheritance:** The `Student` class extends `User`, demonstrating code reuse
- **Encapsulation:** Private fields with public getters protect data integrity
- **Abstraction:** Each class has a single, well-defined responsibility

### File Handling in Java
I gained practical experience with:
- Writing data to files using `FileWriter`
- Appending data without overwriting using the append mode
- Proper exception handling with `IOException`

### Console Output Design
Implementing the console-based simulation taught me:
- How to structure program output for clarity and readability
- Using formatted strings to display data consistently
- The importance of section headers and separators for user experience

### Software Development Practices
- Using **Git/GitHub** for version control demonstrated the importance of tracking changes
- Writing a clear **README** helped me communicate my project effectively
- Creating a **modular architecture** made the code easier to understand and extend

---

## 6. Scope and Future Enhancements

### Current Scope
- **Target Users:** University Administrators and Students
- **Domain:** Education Technology (EdTech)
- **Core Functionality:** Adding courses, viewing courses, simulating enrollment, persistent storage

### Future Enhancements
- **User Authentication:** Implementing login systems for Admin vs. Student roles
- **Database Integration:** Replacing text files with MySQL/PostgreSQL for larger datasets
- **GUI Implementation:** Using JavaFX for a graphical interface
- **Search Functionality:** Finding courses by ID or Name
- **Fee Payment Module:** Tracking and processing student payments

---

## 7. Conclusion

The University Course Management System successfully demonstrates the application of Java programming concepts to solve a real-world problem. Through this project, I have strengthened my understanding of OOP principles, file handling, and console-based applications. The challenges faced during development provided valuable learning experiences that will benefit my future programming endeavors.

---

*This report was prepared as part of the BYOP (Bring Your Own Project) submission for the Programming in Java course.*
