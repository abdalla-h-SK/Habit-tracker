# Habit Tracker API

A RESTful API built with Spring Boot for tracking daily habits and streaks. Users can create habits, log their daily completions, and monitor their current and longest streaks.

## Tech Stack

- **Java 21**
- **Spring Boot 3.5** (Web, Data JPA, Validation)
- **H2** – in-memory database
- **Lombok**
- **SpringDoc OpenAPI (Swagger UI)**

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.6+

### Run the Application

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

### H2 Console

Access the in-memory database at `http://localhost:8080/h2-console` with:

| Field    | Value              |
|----------|--------------------|
| JDBC URL | `jdbc:h2:mem:testdb` |
| Username | `sa`               |
| Password | *(leave empty)*    |

### Swagger UI

Interactive API docs available at:
```
http://localhost:8080/swagger-ui/index.html
```

---

## API Reference

### Users — `/api/v1/users`

| Method | Endpoint        | Description        |
|--------|-----------------|--------------------|
| POST   | `/api/v1/users` | Create a new user  |
| GET    | `/api/v1/users/{id}` | Get user by ID |

**Create User — Request Body**
```json
{
  "name": "Hamza",
  "email": "hamza@example.com"
}
```

---

### Habits — `/api/v1/habits`

| Method | Endpoint                      | Description                  |
|--------|-------------------------------|------------------------------|
| POST   | `/api/v1/habits`              | Create a new habit           |
| GET    | `/api/v1/habits/user/{userId}`| Get all habits for a user    |
| DELETE | `/api/v1/habits/{id}`         | Delete a habit               |

**Create Habit — Request Body**
```json
{
  "userId": 1,
  "name": "Morning Run",
  "description": "Run at least 3km every morning"
}
```

---

### Habit Logs — `/api/v1/habits/{habitId}/...`

| Method | Endpoint                            | Description                           |
|--------|-------------------------------------|---------------------------------------|
| POST   | `/api/v1/habits/{habitId}/log`      | Log a habit completion for a day      |
| GET    | `/api/v1/habits/{habitId}/logs`     | Get all logs for a habit              |
| GET    | `/api/v1/habits/{habitId}/streak`   | Get current and longest streak        |
| DELETE | `/api/v1/habits/logs/{id}`          | Delete a habit log                    |

**Create Habit Log — Request Body**
```json
{
  "userId": 1,
  "completed": true,
  "logDate": "2026-05-28"
}
```

> `logDate` is optional — defaults to today if omitted.

**Streak Response**
```json
{
  "currentStreak": 5,
  "longestStreak": 12
}
```

---

## Data Model

```
User
 └── has many Habits
       └── has many HabitLogs
```

- A **User** has a name and a unique email.
- A **Habit** belongs to a User, with a name and optional description.
- A **HabitLog** records whether a habit was completed on a specific date. Only one log per habit per day is allowed.

---

## Business Rules

- Only one habit log per habit per calendar day.
- A log entry must belong to the same user who owns the habit.
- **Current streak**: counts consecutive completed days ending today or yesterday. Resets to 0 if the most recent log is more than 1 day old or marked as not completed.
- **Longest streak**: the maximum consecutive completed days ever recorded for a habit.

---

## Validation

| Field            | Rules                                      |
|------------------|--------------------------------------------|
| User `name`      | Required, 2–100 characters                 |
| User `email`     | Required, valid email format, unique        |
| Habit `name`     | Required, 2–100 characters                 |
| Habit `description` | Optional, max 500 characters           |
| Log `userId`     | Required, positive integer                 |
| Log `completed`  | Required boolean                           |

Validation errors and runtime exceptions return:
```json
{
  "error": "Error message here"
}
```

---

## Project Structure

```
src/main/java/com/habittracker/habit_tracker/
├── controller/
│   ├── UserController.java
│   ├── HabitController.java
│   └── HabitLogController.java
├── service/
│   ├── UserService.java
│   ├── HabitService.java
│   └── HabitLogService.java
├── repository/
│   ├── UserRepository.java
│   ├── HabitRepository.java
│   └── HabitLogRepository.java
├── entity/
│   ├── User.java
│   ├── Habit.java
│   └── HabitLog.java
├── dto/
│   ├── UserRequest.java / UserResponse.java
│   ├── HabitRequest.java / HabitResponse.java
│   ├── HabitLogRequest.java / HabitLogResponse.java
│   └── StreakResponse.java
├── exception/
│   └── GlobalExceptionHandler.java
└── HabitTrackerApplication.java
```
