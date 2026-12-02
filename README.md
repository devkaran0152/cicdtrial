# Product Management System

A RESTful Product Management application developed using Java and Spring Boot.

## Features
- Create a new product
- Retrieve all products
- Retrieve product by ID
- Update product details
- Delete a product

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST APIs

## Project Architecture

Controller → Service → Repository → Database

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create product |
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

## Sample POST Request

```json
{
  "name": "Laptop",
  "price": 55000,
  "quantity": 10
}
```

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure your database in `application.properties`.
4. Run `ProductManagementApplication.java`.
5. Access the APIs at `http://localhost:8080`.

## Author

Karan Kandu
