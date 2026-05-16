# Category Management API

<cite>
**Referenced Files in This Document**
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java)
- [CategoryService.java](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java)
- [CategoryServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java)
- [Category.java](file://src/main/java/com/ecommerce/catalog/entity/Category.java)
- [CategoryRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java)
- [CategoryResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)
- [DuplicateResourceException.java](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)
- [openapi.yaml](file://openapi.yaml)
- [schema.sql](file://schema.sql)
- [application.properties](file://src/main/resources/application.properties)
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
This document provides comprehensive API documentation for Category Management endpoints. It covers all HTTP methods (POST, GET, PUT, DELETE) for category CRUD operations, including URL patterns, request/response schemas, parameter requirements, status codes, validation rules, error handling patterns, and the ApiResponse wrapper format. Practical examples demonstrate category creation, retrieval, updates, deletion, listing, and handling duplicate category names. Content-Type requirements, authentication considerations, and response formatting standards are also addressed.

## Project Structure
The Category Management API follows a layered architecture:
- Controller layer exposes REST endpoints under /api/v1/categories
- Service layer implements business logic and coordinates repository access
- Repository layer handles persistence via Spring Data JPA
- DTOs define request/response contracts
- Exception handlers centralize error responses
- OpenAPI/Swagger documents the API contract

```mermaid
graph TB
Client["Client"] --> Ctl["CategoryController"]
Ctl --> Svc["CategoryService"]
Svc --> Impl["CategoryServiceImpl"]
Impl --> Repo["CategoryRepository"]
Repo --> DB["Database"]
Svc --> M["ApiResponse"]
Ctl --> M
Ex["GlobalExceptionHandler"] --> M
```

**Diagram sources**
- [CategoryController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L17-L59)
- [CategoryServiceImpl.java:16-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L16-L79)
- [CategoryRepository.java:7-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L7-L10)
- [ApiResponse.java:12-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L12-L32)
- [GlobalExceptionHandler.java:14-46](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L14-L46)

**Section sources**
- [CategoryController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L17-L59)
- [CategoryServiceImpl.java:16-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L16-L79)
- [CategoryRepository.java:7-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L7-L10)
- [openapi.yaml:111-141](file://openapi.yaml#L111-L141)

## Core Components
- CategoryController: REST endpoints for category CRUD operations
- CategoryService: Business interface for category operations
- CategoryServiceImpl: Implementation of category operations with validation and error handling
- CategoryRepository: JPA repository for category persistence
- CategoryRequest: Validation-enabled request DTO for category creation/update
- CategoryResponse: Response DTO for category data transfer
- ApiResponse: Standardized response envelope with success flag and message
- GlobalExceptionHandler: Centralized exception handling returning ApiResponse

Key validations and constraints:
- Category name is required and must be unique (enforced at both DTO and database level)
- CategoryResponse includes createdAt timestamp from auditing

**Section sources**
- [CategoryController.java:25-58](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L25-L58)
- [CategoryRequest.java:3-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L3-L13)
- [Category.java:26-27](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L26-L27)
- [CategoryResponse.java:10-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L10-L15)
- [ApiResponse.java:12-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L12-L32)
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)

## Architecture Overview
The Category Management API adheres to REST conventions with JSON payloads. All endpoints return ApiResponse wrappers containing either data or error details. Validation failures return structured field-level errors. Business exceptions are translated into appropriate HTTP status codes.

```mermaid
sequenceDiagram
participant Client as "Client"
participant Controller as "CategoryController"
participant Service as "CategoryServiceImpl"
participant Repo as "CategoryRepository"
participant DB as "Database"
participant Handler as "GlobalExceptionHandler"
Client->>Controller : "POST /api/v1/categories" (JSON)
Controller->>Service : "createCategory(request)"
Service->>Repo : "existsByName(name)?"
Repo-->>Service : "false"
Service->>DB : "save(category)"
DB-->>Service : "saved category"
Service-->>Controller : "CategoryResponse"
Controller-->>Client : "201 ApiResponse.success"
Note over Client,DB : "On validation error"
Client->>Controller : "POST /api/v1/categories" (invalid JSON)
Controller->>Handler : "MethodArgumentNotValidException"
Handler-->>Client : "400 ApiResponse.error(validation errors)"
Note over Client,DB : "On duplicate name"
Client->>Controller : "POST /api/v1/categories" (duplicate name)
Service->>Repo : "existsByName(name)?"
Repo-->>Service : "true"
Service->>Handler : "DuplicateResourceException"
Handler-->>Client : "409 ApiResponse.error(duplicate message)"
```

**Diagram sources**
- [CategoryController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L25-L30)
- [CategoryServiceImpl.java:22-35](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L35)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)
- [GlobalExceptionHandler.java:22-25](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L22-L25)

## Detailed Component Analysis

### Endpoint Definitions

#### POST /api/v1/categories
- Purpose: Create a new category
- Request body: CategoryRequest (JSON)
- Response: ApiResponse<CategoryResponse> with HTTP 201
- Validation: name is required; uniqueness enforced
- Error responses:
  - 400: Validation failure with field-level errors
  - 409: Duplicate category name conflict
  - 500: Unexpected server error

Example request payload:
{
  "name": "Electronics",
  "description": "Electronic devices and accessories"
}

Example successful response:
{
  "success": true,
  "message": "Category created successfully",
  "data": {
    "id": 1,
    "name": "Electronics",
    "description": "Electronic devices and accessories",
    "createdAt": "2023-01-01T10:00:00Z"
  }
}

Example validation error response:
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "name": "Category name is required"
  }
}

Example duplicate name error response:
{
  "success": false,
  "message": "Category with name 'Electronics' already exists",
  "data": null
}

**Section sources**
- [CategoryController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L25-L30)
- [CategoryServiceImpl.java:22-35](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L35)
- [CategoryRequest.java:9-10](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L9-L10)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)
- [openapi.yaml:124-141](file://openapi.yaml#L124-L141)

#### GET /api/v1/categories
- Purpose: Retrieve all categories
- Response: ApiResponse<List<CategoryResponse>> with HTTP 200
- No path/query parameters
- Typical response includes an array of categories with basic details

Example response:
{
  "success": true,
  "message": "Categories fetched successfully",
  "data": [
    {
      "id": 1,
      "name": "Electronics",
      "description": "Electronic devices and accessories",
      "createdAt": "2023-01-01T10:00:00Z"
    },
    {
      "id": 2,
      "name": "Home & Kitchen",
      "description": "Household essentials",
      "createdAt": "2023-01-02T11:00:00Z"
    }
  ]
}

**Section sources**
- [CategoryController.java:32-37](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L32-L37)
- [CategoryServiceImpl.java:37-42](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L37-L42)
- [openapi.yaml:112-123](file://openapi.yaml#L112-L123)

#### GET /api/v1/categories/{id}
- Purpose: Retrieve a single category by ID
- Path parameter: id (Long)
- Response: ApiResponse<CategoryResponse> with HTTP 200
- Error response:
  - 404: Category not found

Example successful response:
{
  "success": true,
  "message": "Category fetched successfully",
  "data": {
    "id": 1,
    "name": "Electronics",
    "description": "Electronic devices and accessories",
    "createdAt": "2023-01-01T10:00:00Z"
  }
}

Example not found error response:
{
  "success": false,
  "message": "Category not found with id: 999",
  "data": null
}

**Section sources**
- [CategoryController.java:39-44](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L39-L44)
- [CategoryServiceImpl.java:44-49](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L44-L49)
- [GlobalExceptionHandler.java:17-20](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L20)
- [openapi.yaml:112-123](file://openapi.yaml#L112-L123)

#### PUT /api/v1/categories/{id}
- Purpose: Update an existing category
- Path parameter: id (Long)
- Request body: CategoryRequest (JSON)
- Response: ApiResponse<CategoryResponse> with HTTP 200
- Error responses:
  - 400: Validation failure with field-level errors
  - 404: Category not found

Example request payload:
{
  "name": "Electronics & Gadgets",
  "description": "Updated description"
}

Example successful response:
{
  "success": true,
  "message": "Category updated successfully",
  "data": {
    "id": 1,
    "name": "Electronics & Gadgets",
    "description": "Updated description",
    "createdAt": "2023-01-01T10:00:00Z"
  }
}

**Section sources**
- [CategoryController.java:46-51](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L46-L51)
- [CategoryServiceImpl.java:51-61](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L51-L61)
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)
- [openapi.yaml:112-123](file://openapi.yaml#L112-L123)

#### DELETE /api/v1/categories/{id}
- Purpose: Delete a category
- Path parameter: id (Long)
- Response: ApiResponse<Void> with HTTP 200
- Error response:
  - 404: Category not found

Example successful response:
{
  "success": true,
  "message": "Category deleted successfully",
  "data": null
}

**Section sources**
- [CategoryController.java:53-58](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L53-L58)
- [CategoryServiceImpl.java:63-68](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L63-L68)
- [GlobalExceptionHandler.java:17-20](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L20)
- [openapi.yaml:112-123](file://openapi.yaml#L112-L123)

### Request and Response Schemas

CategoryRequest (POST/PUT):
- name: string, required
- description: string, optional

CategoryResponse:
- id: integer (int64), returned by server
- name: string, returned by server
- description: string, returned by server
- createdAt: string (date-time), returned by server

ApiResponse<T>:
- success: boolean
- message: string
- data: T (nullable for Void responses)

Validation rules:
- Category name must be present (NotBlank)
- Category name must be unique across the database

Content-Type requirements:
- All requests require application/json content type
- Responses are sent as application/json

Authentication considerations:
- No explicit authentication is enforced in the controller layer
- Deployments may require adding Spring Security as needed

**Section sources**
- [CategoryRequest.java:3-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L3-L13)
- [CategoryResponse.java:10-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L10-L15)
- [ApiResponse.java:12-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L12-L32)
- [Category.java:26-27](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L26-L27)
- [application.properties:18-21](file://src/main/resources/application.properties#L18-L21)

### Workflow Examples

#### Creating a Category
- Send POST /api/v1/categories with JSON body containing name and optional description
- On success: receive 201 with ApiResponse containing CategoryResponse
- On validation error: receive 400 with field-level errors
- On duplicate name: receive 409 with conflict message

#### Listing Categories
- Send GET /api/v1/categories
- Receive 200 with ApiResponse containing an array of CategoryResponse entries

#### Retrieving a Category by ID
- Send GET /api/v1/categories/{id}
- Receive 200 with ApiResponse containing CategoryResponse
- On missing ID: receive 404

#### Updating a Category
- Send PUT /api/v1/categories/{id} with updated CategoryRequest
- Receive 200 with ApiResponse containing updated CategoryResponse
- On validation errors: receive 400 with field-level errors

#### Deleting a Category
- Send DELETE /api/v1/categories/{id}
- Receive 200 with ApiResponse confirming deletion
- On missing ID: receive 404

**Section sources**
- [CategoryController.java:25-58](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L25-L58)
- [CategoryServiceImpl.java:22-68](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L68)
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)

## Dependency Analysis
The Category Management API exhibits clean separation of concerns:
- Controller depends on CategoryService
- Service depends on CategoryRepository
- Repository extends Spring Data JPA interfaces
- Exceptions are handled centrally via GlobalExceptionHandler
- ApiResponse is reused across all endpoints

```mermaid
classDiagram
class CategoryController {
+createCategory(request)
+getAllCategories()
+getCategoryById(id)
+updateCategory(id, request)
+deleteCategory(id)
}
class CategoryService {
<<interface>>
+createCategory(request)
+getAllCategories()
+getCategoryById(id)
+updateCategory(id, request)
+deleteCategory(id)
}
class CategoryServiceImpl {
-categoryRepository : CategoryRepository
+createCategory(request)
+getAllCategories()
+getCategoryById(id)
+updateCategory(id, request)
+deleteCategory(id)
}
class CategoryRepository {
<<interface>>
+existsByName(name)
}
class Category {
+id : Long
+name : String
+description : String
+createdAt : LocalDateTime
}
class CategoryRequest {
+name : String
+description : String
}
class CategoryResponse {
+id : Long
+name : String
+description : String
+createdAt : LocalDateTime
}
class ApiResponse {
+success : boolean
+message : string
+data : T
+success(message, data)
+error(message)
}
CategoryController --> CategoryService : "depends on"
CategoryService <|.. CategoryServiceImpl : "implements"
CategoryServiceImpl --> CategoryRepository : "uses"
CategoryRepository --> Category : "manages"
CategoryController --> ApiResponse : "returns"
CategoryServiceImpl --> CategoryResponse : "maps to"
CategoryController --> CategoryRequest : "accepts"
```

**Diagram sources**
- [CategoryController.java:21-59](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L21-L59)
- [CategoryService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L8-L14)
- [CategoryServiceImpl.java:16-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L16-L79)
- [CategoryRepository.java:7-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L7-L10)
- [Category.java:20-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L20-L40)
- [CategoryRequest.java:6-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L6-L13)
- [CategoryResponse.java:8-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L8-L15)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)

**Section sources**
- [CategoryController.java:21-59](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L21-L59)
- [CategoryServiceImpl.java:16-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L16-L79)
- [CategoryRepository.java:7-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L7-L10)

## Performance Considerations
- Use pagination for large category lists when extending the API
- Consider caching for frequently accessed category metadata
- Indexes on name and createdAt improve query performance
- Batch operations should be introduced thoughtfully to maintain consistency
- Monitor repository queries and consider projections for read-heavy scenarios

## Troubleshooting Guide
Common issues and resolutions:
- Validation failures (400): Ensure name is provided and request body is valid JSON
- Duplicate category names (409): Choose a unique name or update existing category
- Not found errors (404): Verify the category ID exists before update/delete
- Internal server errors (500): Check server logs and database connectivity

Diagnostic steps:
- Confirm Content-Type: application/json
- Validate JSON schema against CategoryRequest
- Review ApiResponse.error messages for actionable details
- Check database constraints and application logs

**Section sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [CategoryServiceImpl.java:22-35](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L35)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)

## Conclusion
The Category Management API provides a robust, standardized interface for category CRUD operations. Its design emphasizes consistent response formatting via ApiResponse, centralized validation and error handling, and clear separation of concerns. The documented endpoints, schemas, and workflows enable reliable integration and predictable behavior across client applications.

## Appendices

### API Reference Summary
- Base URL: http://localhost:8080 (as configured)
- Base Path: /api/v1/categories
- Content-Type: application/json for all requests
- Authentication: Not enforced in current implementation

### Database Schema Notes
- Unique constraint on category name ensures data integrity
- Auditing fields (created_at, updated_at) support traceability
- Foreign key relationships maintained for referential integrity

**Section sources**
- [schema.sql:6-13](file://schema.sql#L6-L13)
- [application.properties:15-21](file://src/main/resources/application.properties#L15-L21)