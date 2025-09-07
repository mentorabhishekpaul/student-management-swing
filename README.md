# Student Management System — Java Swing + MySQL (Maven)

A complete, minimal CRUD desktop app to manage students. Built with **Java Swing** and **JDBC (MySQL)**.

## Features
- Add / Edit / Delete students
- Search by name, email, or course
- JTable with custom TableModel
- Simple DAO layer with prepared statements
- Configurable DB via `src/main/resources/db.properties`

## Requirements
- Java 17+
- Maven 3.8+
- MySQL Server 5.7+ / 8.x
- MySQL Connector/J (handled by Maven)

## Setup

### 1) Create DB & Table
Import `sql/schema.sql` in MySQL (e.g. with Workbench or CLI).
```sql
SOURCE sql/schema.sql;
```
This creates database `sms_db` and table `students`.

### 2) Configure DB credentials
Edit `src/main/resources/db.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/sms_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.user=root
db.password=your_password
```
> Tip: Ensure your MySQL user has rights for this DB.

### 3) Run (Maven)
```bash
mvn clean compile exec:java
```
Or build a jar:
```bash
mvn clean package
java -jar target/student-management-swing-1.0.0.jar
```

### 4) Run (Plain javac)
If you prefer not to use Maven, download the MySQL Connector/J jar and compile:
```bash
# Example (adjust the path to the connector jar):
javac -cp .;mysql-connector-java-8.0.33.jar -d out src/main/java/com/creativedevelopers/sms/*.java
java -cp out;mysql-connector-java-8.0.33.jar com.creativedevelopers.sms.StudentManagementApp
```
On Linux/macOS use `:` instead of `;` for the classpath entries.

## Screens
- Main window: table + Add/Edit/Delete/Refresh + search box.
- Add/Edit dialog: name, email, course, date of birth.

## Notes
- Minimal validation is included; expand as needed.
- For production, avoid root user, use environment variables or a secrets manager.
