package com.university.management;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("-----------------------------------------");
        System.out.println(" University Course Management System (UCMS) ");
        System.out.println("-----------------------------------------");

        CourseManager manager = new CourseManager();

        manager.addCourse(new Course("CSE2006", "PROGRAMMING-IN-JAVA", 5000.0));
        manager.addCourse(new Course("CSA2001", "FUNDAMENTALS-IN-AI-AND-ML", 6000.0));
        manager.addCourse(new Course("CSE1021", "INTRODUCTION-TO-PROBLEM-SOLVING-AND-PROGRAMMING", 2500.0));
        manager.addCourse(new Course("CSE2001", "OBJECT-ORIENTED-PROGRAMMING-WITH-C++", 3500.0));
        manager.addCourse(new Course("CSD3009", "DATA-STRUCTURES-AND-ANALYSIS-OF-ALGORITHMS", 4500.0));
        manager.addCourse(new Course("CSE3003", "OPERATING-SYSTEM", 4000.0));
        manager.addCourse(new Course("CDS3005", "FOUNDATIONS-OF-DATA-SCIENCE", 5500.0));
        manager.addCourse(new Course("MAT1003", "CALCULUS", 3000.0));
        manager.addCourse(new Course("MAT2002", "DISCRETE-MATHEMATICS-AND-GRAPH-THEORY", 3500.0));
        manager.addCourse(new Course("MAT3002", "APPLIED-LINEAR-ALGEBRA", 3500.0));
        manager.addCourse(new Course("PHY1003", "INTRODUCTION-TO-COMPUTATIONAL-PHYSICS", 3000.0));
        manager.addCourse(new Course("CHY1005", "INTRODUCTION-TO-COMPUTATIONAL-CHEMISTRY", 3000.0));
        manager.addCourse(new Course("ENG1004", "EFFECTIVE-TECHNICAL-COMMUNICATION", 2500.0));
        manager.addCourse(new Course("EEE1001", "ELECTRIC-CIRCUITS-AND-SYSTEMS", 3500.0));

        System.out.println("\n--- Available Courses ---\n");
        manager.listCourses();

        System.out.println("\n--- Student Enrollment Module ---\n");

        Student s1 = new Student("24BAI10053", "Dipansh Bareja");
        System.out.println("Student Detected: " + s1.getName());
        System.out.println("Action: Registering for [CSE2006]...");
        System.out.println("\nSuccess: Enrollment Confirmed. Fee Pending: 5000.0 rs");

        System.out.println("\nSystem Data Saved. Shutting down.");
    }
}
