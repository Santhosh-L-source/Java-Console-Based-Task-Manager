# TaskForge – Personal Task & Habit Tracker

TaskForge is a RESTful web application built using Java and Spring Boot to manage daily tasks and track personal habits.

It allows users to create and manage tasks, organize them by category and priority, mark tasks as completed, and track daily habit streaks.

## Features

### Task Management
- Create new tasks.
- Retrieve all tasks.
- Filter tasks by category.
- Mark tasks as completed.
- Assign priorities: LOW, MEDIUM, HIGH.

### Habit Tracking
- Create new habits.
- Retrieve all habits.
- Mark habits as completed for the day.
- Track current streak.
- Track longest streak.
- Store the last completed date.
- Prevent multiple streak increases on the same day.

### Additional Features
- RESTful API architecture.
- Database integration using Spring Data JPA.
- In-memory H2 database.
- Automatic ID generation.
- HTTP 404 responses for missing resources.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Spring Boot | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| H2 Database | In-memory database |
| Maven | Dependency management |
| Lombok | Reducing boilerplate code |
| Postman | API testing |
| IntelliJ IDEA | Development environment |

## Project Structure

```text
src/main/java/com/taskforge/
│
├── SkillmeApplication.java
│
├── controller/
│   ├── TaskController.java
│   └── HabitController.java
│
├── entity/
│   ├── Task.java
│   └── Habit.java
│
├── repository/
│   ├── TaskRepository.java
│   └── HabitRepository.java
│
├── service/
│   ├── TaskService.java
│   └── HabitService.java
│
└── enums/
    └── Priority.java

src/main/resources/
└── application.properties
```

## Getting Started

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE
- Maven
- Postman (for API testing)

### Installation

**1. Clone the repository**

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**2. Open the project**

Open the cloned project in IntelliJ IDEA.

**3. Configure the application**

Check your `application.properties` file:

```properties
spring.application.name=taskforge

spring.datasource.url=jdbc:h2:mem:taskforge
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

**4. Run the application**

Run `SkillmeApplication.java`.

The application starts at:

```text
http://localhost:8080
```

## REST API Endpoints

### Task APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/tasks` | Create a task |
| GET | `/tasks` | Retrieve all tasks |
| GET | `/tasks?category=Learning` | Filter tasks by category |
| PUT | `/tasks/{id}/complete` | Mark a task as completed |

### Habit APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/habits` | Create a habit |
| GET | `/habits` | Retrieve all habits |
| PUT | `/habits/{id}/mark-done` | Mark a habit as completed |

## API Testing Examples

### 1. Create a Task

**POST** `/tasks`

Request body:

```json
{
  "title": "Learn Spring Boot",
  "category": "Learning",
  "completed": false,
  "priority": "HIGH"
}
```

### 2. Retrieve All Tasks

**GET**

```text
http://localhost:8080/tasks
```

### 3. Filter Tasks by Category

**GET**

```text
http://localhost:8080/tasks?category=Learning
```

### 4. Complete a Task

**PUT**

```text
http://localhost:8080/tasks/1/complete
```

### 5. Create a Habit

**POST** `/habits`

Request body:

```json
{
  "name": "Daily Coding",
  "currStreak": 0,
  "longestStreak": 0
}
```

### 6. Retrieve All Habits

**GET**

```text
http://localhost:8080/habits
```

### 7. Mark a Habit as Completed

**PUT**

```text
http://localhost:8080/habits/1/mark-done
```

## H2 Database Console

The H2 database console is available at:

```text
http://localhost:8080/h2-console
```

Connection details:

| Property | Value |
|---|---|
| JDBC URL | `jdbc:h2:mem:taskforge` |
| Username | `sa` |
| Password | Leave empty |

Note: The configured in-memory database loses its data when the application stops.

## Error Handling

The application handles missing task and habit IDs using HTTP 404 Not Found responses.

Examples:

```text
PUT /tasks/999/complete
PUT /habits/999/mark-done
```

Expected response: `404 Not Found`.

## Learning Outcomes

Through this project, I gained practical experience with:

- Building REST APIs using Spring Boot.
- Understanding the MVC architecture.
- Creating JPA entities and repositories.
- Performing database operations using Spring Data JPA.
- Implementing business logic in service classes.
- Handling HTTP requests using REST controllers.
- Testing APIs using Postman.
- Working with H2 databases.
- Implementing habit streak tracking using Java Date and Time API.

## Future Improvements

- Add user authentication and authorization.
- Implement task deadlines and overdue task filtering.
- Add pagination and sorting.
- Introduce request validation.
- Add a React frontend.
- Replace H2 with MySQL or PostgreSQL.

## Author

**Santhosh L**

Computer Science and Engineering Student

GitHub: https://github.com/Santhosh-L-source/Java-Console-Based-Task-Manager

---

*TaskForge – Organize your tasks. Build better habits. Track your progress.*
