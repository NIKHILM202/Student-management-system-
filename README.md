# Student Management System

A beginner-friendly **pure Java** console application for managing student records. It uses object-oriented programming, collections, input validation, exception handling and file handling. No MySQL, SQL, JDBC or external database is required.

## Features

- Add a student record
- View all student records
- Search for a student by ID
- Update student details
- Delete a student record with confirmation
- Validate names, email addresses, courses and age
- Prevent duplicate email addresses
- Save records locally so they remain available after the application closes
- Unit tests for validation and file-based CRUD operations

## Technology Stack

- Java 17+
- Java Collections Framework
- Java File I/O (NIO)
- Maven
- JUnit 5
- Git and GitHub

## Project Structure

```text
student-management-system/
├── data/                         # Created automatically when records are saved
│   └── students.txt              # Local student data (not committed to Git)
├── src/
│   ├── main/java/com/nikhil/sms/
│   │   ├── Main.java
│   │   ├── dao/StudentDAO.java
│   │   ├── model/Student.java
│   │   └── util/StudentValidator.java
│   └── test/java/com/nikhil/sms/
│       ├── dao/StudentDAOTest.java
│       └── util/StudentValidatorTest.java
├── .gitignore
├── pom.xml
└── README.md
```

## Prerequisites

1. JDK 17 or later
2. Apache Maven 3.8+
3. An IDE such as Visual Studio Code or IntelliJ IDEA (optional)

Check Java and Maven:

```bash
java -version
mvn -version
```

## Setup and Run

### 1. Clone the repository

```bash
git clone https://github.com/NIKHILM202/Student-management-system-.git
cd Student-management-system-
```

### 2. Run the tests

```bash
mvn clean test
```

### 3. Start the application

```bash
mvn exec:java "-Dexec.mainClass=com.nikhil.sms.Main"
```

The application creates `data/students.txt` automatically the first time you add a student. You do not need to create the file yourself.

## Menu

```text
==================================
     STUDENT MANAGEMENT SYSTEM
==================================

1. Add student
2. View all students
3. Search student by ID
4. Update student
5. Delete student
0. Exit
Choose an option:
```

## How Data Is Stored

Student records are saved in a local text file at `data/students.txt`. The application creates the folder and file automatically. Text fields are encoded before being written so punctuation and special characters do not break the record format.

The data file is excluded from Git to keep your personal test records out of the public repository. Each user gets their own local data file.

## Concepts Demonstrated

- Classes, objects, constructors and encapsulation
- Separation of model, data-access and utility layers
- CRUD (Create, Read, Update, Delete)
- ArrayList and Java Streams
- File handling with `java.nio.file`
- Input validation and exception handling
- Maven project structure and dependency management
- JUnit unit testing
- Git version control

## Future Improvements

- Add a graphical user interface
- Add sorting and search by name or course
- Export student records to CSV
- Add a REST API using Spring Boot

## Author

**Nikhil M**  
GitHub: [@NIKHILM202](https://github.com/NIKHILM202)

---

Created as a Java learning and placement portfolio project.
