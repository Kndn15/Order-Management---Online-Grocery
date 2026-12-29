# Order-Management---Online-Grocery

RESTful API service built with Spring Boot to manage customers, grocery items, and orders using CRUD operations.

## Tech Stack
- Java & Spring Boot (Spring Web, Spring Data JPA, Lombok)
- H2 In-Memory Database (`jdbc:h2:mem:grocerydb`)
- JUnit 5 & Mockito (service unit tests)
- Maven (`onlinegrocery/pom.xml`)

## Running the Application
From Windows PowerShell:

```powershell
cd onlinegrocery
.\mvnw.cmd spring-boot:run
```

- API Base URL: `http://localhost:8080`
- H2 Console: `http://localhost:8080/h2-console`

## Running Tests
```powershell
cd onlinegrocery
.\mvnw.cmd test
```

## Endpoints

### Customers (`/api/customers`)
- `POST /api/customers` - Create a customer (`201 Created`)
- `GET /api/customers` - Get all customers (`200 OK`)
- `GET /api/customers/{id}` - Get customer by ID (`200 OK` / `404 Not Found`)
- `PUT /api/customers/{id}` - Update customer by ID (`200 OK` / `404 Not Found`)
- `DELETE /api/customers/{id}` - Delete customer by ID (`204 No Content` / `404 Not Found`)

### Grocery Items (`/api/items`)
- `POST /api/items` - Create a grocery item (`201 Created`)
- `GET /api/items` - Get all grocery items (`200 OK`)
- `GET /api/items/{id}` - Get grocery item by ID (`200 OK` / `404 Not Found`)
- `PUT /api/items/{id}` - Update grocery item by ID (`200 OK` / `404 Not Found`)
- `DELETE /api/items/{id}` - Delete grocery item by ID (`204 No Content` / `404 Not Found`)

### Orders (`/api/orders`)
- `POST /api/orders` - Create an order from `customerId`, `groceryItemIds`, and optional `orderDate` (`201 Created`)
- `GET /api/orders` - Get all orders (`200 OK`)
- `GET /api/orders/{id}` - Get order by ID (`200 OK` / `404 Not Found`)
- `PUT /api/orders/{id}` - Update an order by ID (`200 OK` / `404 Not Found`)
- `DELETE /api/orders/{id}` - Delete an order by ID (`204 No Content` / `404 Not Found`)

## Sample Request Payloads

### Create Customer (`POST /api/customers`)
```json
{
  "name": "Priya Sharma",
  "email": "priya.sharma@example.com",
  "address": "Bengaluru",
  "phoneNumber": "9876543210"
}
```

### Create Grocery Item (`POST /api/items`)
```json
{
  "name": "Milk",
  "category": "Dairy",
  "price": 60.0,
  "quantity": 10
}
```

### Create Order (`POST /api/orders`)
```json
{
  "customerId": 1,
  "groceryItemIds": [1, 2],
  "orderDate": "2026-12-29"
}
```
