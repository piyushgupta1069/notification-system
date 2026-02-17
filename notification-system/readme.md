# Scalable Notification System

A production-style backend Notification System built using **Spring Boot**, designed with clean architecture and extensibility in mind.

---

## 📌 Overview

This system supports multi-channel notification delivery (Email, SMS, Push) with:

- Factory-based extensibility
- Asynchronous processing
- Retry mechanism
- Status persistence
- Clean layered architecture
- Swagger API documentation

Designed to demonstrate strong **SDE-1 fundamentals** and **early SDE-2 system thinking**.

---

## 🏗️ Architecture

Controller → Async Processor → Service → Factory → Channel → Database

### Layer Responsibilities

- **Controller** – Handles HTTP requests
- **DTO** – API request/response models
- **Service** – Business logic + retry handling
- **Factory** – Channel resolution using dependency injection
- **Channel** – Email/SMS/Push implementations
- **Repository** – Database interaction
- **Entity** – Persistence model

---

## 🔧 Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 Database
- OpenAPI (Swagger)
- Maven

---

## ✨ Features

### ✅ Multi-Channel Support
Supports:
- EMAIL
- SMS
- PUSH

New channels can be added without modifying existing logic.

---

### ✅ Retry Mechanism
- Failed notifications are retried
- Retry count stored in database
- Final state marked as FAILED if retries exhausted

---

### ✅ Asynchronous Processing
- Uses `@Async`
- Prevents blocking API threads
- Custom thread pool support

---

### ✅ Status Tracking
Each notification is persisted with:

- PENDING
- SENT
- FAILED
- Retry count
- Timestamp

---

### ✅ Swagger Documentation

Access API docs at:

http://localhost:8080/swagger-ui/index.html

---

## 📡 API Endpoints

### Send Notification

**POST** `/api/notifications`

Request:

```json
{
  "recipient": "user@gmail.com",
  "message": "Hello",
  "channels": ["EMAIL", "SMS"]
}
```

Response:

```
Notification request accepted and processing asynchronously
```

---

### Get All Notifications

**GET** `/api/notifications`

Returns stored notifications with status and retry metadata.

---

## 🗄️ Database

In-memory H2 database.

Access console:

http://localhost:8080/h2-console

JDBC URL:
```
jdbc:h2:mem:notificationdb
```

---

## ▶️ How to Run

1. Clone repository
2. Run:

```
mvn spring-boot:run
```

or run `NotificationSystemApplication.java` from IDE

3. Open Swagger UI
4. Test APIs

---

## 🎯 Design Decisions

- Used Factory Pattern for channel extensibility
- Separated Entity, DTO, and Domain models
- Used Enum for status type safety
- Offloaded processing to async worker threads
- Persisted state before processing to ensure reliability

---

## 📈 Future Improvements

- Replace async with message queue (Kafka/RabbitMQ)
- Add rate limiting
- Add authentication (JWT)
- Add metrics and monitoring

---

