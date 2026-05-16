# API Reference

<cite>
**Referenced Files in This Document**
- [CatalogApplication.java](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java)
- [application.properties](file://src/main/resources/application.properties)
- [OpenApiConfig.java](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java)
- [ProductController.java](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java)
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java)
- [ProductService.java](file://src/main/java/com/ecommerce/catalog/service/ProductService.java)
- [CategoryService.java](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java)
- [ProductRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java)
- [CategoryRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java)
- [ProductResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java)
- [CategoryResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)
- [Product.java](file://src/main/java/com/ecommerce/catalog/entity/Product.java)
- [Category.java](file://src/main/java/com/ecommerce/catalog/entity/Category.java)
- [openapi.yaml](file://openapi.yaml)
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
This document provides comprehensive API documentation for the E-Commerce Product Catalog RESTful API. It covers all HTTP endpoints for product and category management, including CREATE, READ, UPDATE, and DELETE operations. For each endpoint, you will find HTTP methods, URL patterns, request/response schemas, parameter requirements, and status codes. It also documents authentication requirements, content-type headers, error response formats, OpenAPI/Swagger integration, rate limiting considerations, pagination details, and API versioning strategy.

## Project Structure
The API follows a layered architecture with Spring Boot controllers, services, repositories, DTOs, entities, and configuration for OpenAPI/Swagger.

```mermaid
graph TB
subgraph "Presentation Layer"
PC["ProductController"]
CC["CategoryController"]
end
subgraph "Service Layer"
PS["ProductService"]
CS["CategoryService"]
end
subgraph "DTO Layer"
PR["ProductRequest"]
PResp["ProductResponse"]
CR["CategoryRequest"]
CResp["CategoryResponse"]
AR["ApiResponse<T>"]
end
subgraph "Persistence Layer"
PE["Product Entity"]
CE["Category Entity"]
end
subgraph "Configuration"
OA["OpenApiConfig"]
AP["application.properties"]
end
PC --> PS
CC --> CS
PS --> PR
PS --> PResp
CS --> CR
CS --> CResp
PS --> AR
CS --> AR
PS --> PE
CS --> CE
OA --> AP
```

**Diagram sources**
- [ProductController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L59)
- [CategoryController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L17-L59)
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [CategoryService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L8-L14)
- [ProductRequest.java:11-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L11-L32)
- [ProductResponse.java:9-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L21)
- [CategoryRequest.java:6-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L6-L13)
- [CategoryResponse.java:8-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L8-L15)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)
- [Product.java:12-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L49)
- [Category.java:12-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L40)
- [OpenApiConfig.java:10-22](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L10-L22)
- [application.properties:18-20](file://src/main/resources/application.properties#L18-L20)

**Section sources**
- [CatalogApplication.java:7-12](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L7-L12)
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)
- [OpenApiConfig.java:10-22](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L10-L22)

## Core Components
- Controllers expose REST endpoints under versioned base paths.
- Services define the business operations and orchestrate DTOs and entities.
- DTOs encapsulate request/response structures with validation constraints.
- Entities model persistence and relationships.
- OpenAPI/Swagger configuration enables interactive docs and specification export.

Key implementation references:
- Product endpoints: [ProductController.java:25-58](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L58)
- Category endpoints: [CategoryController.java:25-58](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L25-L58)
- Request/response DTOs: [ProductRequest.java:11-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L11-L32), [CategoryRequest.java:6-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L6-L13), [ProductResponse.java:9-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L21), [CategoryResponse.java:8-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L8-L15)
- Unified response wrapper: [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)
- Exception handling: [GlobalExceptionHandler.java:14-46](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L14-L46)
- OpenAPI/Swagger configuration: [OpenApiConfig.java:10-22](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L10-L22), [application.properties:18-20](file://src/main/resources/application.properties#L18-L20)

**Section sources**
- [ProductController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L59)
- [CategoryController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L17-L59)
- [ProductRequest.java:11-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L11-L32)
- [CategoryRequest.java:6-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L6-L13)
- [ProductResponse.java:9-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L21)
- [CategoryResponse.java:8-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L8-L15)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)
- [GlobalExceptionHandler.java:14-46](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L14-L46)
- [OpenApiConfig.java:10-22](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L10-L22)
- [application.properties:18-20](file://src/main/resources/application.properties#L18-L20)

## Architecture Overview
The API follows a clean architecture with explicit separation of concerns:
- Controllers handle HTTP requests and responses.
- Services encapsulate business logic and coordinate DTOs.
- Repositories manage persistence (not shown here but implied by service contracts).
- DTOs decouple HTTP contracts from persistence models.
- OpenAPI/Swagger integrates via configuration beans and properties.

```mermaid
sequenceDiagram
participant Client as "Client"
participant Controller as "ProductController"
participant Service as "ProductService"
participant Handler as "GlobalExceptionHandler"
Client->>Controller : "POST /api/v1/products"
Controller->>Controller : "Validate @RequestBody ProductRequest"
Controller->>Service : "createProduct(request)"
Service-->>Controller : "ProductResponse"
Controller->>Controller : "Wrap in ApiResponse"
Controller-->>Client : "201 Created + ApiResponse<ProductResponse>"
Note over Controller,Handler : "If validation fails, GlobalExceptionHandler returns 400 with ApiResponse<errors>"
```

**Diagram sources**
- [ProductController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L30)
- [ProductService.java](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L9)
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)
- [ApiResponse.java:17-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L31)

**Section sources**
- [ProductController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L59)
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [GlobalExceptionHandler.java:14-46](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L14-L46)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)

## Detailed Component Analysis

### Authentication and Authorization
- No explicit authentication or authorization mechanisms are present in the controllers or configuration.
- Clients should treat endpoints as public unless otherwise secured by upstream infrastructure (e.g., API gateway, reverse proxy, or additional Spring Security configuration not included here).

[No sources needed since this section provides general guidance derived from absence of security code]

### Content-Type and Headers
- All request bodies are JSON.
- Accept headers are flexible; responses are served with wildcard media type wrapping.
- Ensure requests include Content-Type: application/json.

**Section sources**
- [ProductController.java:27-29](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L27-L29)
- [CategoryController.java:27-29](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L27-L29)
- [openapi.yaml:48-53](file://openapi.yaml#L48-L53)

### Error Response Format
All error responses use the unified ApiResponse wrapper with success=false and message/data fields. Specific HTTP status mappings:
- Validation failures: 400 with ApiResponse<map of field errors>
- Not found: 404 with ApiResponse<Void>
- Conflict: 409 with ApiResponse<Void>
- Internal server error: 500 with ApiResponse<Void>

```mermaid
flowchart TD
Start(["Exception Thrown"]) --> Type{"Exception Type"}
Type --> |MethodArgumentNotValidException| V["Build ApiResponse<map> with 'Validation failed'"]
Type --> |ResourceNotFoundException| NF["Build ApiResponse<Void> with NOT_FOUND"]
Type --> |DuplicateResourceException| CF["Build ApiResponse<Void> with CONFLICT"]
Type --> |Other| IE["Build ApiResponse<Void> with INTERNAL_SERVER_ERROR"]
V --> End(["Return ResponseEntity"])
NF --> End
CF --> End
IE --> End
```

**Diagram sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ApiResponse.java:25-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L25-L31)

**Section sources**
- [GlobalExceptionHandler.java:14-46](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L14-L46)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)

### API Versioning Strategy
- Base paths are versioned: /api/v1/products and /api/v1/categories.
- Version is reflected in OpenAPI metadata and server URL.

**Section sources**
- [ProductController.java](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L18)
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L18)
- [openapi.yaml:11-14](file://openapi.yaml#L11-L14)

### Pagination Details
- No pagination is implemented in current endpoints.
- getAllProducts and getAllCategories return full lists without page parameters.

**Section sources**
- [ProductController.java:32-37](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L32-L37)
- [CategoryController.java:32-37](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L32-L37)

### Rate Limiting Considerations
- No rate limiting is implemented in the current codebase.
- Consider adding rate limiting at the application or infrastructure level if needed.

[No sources needed since this section provides general guidance]

### OpenAPI/Swagger Integration
- Interactive documentation is exposed at /swagger-ui.html.
- OpenAPI specification is exported at /v3/api-docs.
- Configuration sets title, description, version, contact, and license.

Access URLs:
- Interactive UI: http://localhost:8080/swagger-ui.html
- Specification: http://localhost:8080/v3/api-docs

**Section sources**
- [application.properties:18-20](file://src/main/resources/application.properties#L18-L20)
- [OpenApiConfig.java:10-22](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L10-L22)
- [openapi.yaml:1-11](file://openapi.yaml#L1-L11)

### Product Endpoints

#### Create Product
- Method: POST
- URL: /api/v1/products
- Request body: ProductRequest
- Response: ApiResponse<ProductResponse> with 201 Created
- Validation: Required fields enforced by DTO constraints

Example request body (ProductRequest):
- name: string (required)
- description: string (optional)
- price: number (required, positive)
- stock: integer (required, non-negative)
- imageUrl: string (optional)
- categoryId: integer (required, positive)

Example response body (ApiResponse<ProductResponse>):
- success: boolean
- message: string
- data: ProductResponse

Status codes:
- 201 Created on successful creation
- 400 Bad Request on validation failure
- 409 Conflict on duplicate resource
- 500 Internal Server Error on unexpected error

**Section sources**
- [ProductController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L30)
- [ProductRequest.java:11-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L11-L32)
- [ProductResponse.java:9-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L21)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)

#### Get All Products
- Method: GET
- URL: /api/v1/products
- Response: ApiResponse<List<ProductResponse>> with 200 OK
- Pagination: Not implemented; returns full list

Status codes:
- 200 OK on success
- 500 Internal Server Error on unexpected error

**Section sources**
- [ProductController.java:32-37](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L32-L37)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)

#### Get Product by ID
- Method: GET
- URL: /api/v1/products/{id}
- Path variable: id (integer, required)
- Response: ApiResponse<ProductResponse> with 200 OK

Status codes:
- 200 OK on success
- 404 Not Found if product does not exist
- 500 Internal Server Error on unexpected error

**Section sources**
- [ProductController.java:39-44](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L39-L44)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)
- [GlobalExceptionHandler.java:17-20](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L20)

#### Update Product
- Method: PUT
- URL: /api/v1/products/{id}
- Path variable: id (integer, required)
- Request body: ProductRequest
- Response: ApiResponse<ProductResponse> with 200 OK

Status codes:
- 200 OK on success
- 400 Bad Request on validation failure
- 404 Not Found if product does not exist
- 409 Conflict on duplicate resource
- 500 Internal Server Error on unexpected error

**Section sources**
- [ProductController.java:46-51](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L46-L51)
- [ProductRequest.java:11-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L11-L32)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)

#### Delete Product
- Method: DELETE
- URL: /api/v1/products/{id}
- Path variable: id (integer, required)
- Response: ApiResponse<Void> with 200 OK

Status codes:
- 200 OK on success
- 404 Not Found if product does not exist
- 500 Internal Server Error on unexpected error

**Section sources**
- [ProductController.java:53-58](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L53-L58)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)
- [GlobalExceptionHandler.java:17-20](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L20)

### Category Endpoints

#### Create Category
- Method: POST
- URL: /api/v1/categories
- Request body: CategoryRequest
- Response: ApiResponse<CategoryResponse> with 201 Created

Example request body (CategoryRequest):
- name: string (required)
- description: string (optional)

Example response body (ApiResponse<CategoryResponse>):
- success: boolean
- message: string
- data: CategoryResponse

Status codes:
- 201 Created on successful creation
- 400 Bad Request on validation failure
- 409 Conflict on duplicate resource
- 500 Internal Server Error on unexpected error

**Section sources**
- [CategoryController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L25-L30)
- [CategoryRequest.java:6-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L6-L13)
- [CategoryResponse.java:8-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L8-L15)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)

#### Get All Categories
- Method: GET
- URL: /api/v1/categories
- Response: ApiResponse<List<CategoryResponse>> with 200 OK

Status codes:
- 200 OK on success
- 500 Internal Server Error on unexpected error

**Section sources**
- [CategoryController.java:32-37](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L32-L37)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)

#### Get Category by ID
- Method: GET
- URL: /api/v1/categories/{id}
- Path variable: id (integer, required)
- Response: ApiResponse<CategoryResponse> with 200 OK

Status codes:
- 200 OK on success
- 404 Not Found if category does not exist
- 500 Internal Server Error on unexpected error

**Section sources**
- [CategoryController.java:39-44](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L39-L44)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)
- [GlobalExceptionHandler.java:17-20](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L20)

#### Update Category
- Method: PUT
- URL: /api/v1/categories/{id}
- Path variable: id (integer, required)
- Request body: CategoryRequest
- Response: ApiResponse<CategoryResponse> with 200 OK

Status codes:
- 200 OK on success
- 400 Bad Request on validation failure
- 404 Not Found if category does not exist
- 409 Conflict on duplicate resource
- 500 Internal Server Error on unexpected error

**Section sources**
- [CategoryController.java:46-51](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L46-L51)
- [CategoryRequest.java:6-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L6-L13)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)

#### Delete Category
- Method: DELETE
- URL: /api/v1/categories/{id}
- Path variable: id (integer, required)
- Response: ApiResponse<Void> with 200 OK

Status codes:
- 200 OK on success
- 404 Not Found if category does not exist
- 500 Internal Server Error on unexpected error

**Section sources**
- [CategoryController.java:53-58](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L53-L58)
- [ApiResponse.java:17-23](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L23)
- [GlobalExceptionHandler.java:17-20](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L20)

## Dependency Analysis
The controllers depend on services, which operate on DTOs and entities. The OpenAPI configuration and application properties enable interactive documentation and specification export.

```mermaid
graph LR
PC["ProductController"] --> PS["ProductService"]
CC["CategoryController"] --> CS["CategoryService"]
PS --> PR["ProductRequest"]
PS --> PResp["ProductResponse"]
CS --> CR["CategoryRequest"]
CS --> CResp["CategoryResponse"]
PS --> AR["ApiResponse<T>"]
CS --> AR
PS --> PE["Product Entity"]
CS --> CE["Category Entity"]
OA["OpenApiConfig"] --> AP["application.properties"]
```

**Diagram sources**
- [ProductController.java:23-23](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L23-L23)
- [CategoryController.java:23-23](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L23-L23)
- [ProductService.java:9-13](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L9-L13)
- [CategoryService.java:9-13](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L9-L13)
- [ProductRequest.java:11-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L11-L32)
- [ProductResponse.java:9-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L21)
- [CategoryRequest.java:6-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L6-L13)
- [CategoryResponse.java:8-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L8-L15)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)
- [Product.java:12-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L49)
- [Category.java:12-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L40)
- [OpenApiConfig.java:10-22](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L10-L22)
- [application.properties:18-20](file://src/main/resources/application.properties#L18-L20)

**Section sources**
- [ProductController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L59)
- [CategoryController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L17-L59)
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [CategoryService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L8-L14)
- [ApiResponse.java:8-32](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L8-L32)
- [Product.java:12-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L49)
- [Category.java:12-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L40)
- [OpenApiConfig.java:10-22](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L10-L22)
- [application.properties:18-20](file://src/main/resources/application.properties#L18-L20)

## Performance Considerations
- Current endpoints do not implement pagination; large datasets may impact memory and response times.
- Consider adding pagination parameters (page, size) and cursor-based pagination for scalable reads.
- Implement caching for read-heavy endpoints (GET /api/v1/products and GET /api/v1/categories) where appropriate.
- Add database indexes on frequently queried fields (e.g., category_id, name).

[No sources needed since this section provides general guidance]

## Troubleshooting Guide
Common issues and resolutions:
- Validation errors: Ensure all required fields are present and meet constraints (e.g., price > 0, stock >= 0, categoryId > 0).
- Not found errors: Verify resource IDs exist before performing updates or deletions.
- Conflict errors: Address duplicate resource conflicts (e.g., unique category name).
- Unexpected errors: Check server logs for stack traces; the global handler returns generic messages for unhandled exceptions.

**Section sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ProductRequest.java:14-31](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L14-L31)
- [CategoryRequest.java:9-12](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L9-L12)

## Conclusion
This API provides a solid foundation for product and category management with versioned endpoints, unified response/error formats, and integrated OpenAPI/Swagger documentation. Enhancements such as pagination, rate limiting, and optional authentication can be introduced to scale and secure the API further.

[No sources needed since this section summarizes without analyzing specific files]

## Appendices

### Data Models

```mermaid
erDiagram
CATEGORY {
bigint id PK
string name UK
string description
datetime createdAt
datetime updatedAt
}
PRODUCT {
bigint id PK
string name
string description
decimal price
int stock
string imageUrl
bigint category_id FK
datetime createdAt
datetime updatedAt
}
CATEGORY ||--o{ PRODUCT : "contains"
```

**Diagram sources**
- [Category.java:20-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L20-L40)
- [Product.java:12-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L49)

### OpenAPI/Swagger Access
- Interactive UI: http://localhost:8080/swagger-ui.html
- Specification: http://localhost:8080/v3/api-docs

**Section sources**
- [application.properties:18-20](file://src/main/resources/application.properties#L18-L20)
- [openapi.yaml:1-11](file://openapi.yaml#L1-L11)