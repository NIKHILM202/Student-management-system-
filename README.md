# Student Management System

A Java console application for managing student records using **Java 17, JDBC, Maven and MySQL**. The project demonstrates object-oriented programming, database connectivity, CRUD operations, input validation, exception handling and unit testing.

## Features

- Add a student record
- View all student records
- Search for a student by ID
- Update student details
- Delete a student record with confirmation
- Validate names, email addresses, courses and age
- Store records permanently in MySQL
- Use prepared statements to reduce SQL injection risk
- Unit tests for input validation

## Technology Stack

- Java 17
- MySQL 8+
- JDBC
- Maven
- JUnit 5
- Git and GitHub

## Project Structure

```text
student-management-system/
├── database/
│   └── schema.sql
├── src/
│   ├── main/
│   │   ├── java/com/nikhil/sms/
│   │   │   ├── Main.java
│   │   │   ├── dao/StudentDAO.java
│   │   │   ├── model/Student.java
│   │   │   └── util/
│   │   │       ├── DBConnection.java
│   │   │       └── StudentValidator.java
│   │   └── resources/
│   │       └── db.properties.example
│   └── test/java/com/nikhil/sms/util/
│       └── StudentValidatorTest.java
├── .gitignore
├── pom.xml
└── README.md
```

## Prerequisites

Install the following before running the application:

1. JDK 17 or later
2. MySQL Server 8 or later
3. Apache Maven 3.8+
4. An IDE such as Visual Studio Code or IntelliJ IDEA

Check Java and Maven installation:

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

### 2. Create the database

Open MySQL Workbench or the MySQL command line and execute the SQL in `database/schema.sql`.

### 3. Configure database credentials

Copy `src/main/resources/db.properties.example` to a new file named `db.properties` in the same folder.

Edit `db.properties` with your local MySQL username and password:

```properties
db.url=jdbc:mysql://localhost:3306/student_management
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

**Security:** The real `db.properties` file is ignored by Git. Never commit your database password.

### 4. Build and test

```bash
mvn clean test
```

### 5. Run the application

```bash
mvn exec:java -Dexec.mainClass="com.nikhil.sms.Main"
```

If Maven reports that the exec plugin is unavailable, run the main class from your IDE after importing the project as a Maven project.

## Database Design

The application uses one table named `students`:

| Column | Type | Description |
|---|---|---|
| id | INT, primary key, auto increment | Unique student ID |
| name | VARCHAR(100) | Student name |
| email | VARCHAR(150), unique | Student email |
| course | VARCHAR(100) | Course name |
| age | INT | Student age |
| created_at | TIMESTAMP | Record creation time |

## Concepts Demonstrated

- Classes, objects, constructors and encapsulation
- Separation of model, DAO and utility layers
- CRUD (Create, Read, Update, Delete)
- JDBC connections and prepared statements
- SQL constraints and relational database basics
- Input validation and exception handling
- Maven dependency management
- JUnit unit testing
- Git version control

## Future Improvements

- Add a graphical user interface
- Add login and role-based access
- Add pagination and sorting
- Build a REST API using Spring Boot
- Add integration tests for database operations

## Author

**Nikhil M**  
GitHub: [@NIKHILM202](https://github.com/NIKHILM202)

---

This project was created for learning and placement portfolio practice.