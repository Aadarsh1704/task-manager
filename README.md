# Task Management Application

## 2.1.3.1 Overview of what is being built

This project is a **Task Management Application** developed using Spring Boot and MySQL.  
It demonstrates the implementation of the **MVC architecture** along with complete CRUD and Search functionality.

The application allows users to:
- Create tasks
- View tasks
- Update tasks
- Delete tasks
- Search tasks

Each task contains:
- Task Title
- Task Description
- Task Due Date
- Task Status
- Task Remarks
- Created On
- Last Updated On
- Created By
- Last Updated By

---

## 2.1.3.2 Database Design

The application uses a single table:

### Table: task_entity

This table stores all task-related data required for CRUD operations.

---

## 2.1.3.2.1 ER Diagram

![ER Diagram]

---<img width="267" height="418" alt="ER DIAGRAM TASK MANAGER" src="https://github.com/user-attachments/assets/46766eb6-57cd-4dcb-b91b-e0b62d4af584" />


## 2.1.3.2.2 Data Dictionary

| Column Name       | Data Type      | Description |
|------------------|---------------|------------|
| id               | int           | Primary key |
| title            | varchar       | Task title |
| description      | varchar       | Task description |
| due_date         | varchar       | Task due date |
| status           | varchar       | Task status |
| remarks          | varchar       | Additional notes |
| created_on       | datetime      | Creation timestamp |
| updated_on       | datetime      | Last updated timestamp |
| created_by_name  | varchar       | Creator name |
| created_by_id    | varchar       | Creator ID |
| updated_by_name  | varchar       | Updater name |
| updated_by_id    | varchar       | Updater ID |

---

## 2.1.3.2.3 Indexes Used

- Primary Key Index on `id`
- Ensures fast retrieval and uniqueness

---

## 2.1.3.2.4 Approach Used

**Code First Approach**

Reason:
- Faster development
- Automatic table creation
- Easy integration with Spring Boot

Configuration:
```properties
spring.jpa.hibernate.ddl-auto=update
2.1.3.3 Application Structure

The project follows MVC architecture:

Model → TaskEntity

View → HTML (Thymeleaf)

Controller → TaskController

Repository → TaskRepository

Flow:

Frontend → Controller → Repository → Database

2.1.3.3.1 SPA with API Binding

The application uses:

JavaScript fetch API

Dynamic updates without page reload

APIs:

POST /tasks

GET /tasks

PUT /tasks/{id}

DELETE /tasks/{id}

GET /tasks/search

2.1.3.3.2 MVC Rendering

Spring Boot serves HTML pages

Thymeleaf used for rendering

2.1.3.4 Frontend Structure

Frontend is a web-based UI using:

HTML

JavaScript

Features:

Add Task

View Tasks

Edit Task

Delete Task

Search Task

2.1.3.5 Build and Install
Environment

Java 17+

IntelliJ IDEA

MySQL

Maven

Dependencies

Spring Boot Starter Web

Spring Boot Starter Data JPA

MySQL Connector

Thymeleaf

Build Steps
git clone https://github.com/Aadarsh1704/task-manager.git
cd task-manager
mvn clean install
Run Instructions

Create database:

CREATE DATABASE taskdb;

Configure:

spring.datasource.url=jdbc:mysql://localhost:3306/taskdb
spring.datasource.username=root
spring.datasource.password=Aadarsh@1704
spring.jpa.hibernate.ddl-auto=update
server.port=8081

Run Application.java

Open browser:

http://localhost:8081/tasks/
Features Implemented

Create Task ✔️

Read Task ✔️

Update Task ✔️

Delete Task ✔️

Search Task ✔️

Conclusion

This project successfully demonstrates:

MVC architecture

CRUD operations

Search functionality

Database integration

Frontend-backend interaction

Author

Aadarsh Kumar
