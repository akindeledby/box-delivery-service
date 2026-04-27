# Box Delivery Service API

## Overview
This is a Spring Boot REST API that simulates a box delivery system.  
It allows creating boxes, loading items, checking items, battery levels, and available boxes.

---

## Tech Stack
- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- H2 / MySQL (configurable)
- JUnit + Mockito (unit tests)

---

## Features

- Create a box
- Load items into a box
- Prevent overweight loading
- Prevent loading if battery is below 25%
- Fetch items in a box
- Check available boxes
- Check battery level

---

## Business Rules

- Box weight limit: 500g max
- Battery must be >= 25% to load items
- Item name: letters, numbers, hyphen, underscore only
- Item code: uppercase letters, numbers, underscore only
- Box state: IDLE, LOADING, LOADED, DELIVERING, DELIVERED, RETURNING

## Postman Collection
-Import the collection from:
postman/box-delivery.postman_collection.json

## Screenshots
-See API usage examples in:
docs/screenshots/
---

## How to Run

### 1. Clone project

git clone https://github.com/akindeledby/box-delivery-service.git

### Start the Application
mvn spring-boot:run

### Testing Endpoints
Use Postman

### Storing and managing data (H2 In Memory is used)
Open http//:localHost:8080/h2-console

```bash

```

## Endpoints
1. Create Box: "/boxes"
2. Load Box: "/boxes/{txRef}/load"
3. Get Items: "/boxes/{txRef}/items"
4. Get Available Boxes: "/boxes/available"
5. Get Battery Capacity Level: "/boxes/{txRef}/battery"

```