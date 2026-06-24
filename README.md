# JDBC Project

A simple Java project demonstrating database connectivity using JDBC (Java Database Connectivity). This project is built using Maven and showcases how Java applications can connect to and interact with a relational database.

## 📋 Overview

This project serves as a beginner-friendly example of:

- Establishing a database connection using JDBC
- Executing SQL queries from Java
- Managing database resources
- Using Maven for dependency management
- Writing basic unit tests with JUnit

## 🛠️ Technologies Used

- Java
- JDBC
- Maven
- JUnit
- MySQL (or any JDBC-compatible database)

## 📁 Project Structure

```text
JDBC-Project
│
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── anudip
│   │               └── org
│   │                   └── jdbc.java
│   │
│   └── test
│       └── java
│           └── com
│               └── anudip
│                   └── org
│                       └── AppTest.java
│
├── .settings
├── .classpath
├── .project
├── pom.xml
└── .gitignore
```

## ⚙️ Prerequisites

Before running the project, ensure you have:

- Java JDK 8 or later
- Apache Maven
- MySQL Server (or another database)
- JDBC Driver

## 🔧 Setup

### 1. Clone the Repository

```bash
git clone https://github.com/pauraskshatriya/JDBC-Project.git
cd JDBC-Project
```

### 2. Configure Database Connection

Update the database connection details in `jdbc.java`:

```java
String url = "jdbc:mysql://localhost:3306/your_database";
String username = "root";
String password = "your_password";
```

### 3. Install Dependencies

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn exec:java
```

Or run `jdbc.java` directly from your IDE.

## 🧪 Running Tests

```bash
mvn test
```

## 📚 Learning Objectives

This project helps understand:

- JDBC API fundamentals
- Database connection handling
- SQL execution in Java
- Maven project structure
- Unit testing basics

## 🚀 Future Enhancements

- Implement full CRUD operations
- Add DAO design pattern
- Improve exception handling
- Add logging support
- Create a console-based menu system
- Support multiple database types

## 👨‍💻 Author

**Pauras Kshatriya**

GitHub: https://github.com/pauraskshatriya

## 📄 License

This project is open-source and available for educational purposes.
