# 🔐 Spring Security JWT Authentication API

A secure REST API built using **Spring Boot**, **Spring Security**, **JWT (JSON Web Token)**, **Spring Data JPA**, and **MySQL**. This project demonstrates authentication, authorization, role-based access control, and secure API access using JWT tokens.

---

## 🚀 Features

✨ User Registration

🔑 User Login Authentication

🛡️ JWT Token Generation & Validation

👤 Role-Based Authorization (USER / ADMIN)

🔒 Password Encryption using BCrypt

📦 RESTful API Architecture

🗄️ MySQL Database Integration

⚡ Spring Data JPA & Hibernate

✅ Secure Protected Endpoints

---

## 🛠️ Tech Stack

* ☕ Java
* 🌱 Spring Boot
* 🔐 Spring Security
* 🎫 JWT (JSON Web Token)
* 🗃️ Spring Data JPA
* 🐬 MySQL
* 🚀 Hibernate
* 📚 Lombok
* 🔧 Maven

---

## 📂 Project Structure

```text
src/main/java
│
├── config
├── controller
├── dto
├── entity
├── enums
├── repository
├── security
├── service
└── util
```

---

## 🔄 Authentication Flow

1️⃣ User registers with email and password

2️⃣ Password is encrypted using BCrypt

3️⃣ User logs in with valid credentials

4️⃣ JWT token is generated and returned

5️⃣ Client sends token in Authorization header

6️⃣ Spring Security validates the token

7️⃣ Authorized users can access protected APIs

---

## 📌 API Endpoints

### 🔓 Public APIs

| Method | Endpoint     | Description   |
| ------ | ------------ | ------------- |
| POST   | /auth/signup | Register User |
| POST   | /auth/login  | Login User    |

### 🔒 Protected APIs

Require JWT Token in Header

```http
Authorization: Bearer <your-token>
```

---

## 🧪 Sample Signup Request

```json
{
  "name": "Nikhil",
  "email": "nikhil@gmail.com",
  "password": "password123",
  "role": "USER"
}
```

---

## 🧪 Sample Login Request

```json
{
  "email": "nikhil@gmail.com",
  "password": "password123"
}
```

---

## ⚙️ Configuration

Update your `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/spring_security
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Run the Application

```bash
git clone <repository-url>

cd spring-security-jwt

mvn clean install

mvn spring-boot:run
```

Application will start on:

```text
http://localhost:8080
```

---

## 🎯 Learning Outcomes

✔ Spring Security Configuration

✔ JWT Authentication & Authorization

✔ Password Encryption with BCrypt

✔ Role-Based Access Control

✔ Spring Data JPA Integration

✔ REST API Development

✔ MySQL Database Connectivity

---

## 👨‍💻 Author

Developed as a learning project to understand modern authentication and authorization mechanisms using Spring Boot and JWT.

⭐ If you found this project useful, consider giving it a star!

