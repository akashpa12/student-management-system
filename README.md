# Student Management System

A console-based Student Management System developed using **Java, JDBC, and MySQL**. This project allows users to manage student records through basic CRUD operations.

## Features

- Add new student details
- View all student records
- Search student details by ID
- Update existing student information
- Delete student records
- Validate user inputs
- Handle database errors
- Secure database configuration using a properties file

## Technologies Used

- **Programming Language:** Java
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **IDE:** Eclipse
- **Version Control:** Git and GitHub

## Project Structure

```text
StudentManagement/
│
├── src/
│   └── com/
│       └── studentmanagement/
│           ├── DBConnection.java
│           ├── Student.java
│           ├── StudentDAO.java
│           └── Main.java
│
├── .gitignore
├── db.properties (create locally)
└── README.md
```

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE student_management;

USE student_management;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    course VARCHAR(100) NOT NULL,
    email VARCHAR(150)
);
```

## Database Configuration

Create a `db.properties` file in the project root directory:

```properties
db.url=jdbc:mysql://localhost:3306/student_management
db.username=root
db.password=YOUR_MYSQL_PASSWORD
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

**Important:** Never upload `db.properties` to GitHub because it contains database credentials. It is excluded using `.gitignore`.

## How to Run the Project

1. Install Java JDK.
2. Install MySQL Server.
3. Install Eclipse IDE.
4. Add MySQL Connector/J to the Java project's build path.
5. Create the database and students table using the SQL commands above.
6. Create and configure your local `db.properties` file.
7. Open the project in Eclipse.
8. Run `Main.java`.

## Application Menu

```text
===== Student Management System =====

1. Add Student
2. View Student
3. Search Student Details By ID
4. Update Student Details
5. Delete Student
6. Exit

Enter your choice:
```

## Learning Outcomes

Through this project, I practised:

- Java object-oriented programming
- JDBC database connectivity
- MySQL database operations
- PreparedStatement and ResultSet
- CRUD operations
- Exception handling
- Input validation
- Git and GitHub version control

## Future Improvements

- Search students by name
- Introduce a Service Layer
- Develop a web-based interface using Spring Boot
- Add user authentication and authorization

## Author

**Akash P. A.**

MCA Graduate | Java Developer

[GitHub Profile](https://github.com/akashpa12)
