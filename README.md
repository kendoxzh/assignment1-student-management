# Student Management System

**Assignment 1 — Object-Oriented Programming (Java)**

## A. Project Overview

The Student Management System is a Java console application developed as part of the Object-Oriented Programming course.

The purpose of this project is to organize and manage student information in a structured and convenient way, making student data easy to access and process.

The application works with five predefined student records and allows the program to display their personal and academic information, including student ID, full name, major, GPA, and earned credits.

The system also provides functionality for managing students within a course and performing academic calculations.

**Main Features:**
- Display information about five students.
- Update student GPA and earned credits.
- Check whether a student qualifies for honors.
- Organize existing students into a course.
- Calculate the average GPA of a course.
- Find the student with the highest number of credits.
- Identify the student with the highest GPA.
- Count honors students.
- Calculate the total credits earned.
- Search for a student using their ID.
- Handle invalid data and array indexes.

## B. Learning Objectives

This project demonstrates the practical application of fundamental Java and OOP concepts:

- Classes and Objects
- Constructors and Methods
- Encapsulation and Data Hiding
- Getters and Setters
- Private and Public Access Modifiers
- Arrays of Objects
- Composition between Classes
- Loops and Conditional Statements
- Static Methods
- Basic Input Validation and Error Handling

## C. Class Descriptions

### 1. Student Class

The Student class represents an individual student and stores their personal and academic information.

**Private Fields:**

| Field | Type | Description |
|---|---|---|
| name | String | Student's full name |
| id | String | Unique student ID |
| major | String | Student's academic program |
| gpa | double | Current Grade Point Average |
| credits | int | Total earned credits |

**Constructor:**

The constructor accepts three parameters: name, ID, and major. GPA is initialized to `0.0`, while credits are initialized to `0`.

**Main Methods:**

| Method | Description |
|---|---|
| getName(), getId(), getMajor() | Return student information |
| Getters and Setters | Provide controlled access to private fields |
| addCredits(int c) | Adds credits if the provided value is positive |
| updateGPA(double newGPA) | Updates GPA if it is within the valid range of 0.0–4.0 |
| isHonors() | Returns true if GPA is 3.5 or higher |
| toString() | Returns a textual representation of student information |

### 2. Course Class

The Course class represents an academic course and manages an array of Student objects.

**Private Fields:**

| Field | Type | Description |
|---|---|---|
| courseName | String | Name of the course |
| instructor | String | Name of the instructor |
| student | Student[] | Array of students enrolled in the course |

**Constructor:**

The constructor accepts the course name, instructor name, and array capacity. It initializes an array for storing Student objects.

**Main Methods:**

| Method | Description |
|---|---|
| addStudent(Student s, int index) | Adds a student at a specified array index |
| courseAverageGPA() | Calculates the average GPA of enrolled students |
| highestCreditStudent() | Finds the student with the highest number of credits |
| toString() | Returns a summary of course information |
| getStudents() | Returns the array of students |

**Relationship Between Student and Course:**

The Course class contains an array of Student objects. This demonstrates the composition relationship covered in the assignment.

Students are created separately in the Main class and then added to the Course object.

### 3. Main Class

The Main class is the entry point of the application. It demonstrates how the Student and Course classes interact.

The program performs the following operations:

1. Creates five Student objects with predefined information.
2. Updates their GPA values and earned credits.
3. Stores all students in a Student array.
4. Displays student information using the `toString()` method.
5. Creates an Object-Oriented Programming course.
6. Adds all five students to the course.
7. Displays the course summary and calculates its average GPA.
8. Finds the student with the highest number of credits.
9. Performs additional student array analysis.

**Static Methods for Student Array Processing:**

| Method | Description |
|---|---|
| getTopStudent(Student[] arr) | Returns the student with the highest GPA |
| countHonors(Student[] arr) | Counts students with a GPA of 3.5 or higher |
| totalCredits(Student[] arr) | Calculates the total credits earned by all students |
| findStudentByID(Student[] arr, String targetId) | Searches for a student using their ID |

The program also demonstrates basic error handling by testing invalid GPA values, negative credits, and an invalid course array index.

## D. Object-Oriented Programming Concepts

Several OOP principles were applied throughout the project.

**1. Encapsulation**

All fields in the Student and Course classes are declared as private. Getters and setters provide controlled access to these fields and help protect the internal data of objects.

**2. Composition**

The Course class contains an array of Student objects. This allows the course to manage multiple students and perform calculations using their academic information.

**3. Abstraction**

The program separates implementation details into individual classes and methods. For example, the Main class can calculate student statistics by calling methods such as `countHonors()` and `totalCredits()` without repeating their internal logic.

## E. How to Compile and Run

**Prerequisites:**
- Java Development Kit (JDK) installed.
- A Java-compatible IDE or terminal.

**Using the Terminal:**

1. Clone the repository:

```bash
git clone https://github.com/kendoxzh/assignment1-student-management.git
```

2. Navigate to the project directory:

```bash
cd assignment1-student-management
```

3. Navigate to the source directory:

```bash
cd src
```

4. Compile the Java files:

```bash
javac *.java
```

5. Run the application:

```bash
java Main
```

**Using IntelliJ IDEA:**

1. Open the project in IntelliJ IDEA.
2. Navigate to the `src` directory.
3. Open `Main.java`.
4. Run the `main()` method.

## F. Project Structure

```text
assignment1-student-management/
│
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
│
├── docs/
│   └── screenshots/
│
├── .gitignore
└── README.md
```

## G. Screenshots

The following screenshots demonstrate the functionality of the application.

![Student Information](docs/screenshots/output.png)

## H. Reflection

Working on this assignment helped me better understand how Object-Oriented Programming can be used to organize and structure a Java application.

I decided to separate the program into different classes so that each class would have its own responsibility. This made the code easier to read, understand, and modify. One of the main challenges I faced was creating methods and understanding how different classes interact with each other.

Through this assignment, I learned how to separate data and functionality using classes and objects. I also gained practical experience with encapsulation, constructors, getters and setters, and arrays of objects. This project helped me understand how OOP principles make programs more organized and maintainable.

