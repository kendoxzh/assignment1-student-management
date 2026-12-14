# assignment1-student-management
# Assignment 1: Student & Course Management System (Java OOP)

An Object-Oriented Programming assignment in Java (`Java1`) implementing `Student` encapsulation, fixed-capacity course enrollment in `Course`, and static array analytics methods in `Main`.

## Project Structure

- `src/Student.java` - represents a student (`id`, `name`, `major`, `gpa`, `credits`) with getters/setters, GPA and credit updates, honors check (`isHonors()`), and `toString()`.
- `src/Course.java` — manages a course (`courseName`, `instructor`, `Student[] students` array) with `addStudent(Student s, int index)`, `courseAverageGPA()`, `highestCreditStudent()`, and `toString()`.
- `src/Main.java` — creates sample `Student` and `Course` instances, prints course metrics, and tests static array helper methods (`findTopStudentByGpa`, `countHonorsStudents`, `findStudentByID`).

## How to Compile and Run

### IntelliJ IDEA
1. Open the `Java1` project in IntelliJ IDEA.
2. Ensure `src` is marked as a Sources Root and a JDK is selected in **File -> Project Structure -> Project**.
3. Open `src/Main.java` and run `main` via the green run gutter icon.

## Program Output
![Console Output](docs/output.png)

### Terminal (from `src`)
```bash
javac *.java
java Main