# Inventory Management System

A backend REST API for managing product inventory, built with Java, Spring Boot, Spring Data JPA and MySQL. This mini-project focuses on implementing CRUD operations, managing persistent data and understanding the layered architecture of a Spring Boot application.

## Features

The planned scope of the project includes:

- Create, retrieve, update and delete products.
- Track product prices, categories and available quantities.
- Manage inventory stock.
- Return appropriate HTTP status codes for API requests.
- Persist product information in a MySQL database.

## Tech Stack

| Technology | Purpose |
| --- | --- |
| Java | Programming language |
| Spring Boot | Backend application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database access |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Maven | Dependency management and build tool |
| Postman | API testing |

## Architecture

```
HTTP Request
     |
     v
Controller  ->  Service  ->  Repository  ->  MySQL
```

- **Controller:** Handles HTTP requests and returns responses.
- **Service:** Implements business logic and inventory operations.
- **Repository:** Performs database operations using Spring Data JPA.
- **Entity:** Represents database records as Java objects.


## REST API

The following is the proposed REST API contract. Adjust the routes to match the mappings in the actual ProductController.

| HTTP Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/api/products` | Add a new product |
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve a product by ID |
| PUT | `/api/products/{id}` | Update an existing product |
| DELETE | `/api/products/{id}` | Delete a product |

### Example: Create a Product

```http
POST /api/products
Content-Type: application/json
```

```json
{
  "name": "Mechanical Keyboard",
  "description": "Wired mechanical keyboard",
  "category": "Electronics",
  "price": 2499.00,
  "quantity": 15
}
```

This sample assumes the planned product fields. Use the fields defined in the actual entity or request DTO.

### HTTP Status Codes

| Code | Meaning |
| --- | --- |
| 200 OK | Request completed successfully |
| 201 Created | New product created successfully |
| 204 No Content | Successful deletion without a response body |
| 400 Bad Request | Invalid request data |
| 404 Not Found | Product does not exist |

These are recommended response conventions; actual responses depend on the controller implementation.

## Testing with Postman

1. Start MySQL and run the Spring Boot application.
2. Open Postman and send a POST request to create a product.
3. Send a GET request to retrieve saved products.
4. Update a product using a PUT request.
5. Delete a product using a DELETE request.
6. Verify the changes in MySQL Workbench.

Test edge cases such as nonexistent IDs, negative quantities, negative prices and invalid request bodies as validation is implemented.

## Future Enhancements

- Product search and category filtering
- Low-stock and out-of-stock alerts
- Dedicated stock increase and decrease operations
- Soft deletion and product restoration
- Request validation and global exception handling
- Pagination and sorting
- Automated unit and integration tests
- Swagger/OpenAPI documentation

## Learning Objectives

This project is designed to strengthen practical understanding of:

- RESTful APIs and HTTP methods
- CRUD operations with Spring Data JPA
- Dependency injection and layered architecture
- Spring Boot integration with MySQL
- Request handling, response entities and HTTP status codes
- API testing with Postman

