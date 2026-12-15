# Student Management System

Assignment 1 for the Object-Oriented Programming (Java) course.

## A. Project Overview

This project is a small student management system written in Java.
It stores information about students, puts them into a course and calculates
results: the average GPA, the student with the most credits, the top student
by GPA, the number of honors students and the total credits.
The program also checks the data and shows an error when it is invalid.

Topics used in the project:
- classes and objects (Student, Course)
- constructors (Student starts with GPA = 0.0 and credits = 0)
- encapsulation (private fields, getters and setters with validation)
- arrays of objects (Student[] in Main and in Course)
- loops and conditions (for loops over arrays, if checks for invalid data)
- composition (Course contains an array of Student objects)
- static methods (getTopStudent, countHonors, totalCredits)

## B. Class Descriptions

### Student
Describes one student.

- Fields: name, id, major (String), gpa (double), credits (int). All fields are private.
- Constructor: takes name, id and major. GPA starts at 0.0 and credits at 0.
- Getters and setters: give access to the private fields. Setters check the data:
  name, id and major can't be empty, credits can't be negative.
- addCredits(int c): adds credits, only positive numbers are allowed.
- updateGPA(double newGPA): sets a new GPA if it is between 0.0 and 4.0.
- isHonors(): returns true if GPA is 3.5 or higher.
- toString(): returns all information about the student as text.

### Course
Describes a course with a fixed number of places for students.

- Fields: courseName, instructor (String) and students (Student[] array).
- Constructor: takes the course name, instructor and capacity, and creates an empty array of students.
- addStudent(Student s, int index): puts a student into the array. Shows an error
  if the student is null or the index is out of bounds.
- courseAverageGPA(): returns the average GPA of enrolled students. Empty places
  are skipped, and an empty course returns 0.0.
- highestCreditStudent(): returns the student with the most credits.
- toString(): returns the course name, instructor and number of enrolled students.

Composition: Course contains Student objects inside its array. A course is made of
students, and it uses their methods (getGpa, getCredits) to calculate results.

### Main
Runs the program:
1. Creates an array of 5 students and changes their GPA and credits.
2. Prints all students.
3. Creates a course, adds the students and prints the course results.
4. Runs the static methods:
   - getTopStudent(Student[] arr): finds the student with the highest GPA
   - countHonors(Student[] arr): counts students with GPA 3.5 or higher
   - totalCredits(Student[] arr): returns the sum of all credits
5. Shows error handling with invalid data.

## C. How to Compile and Run

From the terminal:
cd src
javac *.java
java Main

Or in IntelliJ IDEA: open the project and run Main.java.

## D. Screenshots

![Program output](docs/screenshots/output.png)


## E. Reflection

This assignment taught me stress resistance and patience. I learned that you
should never give up, even when something doesn't work the first time, and that
it is important to check your work several times before submitting it.

The hardest part for me was to build a clear and logical structure for the program
and to plan my time well, because the task had many parts and I needed to manage
them step by step. I also understood why fields should be private: it is about
safety, so other parts of the program can't change the original data directly.
All changes go through methods that check the values first.
