# Student Management System

## Assignment 1 - Object-Oriented Programming

## A. Project Overview

The Student Management System is a Java console application designed to manage student information and perform academic calculations.

The program demonstrates fundamental Java concepts and object-oriented programming principles, including:

- Classes and objects
- Constructors
- Encapsulation and data hiding
- Getters and setters
- Arrays of objects
- Composition between classes
- Loops and conditional statements
- Static methods
- Error handling

The application manages five students, calculates academic statistics, and validates incorrect input.

## B. Class Descriptions

### 1. Student Class

The Student class represents an individual student.

#### Private Fields

| Field | Data Type | Description |
|---|---|---|
| name | String | Full name of the student |
| id | String | Unique student ID |
| major | String | Academic program |
| gpa | double | Current GPA |
| credits | int | Total earned credits |

#### Constructor

The constructor accepts the student's name, ID, and major. GPA and credits are initially set to zero.

#### Methods

- Getters and setters provide controlled access to private fields.
- `addCredits(int c)` increases the number of earned credits.
- `updateGPA(double newGPA)` updates the student's GPA.
- `isHonors()` returns true if the GPA is at least 3.5.
- `toString()` returns the student's information as a string.

Encapsulation protects the student's data from unauthorized direct modification. GPA must be between 0.0 and 4.0, and credits cannot be negative.

### 2. Course Class

The Course class represents an academic course containing an array of Student objects.

#### Private Fields

| Field | Data Type | Description |
|---|---|---|
| courseName | String | Name of the course |
| instructor | String | Instructor name |
| students | Student[] | Array of student objects |

#### Constructor

The constructor accepts the course name, instructor name, and array size.

#### Methods

- `addStudent(Student s, int index)` inserts a student into the array.
- `courseAverageGPA()` calculates the average GPA of enrolled students.
- `highestCreditStudent()` returns the student with the highest number of credits.
- `toString()` returns a course summary.

The Course class demonstrates the has-a relationship between classes by containing an array of Student objects, as required by the assignment.

Invalid array indexes and null student objects are handled to prevent runtime errors.

### 3. Main Class

The Main class is the driver program of the application.

It creates five Student objects, updates their GPAs and credits, creates a Course object, and displays academic statistics.

The following static methods are implemented:

| Method | Purpose |
|---|---|
| getTopStudent() | Finds the student with the highest GPA |
| countHonors() | Counts students with a GPA of at least 3.5 |
| totalCredits() | Calculates the total number of earned credits |

### Program Results

| Student | GPA | Credits |
|---|---:|---:|
| Anna Smith | 3.8 | 30 |
| Alex Brown | 3.2 | 25 |
| John Wilson | 3.9 | 35 |
| Emma Davis | 3.6 | 40 |
| David Miller | 2.9 | 20 |

The calculated results are:

- Average GPA: 3.48
- Highest GPA student: John Wilson (3.9)
- Highest credit student: Emma Davis (40 credits)
- Number of honors students: 3
- Total credits: 150

### Error Handling

The program was tested using the following invalid values:

| Test | Input | Result |
|---|---|---|
| Invalid GPA | 5.0 | Invalid GPA |
| Negative credits | -10 | Invalid credits |
| Invalid array index | 10 | Invalid student index |

The program successfully rejects these invalid values and continues execution without crashing.

## C. Instructions to Compile and Run

### Requirements

- Java Development Kit (JDK) 21
- IntelliJ IDEA or another Java-compatible IDE
- Git

### Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Configure JDK 21 as the project SDK.
3. Open `src/Main.java`.
4. Run the main method.
5. View the results in the Run console.

### Using the Terminal

Open the terminal in the project directory and execute:

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

### Program Output and Error Handling

The screenshot below demonstrates student information, course statistics, array processing, and invalid input handling.

![Program Output](docs/screenshots/program-output.png)

## E. Reflection

During this assignment, I learned how Java classes and objects can represent real-world entities such as students and academic courses. I practiced using constructors, private fields, getters, setters, arrays, loops, and static methods. I also gained experience using Git to track changes and maintain an organized development process.

One challenge was implementing calculations and handling invalid data correctly. Formatting decimal values and placing validation tests inside the correct method were also important parts of the debugging process. Encapsulation helped protect the internal state of objects, while object-oriented programming made the code more organized, readable, and maintainable. This assignment helped me understand how separate classes can work together within a single application.