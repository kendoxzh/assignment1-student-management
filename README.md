# assignment1-student-management

An Object-Oriented Programming assignment in Java (`Java1`) implementing `Student` encapsulation, fixed-capacity course enrollment in `Course`, and static array analytics methods in `Main`.

## Project Structure

- `src/Student.java` - represents a student (`id`, `name`, `major`, `gpa`, `credits`) with getters/setters, GPA and credit updates, honors check (`isHonors()`), and `toString()`.
- `src/Course.java` - manages a course (`courseName`, `instructor`, `Student[] students` array) with `addStudent(Student s, int index)`, `courseAverageGPA()`, `highestCreditStudent()`, and `toString()`.
- `src/Main.java` - creates sample `Student` and `Course` instances, prints course metrics, and tests static array helper methods (`findTopStudentByGpa`, `countHonorsStudents`, `findStudentByID`).

## How to Compile and Run
1. Open the `Java1` project in IntelliJ IDEA.
2. Ensure `src` is marked as a Sources Root and a JDK is selected in **File -> Project Structure -> Project**.
3. Open `src/Main.java` and run `main` via the green run gutter icon.

## Program Output
![Console Output](docs/screenshots/output.png)
## Reflection

Working on this assignment helped me practice designing classes in Java, encapsulating fields with private access modifiers and validation in setters, and managing a fixed-size Student[] array inside Course alongside static array helper methods in Main. The main challenges were keeping method names and array identifiers consistent across files and formatting Markdown sections and image paths cleanly. Using encapsulation and OOP principles keeps data validation in one place, separates student and course responsibilities, and makes the code easier to read and extend.

### Terminal (from `src`)
```bash
javac *.java
java Main

