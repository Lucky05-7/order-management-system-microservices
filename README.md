# Order Management System (OMS) - Microservices

## Overview

A complete Order Management System (OMS) built using Spring Boot Microservices.

This project demonstrates real-world enterprise application development using separate microservices, REST APIs, MySQL databases, and inter-service communication.

---

## Microservices

### 1. Inventory Service
Responsible for inventory management.

Features:
- SKU Management
- Warehouse Management
- Inventory Tracking
- Inventory Reservation
- Inventory Release
- Inventory Consumption
- Swagger API Documentation

---

### 2. Inbound Order Service

Responsible for receiving products from suppliers.

Features:
- Purchase Orders
- Purchase Order Items
- Goods Receipt
- Automatic Inventory Update
- Validation
- Business Rules
- Swagger API Documentation

---

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Swagger / OpenAPI
- REST APIs
- Lombok

---

## Architecture

```
Supplier
     │
     ▼
Inbound Service
     │
     ▼
Inventory Service
     │
     ▼
Warehouse
```

---

## Project Status

- ✅ Inventory Service
- ✅ Inbound Order Service
- 🚧 Outbound Order Service (In Progress)
- 🚧 API Gateway (Planned)

---

## Author

**Elakiya Sree**