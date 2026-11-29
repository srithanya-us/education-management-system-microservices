# Education Management System - Microservices

A scalable microservices-based Education Management System built with Spring Boot to manage students, staff, attendance, and academic marks efficiently.

## 🛠 Technologies Used
* **Language:** Java
* **Framework:** Spring Boot
* **Data Access:** Spring Data JPA, Hibernate
* **Database:** MySQL
* **API Architecture:** REST APIs

## 🧩 Microservices Architecture
The application is divided into four independent services:
* **Student Service:** Manages student profiles and personal records.
* **Staff Service:** Handles faculty and staff details.
* **Attendance Service:** Tracks daily student attendance.
* **Marks Service:** Manages exam scores and academic results.

## ✨ Key Features
* **CRUD Operations:** Complete Create, Read, Update, and Delete functionality across all services.
* **DTO Pattern:** Clean separation between internal entities and external API payloads using Data Transfer Objects.
* **Validation:** Request payload validation to ensure data integrity.
* **Global Exception Handling:** Centralized error handling for consistent and meaningful API error responses.
* **Inter-Service Communication:** Seamless data exchange between independent microservices.

## 🔗 Microservice Communication
* The **Marks Service** communicates synchronously with the **Student Service** via **REST APIs** using **JSON** payloads to fetch and validate student details before recording or retrieving marks.

