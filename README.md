# Assignment 1: Student Management System

**Name:** Ayagul Zhumadil

## A. Project Overview

This is a simple Java program that works with students and courses. It has three classes:

- **Student** - keeps the data of one student.
- **Course** - keeps a list (array) of students.
- **Main** - runs the program and shows the results.

In this project I used: variables, conditions, loops, arrays, classes, constructors, encapsulation (private fields with getters and setters), and composition (a Course has Students).

## B. Class Descriptions

### Student

Private fields: `name`, `id`, `major`, `gpa`, `credits`.

Constructor: `Student(name, id, major)`. It sets `gpa = 0.0` and `credits = 0`.

Methods:
- getters and setters for all fields (setters check for wrong data)
- `addCredits(int c)` - adds credits
- `updateGPA(double newGPA)` - sets the GPA (must be 0.0 to 4.0)
- `isHonors()` - true if GPA is 3.5 or more
- `toString()` - shows the student as text

### Course

Private fields: `courseName`, `instructor`, `students[]`.

Constructor: `Course(courseName, instructor, size)`. It makes the array of students.

Methods:
- `addStudent(Student s, int index)` - puts a student in the array (checks the index)
- `courseAverageGPA()` - returns the average GPA
- `highestCreditStudent()` - returns the student with the most credits
- `toString()` - shows a course summary

**Composition:** The Course class has an array of Student objects inside it. So a course is made of students.

### Main

Creates 5 students, changes their GPA and credits, prints them, and makes a course. It also has three static methods:
- `getTopStudent(Student[] arr)` - student with the highest GPA
- `countHonors(Student[] arr)` - number of honors students
- `totalCredits(Student[] arr)` - sum of all credits

## C. How to Compile and Run

```
cd src
javac *.java
java Main
```

## D. Screenshots

![Program output](docs/screenshots/output1.png)

Output:

```
Students
Student{name='Ayagul Zhumadil', id=S001, major=Big Data Analysis, gpa=3.5, credits=60, honors=true}
Student{name='Kairat Nurtas', id=S002, major=Cyber Security, gpa=3.7, credits=36, honors=true}
Student{name='Tolegali Toreali', id=S003, major=Media Technology, gpa=2.7, credits=35, honors=false}
Student{name='Erke Esmahan', id=S004, major=Electronic Engineering, gpa=3.9, credits=40, honors=true}
Student{name='Aikyn Tolepbergen', id=S005, major=Software Engineering, gpa=2.8, credits=24, honors=false}

Course
Course{name='Object-Oriented Programming', instructor='Aidynkyzy Aidana', students=5/5}
Average GPA: 3.32
Highest-credit student: Ayagul Zhumadil (60 credits)

Array Processing
Top GPA student: Erke Esmahan (3.9)
Honors students: 3
Total credits: 195

Error Handling
Caught: GPA must be between 0.0 and 4.0
Caught: Invalid index: 10
```

## E. Reflection

In this assignment I learned how to use classes and objects together. I learned that private fields with getters and setters keep the data safe. For example, the GPA setter does not allow a value like 5.0. I also learned how composition works: the Course class holds an array of Student objects. I practiced loops and arrays, and how to use Git and GitHub with commits.

It was hard to set up IntelliJ. The JDK did not work at first, and my Windows username has Cyrillic letters, so Java could not read the path. I had to fix the settings to make it run. In the code, I had to remember that empty places in the array are `null`, so I check for `null` in every loop.

Encapsulation and OOP make the code cleaner and safer. Each class takes care of its own data, and if I need to change a rule, I change it in only one place.