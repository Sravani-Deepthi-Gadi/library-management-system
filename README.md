# Library Management System (Java, Maven)

A console-based Library Management System showcasing core Java skills: OOP, Collections, and File I/O.
Data persists to `data/library_data.csv`. Built and run with Maven.

## Features
- Add book, view all books
- Search by title or ID (ID via borrow/return/delete)
- Borrow and return books (availability tracking)
- Delete books
- CSV-based persistence managed by `LibraryPersistence`

## Tech Stack
- Java 17
- Maven
- JUnit 5 (optional tests)

## How to Run
```bash
mvn -q clean compile
mvn -q exec:java
```

If you don't have Maven installed, you can run from an IDE after importing the Maven project.

## Project Structure
```
LibraryManagementSystem/
 ├─ pom.xml
 ├─ data/
 │   └─ library_data.csv (auto-created after first run)
 └─ src/
     ├─ main/java/com/example/library/
     │   ├─ Book.java
     │   ├─ Library.java
     │   ├─ LibraryPersistence.java
     │   └─ Main.java
     └─ test/java/com/example/library/
         └─ LibraryTest.java
```

## Future Enhancements
- Switch CSV to a relational DB (MySQL via JDBC)
- Add REST API with Spring Boot
- Add Swing/JavaFX GUI
- Add unit tests coverage for all flows
