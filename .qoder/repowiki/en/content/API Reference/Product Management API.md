# Product Management API

<cite>
**Referenced Files in This Document**
- [ProductController.java](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java)
- [ProductService.java](file://src/main/java/com/ecommerce/catalog/service/ProductService.java)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [ProductRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java)
- [ProductResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java)
- [Product.java](file://src/main/java/com/ecommerce/catalog/entity/Product.java)
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)
- [DuplicateResourceException.java](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java)
- [openapi.yaml](file://openapi.yaml)
- [schema.sql](file://schema.sql)
</cite>

## Table of Contents
1. [Introduction](#introduction)
2. [Project Structure](#project-structure)
3. [Core Components](#core-components)
4. [Architecture Overview](#architecture-overview)
5. [Detailed Component Analysis](#detailed-component-analysis)
6. [Dependency Analysis](#dependency-analysis)
7. [Performance Considerations](#performance-considerations)
8. [Troubleshooting Guide](#troubleshooting-guide)
9. [Conclusion](#conclusion)
10. [Appendices](#appendices)

## Introduction
This document provides comprehensive API documentation for the Product Management endpoints in the e-commerce product catalog system. It covers all HTTP methods (POST, GET, PUT, DELETE) for product CRUD operations, including URL patterns, request/response schemas, validation rules, error handling, and response formatting standards. The API follows a consistent ApiResponse wrapper pattern and uses DTOs for requests and responses.

## Project Structure
The Product Management API is implemented using Spring Boot with layered architecture:
- Controller layer handles HTTP requests and responses
- Service layer encapsulates business logic
- Repository layer manages persistence operations
- DTOs define request/response contracts
- Exception handlers centralize error responses

```mermaid
graph TB
subgraph "API Layer"
PC["ProductController<br/>/api/v1/products"]
end
subgraph "Service Layer"
PS["ProductService"]
PSI["ProductServiceImpl"]
end
subgraph "Persistence Layer"
PR["ProductRepository"]
CR["CategoryRepository"]
end
subgraph "Domain Model"
PE["Product Entity"]
CE["Category Entity"]
end
subgraph "DTO Layer"
PRI["ProductRequest"]
PRO["ProductResponse"]
APIR["ApiResponse"]
end
PC --> PS
PS --> PSI
PSI --> PR
PSI --> CR
PR --> PE
CR --> CE
PC --> PRI
PC --> PRO
PSI --> PRO
PC --> APIR
```

**Diagram sources**
- [ProductController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L59)
- [ProductServiceImpl.java:17-96](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L17-L96)
- [ProductRepository.java:9-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L9-L12)
- [Product.java:12-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L49)
- [ProductRequest.java:11-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L11-L32)
- [ProductResponse.java:9-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L21)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)

**Section sources**
- [ProductController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L59)
- [ProductServiceImpl.java:17-96](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L17-L96)
- [ProductRepository.java:9-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L9-L12)

## Core Components
The Product Management API consists of the following core components:

### API Endpoints
- Base URL: `/api/v1/products`
- All endpoints support JSON content type (`application/json`)
- Authentication: Not enforced at controller level (configured via Spring Security in the application)

### Request/Response DTOs
- **ProductRequest**: Defines product creation/update payload structure
- **ProductResponse**: Defines product data returned to clients
- **ApiResponse<T>**: Standardized response wrapper with success flag, message, and data

### Validation Rules
- All request validations are enforced via Bean Validation annotations
- Required fields and constraints are validated automatically
- Validation errors return structured error responses

**Section sources**
- [ProductController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L59)
- [ProductRequest.java:11-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L11-L32)
- [ProductResponse.java:9-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L21)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)

## Architecture Overview
The Product Management API follows a clean architecture pattern with clear separation of concerns:

```mermaid
sequenceDiagram
participant Client as "Client Application"
participant Controller as "ProductController"
participant Service as "ProductServiceImpl"
participant Repo as "ProductRepository"
participant DB as "Database"
Client->>Controller : HTTP Request
Controller->>Controller : Validate Request
Controller->>Service : Business Operation
Service->>Repo : Data Access
Repo->>DB : SQL Query/Update
DB-->>Repo : Result Set
Repo-->>Service : Domain Entity
Service-->>Controller : Response DTO
Controller-->>Client : ApiResponse Wrapper
```

**Diagram sources**
- [ProductController.java:25-58](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L58)
- [ProductServiceImpl.java:24-95](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L95)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)

## Detailed Component Analysis

### Product Creation Endpoint
**Endpoint**: `POST /api/v1/products`
**Purpose**: Create a new product with associated category

#### Request Schema
```json
{
  "name": "string",
  "description": "string",
  "price": 0,
  "stock": 0,
  "imageUrl": "string",
  "categoryId": 0
}
```

#### Response Schema
```json
{
  "success": true,
  "message": "string",
  "data": {
    "id": 0,
    "name": "string",
    "description": "string",
    "price": 0,
    "stock": 0,
    "imageUrl": "string",
    "categoryId": 0,
    "categoryName": "string",
    "createdAt": "2023-01-01T00:00:00Z"
  }
}
```

#### Validation Rules
- `name`: Required, non-blank
- `price`: Required, must be positive
- `stock`: Required, cannot be negative
- `categoryId`: Required, must be positive

#### Expected Status Codes
- `201 Created`: Product created successfully
- `400 Bad Request`: Validation errors
- `404 Not Found`: Category not found
- `409 Conflict`: Duplicate resource (if applicable)
- `500 Internal Server Error`: Unexpected errors

**Section sources**
- [ProductController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L30)
- [ProductRequest.java:14-31](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L14-L31)
- [ProductServiceImpl.java:24-40](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L40)

### Product Retrieval Endpoints
**Endpoint**: `GET /api/v1/products`
**Purpose**: Retrieve all products

**Response Schema**
```json
{
  "success": true,
  "message": "string",
  "data": [
    {
      "id": 0,
      "name": "string",
      "description": "string",
      "price": 0,
      "stock": 0,
      "imageUrl": "string",
      "categoryId": 0,
      "categoryName": "string",
      "createdAt": "2023-01-01T00:00:00Z"
    }
  ]
}
```

**Expected Status Codes**
- `200 OK`: Products retrieved successfully
- `500 Internal Server Error`: Unexpected errors

**Section sources**
- [ProductController.java:32-37](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L32-L37)
- [ProductServiceImpl.java:68-73](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L68-L73)

### Product Retrieval by ID
**Endpoint**: `GET /api/v1/products/{id}`
**Path Parameter**: `id` (Long, required)
**Purpose**: Retrieve a specific product by identifier

**Expected Status Codes**
- `200 OK`: Product retrieved successfully
- `404 Not Found`: Product not found
- `500 Internal Server Error`: Unexpected errors

**Section sources**
- [ProductController.java:39-44](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L39-L44)
- [ProductServiceImpl.java:61-66](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L61-L66)

### Product Update Endpoint
**Endpoint**: `PUT /api/v1/products/{id}`
**Path Parameter**: `id` (Long, required)
**Purpose**: Update an existing product

**Expected Status Codes**
- `200 OK`: Product updated successfully
- `400 Bad Request`: Validation errors
- `404 Not Found`: Product or category not found
- `500 Internal Server Error`: Unexpected errors

**Section sources**
- [ProductController.java:46-51](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L46-L51)
- [ProductServiceImpl.java:42-59](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L42-L59)

### Product Deletion Endpoint
**Endpoint**: `DELETE /api/v1/products/{id}`
**Path Parameter**: `id` (Long, required)
**Purpose**: Delete a product

**Expected Status Codes**
- `200 OK`: Product deleted successfully
- `404 Not Found`: Product not found
- `500 Internal Server Error`: Unexpected errors

**Section sources**
- [ProductController.java:53-58](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L53-L58)
- [ProductServiceImpl.java:75-81](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L75-L81)

## Dependency Analysis
The Product Management API demonstrates clear dependency relationships:

```mermaid
classDiagram
class ProductController {
+createProduct(request) ResponseEntity
+getAllProducts() ResponseEntity
+getProductById(id) ResponseEntity
+updateProduct(id, request) ResponseEntity
+deleteProduct(id) ResponseEntity
}
class ProductService {
<<interface>>
+createProduct(request) ProductResponse
+updateProduct(id, request) ProductResponse
+getProductById(id) ProductResponse
+getAllProducts() ProductResponse[]
+deleteProduct(id) void
}
class ProductServiceImpl {
-productRepository ProductRepository
-categoryRepository CategoryRepository
+createProduct(request) ProductResponse
+updateProduct(id, request) ProductResponse
+getProductById(id) ProductResponse
+getAllProducts() ProductResponse[]
+deleteProduct(id) void
}
class ProductRepository {
<<interface>>
+findByCategoryId(categoryId) Product[]
}
class ProductRequest {
+String name
+String description
+BigDecimal price
+Integer stock
+String imageUrl
+Long categoryId
}
class ProductResponse {
+Long id
+String name
+String description
+BigDecimal price
+Integer stock
+String imageUrl
+Long categoryId
+String categoryName
+LocalDateTime createdAt
}
class ApiResponse {
+boolean success
+String message
+T data
+success(message, data) ApiResponse
+error(message) ApiResponse
}
ProductController --> ProductService : "depends on"
ProductServiceImpl ..|> ProductService : "implements"
ProductController --> ProductRequest : "uses"
ProductController --> ProductResponse : "returns"
ProductController --> ApiResponse : "wraps"
ProductServiceImpl --> ProductRepository : "uses"
ProductServiceImpl --> ProductResponse : "maps to"
```

**Diagram sources**
- [ProductController.java:21-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L21-L59)
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [ProductServiceImpl.java:17-96](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L17-L96)
- [ProductRepository.java:9-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L9-L12)
- [ProductRequest.java:11-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L11-L32)
- [ProductResponse.java:9-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L21)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)

**Section sources**
- [ProductController.java:21-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L21-L59)
- [ProductServiceImpl.java:17-96](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L17-L96)

## Performance Considerations
- **Lazy Loading**: Category association uses lazy loading to avoid unnecessary joins
- **Stream Processing**: Bulk operations use Java streams for efficient processing
- **Database Constraints**: Foreign key constraints ensure referential integrity
- **Pagination**: Consider implementing pagination for large product catalogs
- **Caching**: Implement caching strategies for frequently accessed products

## Troubleshooting Guide

### Common Error Scenarios

#### Validation Errors (400 Bad Request)
When request validation fails, the API returns:
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "fieldName": "errorMessage"
  }
}
```

#### Resource Not Found (404 Not Found)
When a product or category does not exist:
```json
{
  "success": false,
  "message": "Product not found with id: 1",
  "data": null
}
```

#### Duplicate Resource (409 Conflict)
When attempting to create duplicate resources:
```json
{
  "success": false,
  "message": "Duplicate resource",
  "data": null
}
```

#### Internal Server Error (500)
For unexpected server errors:
```json
{
  "success": false,
  "message": "An unexpected error occurred: errorMessage",
  "data": null
}
```

### Error Handling Flow
```mermaid
flowchart TD
Request["HTTP Request"] --> Validation["Bean Validation"]
Validation --> Valid{"Valid?"}
Valid --> |No| ValidationError["Validation Error Handler"]
Valid --> |Yes| BusinessLogic["Business Logic"]
BusinessLogic --> ResourceExists{"Resource Exists?"}
ResourceExists --> |No| NotFound["Resource Not Found Handler"]
ResourceExists --> |Yes| Success["Success Response"]
ValidationError --> ErrorResponse["ApiResponse Error"]
NotFound --> ErrorResponse
Success --> ApiResponse["ApiResponse Wrapper"]
ErrorResponse --> ApiResponse
```

**Diagram sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ProductRequest.java:14-31](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L14-L31)

**Section sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ResourceNotFoundException.java:3-7](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java#L3-L7)
- [DuplicateResourceException.java:3-8](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java#L3-L8)

## Conclusion
The Product Management API provides a robust, well-structured solution for e-commerce product operations. It follows RESTful principles, implements comprehensive validation, and uses a standardized response format. The API supports all essential CRUD operations with proper error handling and consistent data modeling through DTOs and domain entities.

Key strengths include:
- Clear separation of concerns through layered architecture
- Comprehensive validation using Bean Validation
- Standardized ApiResponse wrapper for consistent responses
- Proper error handling with appropriate HTTP status codes
- Well-defined DTO contracts for request/response data

## Appendices

### Database Schema
The product catalog uses a relational schema with proper foreign key constraints:

```mermaid
erDiagram
CATEGORIES {
bigint id PK
varchar name UK
text description
datetime created_at
datetime updated_at
}
PRODUCTS {
bigint id PK
bigint category_id FK
varchar name
text description
decimal price
int stock
varchar image_url
datetime created_at
datetime updated_at
}
CATEGORIES ||--o{ PRODUCTS : "has many"
```

**Diagram sources**
- [schema.sql:6-27](file://schema.sql#L6-L27)

### API Usage Examples

#### Creating a Product with Categories
**Request**:
```
POST /api/v1/products
Content-Type: application/json

{
  "name": "Wireless Headphones",
  "description": "Premium noise-cancelling headphones",
  "price": 199.99,
  "stock": 50,
  "imageUrl": "https://example.com/headphones.jpg",
  "categoryId": 1
}
```

**Response**:
```
HTTP/1.1 201 Created
Content-Type: application/json

{
  "success": true,
  "message": "Product created successfully",
  "data": {
    "id": 1,
    "name": "Wireless Headphones",
    "description": "Premium noise-cancelling headphones",
    "price": 199.99,
    "stock": 50,
    "imageUrl": "https://example.com/headphones.jpg",
    "categoryId": 1,
    "categoryName": "Electronics",
    "createdAt": "2023-01-01T10:30:00Z"
  }
}
```

#### Filtering Products by Category
While the current implementation retrieves all products, the repository includes a method for category filtering:
```java
// ProductRepository method
List<Product> findByCategoryId(Long categoryId);
```

**Section sources**
- [schema.sql:6-27](file://schema.sql#L6-L27)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)