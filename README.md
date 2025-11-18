# 📘 **Rule Service – Smart Task Automation System**

The **Rule Service** manages the automation rules used by the Automation Engine.
Each rule defines a **condition** (e.g., task pending for X days) and an **action** (e.g., send reminder).

This service supports full CRUD operations, DTO-based API responses, custom exceptions, and MySQL persistence.

---

## 🚀 **Features**

* Create, update, delete rules
* Enable/disable rules
* Fetch only active rules
* DTO-based communication
* Global exception handling
* MySQL + Spring Data JPA integration
* Clean microservice structure

---

## 🧱 **Tech Stack**

* Java 17
* Spring Boot 3.x
* Spring Web
* Spring Data JPA
* MySQL 8
* Lombok
* Postman

---

## 📂 **Project Structure**

```
rule-service/
 └── src/main/java/com/smart_task_automation_system/rule_service
      ├── controller/
      │     └── RuleController.java
      ├── service/
      │     └── RuleService.java
      ├── repository/
      │     └── RuleRepository.java
      ├── entity/
      │     └── Rule.java
      ├── dto/
      │     ├── RuleRequestDTO.java
      │     └── RuleResponseDTO.java
      ├── exception/
      │     ├── RuleNotFoundException.java
      │     └── GlobalExceptionHandler.java
      └── RuleServiceApplication.java
```

---

## 🗄️ **Database Schema**

### **Table: rules**

| Column          | Type         | Description     |
| --------------- | ------------ | --------------- |
| id              | BIGINT (PK)  | Rule ID         |
| name            | VARCHAR(255) | Rule name       |
| condition_type  | VARCHAR(50)  | Condition type  |
| condition_value | INT          | Days/hours etc. |
| action_type     | VARCHAR(50)  | Action type     |
| action_payload  | TEXT         | JSON payload    |
| enabled         | BOOLEAN      | Active rule     |
| created_at      | DATETIME     | Auto timestamp  |
| updated_at      | DATETIME     | Auto timestamp  |

---

## ⚙️ **Configuration**

### `application.properties`

```properties
server.port=8082

spring.datasource.url=jdbc:mysql://localhost:3306/rule_service?useSSL=false
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

---

## 🌐 **API Endpoints**

### Base URL:

```
http://localhost:8082/api/rules
```

---

### **1️⃣ Create Rule**

POST `/api/rules`

---

### **2️⃣ Get All Rules**

GET `/api/rules`

---

### **3️⃣ Get Only Enabled Rules**

GET `/api/rules/enabled`

---

### **4️⃣ Get Rule by ID**

GET `/api/rules/{id}`

---

### **5️⃣ Update Rule**

PUT `/api/rules/{id}`

---

### **6️⃣ Delete Rule**

DELETE `/api/rules/{id}`

---

## 🧪 **Postman Testing Guide**

* Create rule → POST `/api/rules`
* Get all rules → GET `/api/rules`
* Get enabled rules → GET `/api/rules/enabled`
* Get rule → GET `/api/rules/{id}`
* Update rule → PUT `/api/rules/{id}`
* Delete rule → DELETE `/api/rules/{id}`

---

## 🛡️ **Error Handling**

Custom Exception Response:

```json
{
  "timestamp": "2025-02-17T14:10:30",
  "status": 404,
  "error": "Rule Not Found",
  "message": "Rule with ID 10 not found"
}
```

---

## 📦 **How to Run**

### 1. Create DB:

```sql
CREATE DATABASE rule_service;
```

### 2. Run:

```
mvn spring-boot:run
```

---

# 🎉 Rule Service DONE!

