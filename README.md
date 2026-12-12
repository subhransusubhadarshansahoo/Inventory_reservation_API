# Inventory Reservation API

A Spring Boot REST API for reserving product stock in an e-commerce application. Its main goal is to keep stock correct under concurrent load: when several customers try to reserve the last available units at the same moment, available stock never goes negative.

## Features

- Create products with a unique SKU and an initial stock level
- Reserve stock for a product, with stock deducted atomically
- Retrieve reservation details
- Cancel a reservation, restoring the reserved quantity exactly once
- Request validation with clear error responses
- Global exception handling with correct HTTP status codes

## Tech Stack

- Java, Spring Boot
- Spring Data JPA (Hibernate)
- MySQL
- Bean Validation
- Lombok
