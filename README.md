# Govt. Exam Preparation Platform

A scalable backend service for an online exam and contest platform, supporting user authentication, contest lifecycle management, question delivery, answer submissions, and leaderboard ranking.

---

## 🚀 Features

### 👤 User Management
- User registration and login
- JWT-based authentication
- Secure API access

### 📝 Contest System
- Create and manage contests
- Attempt contests
- Track user participation
- Prevent multiple attempts

### ❓ Question Management
- Retrieve questions by category
- Fetch contest-specific questions
- Add and manage question bank

### 📩 Submission System
- Submit answers for questions
- Track solved questions per user
- Store submission history

### 🏆 Leaderboard
- Global leaderboard generation
- User rank calculation
- Performance tracking

---

## 🏗️ Architecture

The project follows a layered architecture:



### Modules:
- `web` → REST controllers
- `service` → business logic
- `repository` → data access layer
- `model` → entity definitions
- `view` → request/response DTOs
- `config` → security and JWT setup

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Security
- JWT Authentication
- JPA / Hibernate
- Maven

---

## 🔐 Security

- Stateless authentication using JWT
- Request filtering using custom JWT filter
- Role-based access can be extended

---

## 📌 Key APIs

### User
- `POST /register`
- `POST /login`
- `GET /user`

### Contest
- `GET /contest/current`
- `POST /contest/attempt`
- `POST /contest/create`
- `POST /contest/submit`

### Question
- `GET /questions`
- `GET /questions/category`
- `GET /contest/questions`
- `POST /question/submit`

### Leaderboard
- `GET /leaderboard`
- `GET /leaderboard/rank`

---

## 📈 Future Improvements

- Redis caching for leaderboard
- Pagination and filtering
- Contest timer validation
- Async submission evaluation
- API rate limiting
- Docker containerization

---

## 🧪 Running the Application

```bash
mvn clean install
mvn spring-boot:run