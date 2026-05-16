# Project Overview

<cite>
**Referenced Files in This Document**
- [CatalogApplication.java](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java)
- [pom.xml](file://pom.xml)
- [application.properties](file://src/main/resources/application.properties)
- [openapi.yaml](file://openapi.yaml)
- [ERD.md](file://ERD.md)
- [Product.java](file://src/main/java/com/ecommerce/catalog/entity/Product.java)
- [Category.java](file://src/main/java/com/ecommerce/catalog/entity/Category.java)
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java)
- [ProductService.java](file://src/main/java/com/ecommerce/catalog/service/ProductService.java)
- [CategoryService.java](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [CategoryServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java)
- [ProductController.java](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java)
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java)
- [ProductRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java)
- [CategoryRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java)
- [ProductResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java)
- [CategoryResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)
- [DuplicateResourceException.java](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)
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

## Introduction
This project is a Spring Boot-based RESTful API service designed to manage product and category data for e-commerce applications. It provides a clean, layered architecture with explicit separation of concerns, robust validation, comprehensive API documentation via OpenAPI/Swagger, and centralized error handling. The system targets backend developers building scalable e-commerce solutions and supports core product catalog operations such as creating, reading, updating, and deleting products and categories.

Key capabilities:
- Product CRUD operations with validation and audit timestamps
- Category management with unique naming constraints
- Centralized API documentation using OpenAPI/Swagger
- Comprehensive error handling with domain-specific exceptions
- Layered architecture with Repository pattern for persistence

## Project Structure
The project follows a conventional Maven layout with a Java package structure organized by layers:
- config: Application configuration (OpenAPI)
- controller: REST endpoints for Product and Category
- service: Business logic interfaces and implementations
- repository: JPA repositories extending Spring Data JPA
- entity: JPA entities with auditing support
- dto: Request/response transfer objects
- exception: Global exception handling and domain exceptions

```mermaid
graph TB
subgraph "Configuration"
CFG["OpenApiConfig.java"]
end
subgraph "Controllers"
PC["ProductController.java"]
CC["CategoryController.java"]
end
subgraph "Services"
PSI["ProductServiceImpl.java"]
CSI["CategoryServiceImpl.java"]
PS["ProductService.java"]
CS["CategoryService.java"]
end
subgraph "Repositories"
PR["ProductRepository.java"]
CR["CategoryRepository.java"]
end
subgraph "Entities"
PE["Product.java"]
CE["Category.java"]
end
subgraph "DTOs"
PRQ["ProductRequest.java"]
CRQ["CategoryRequest.java"]
PRSP["ProductResponse.java"]
CRSP["CategoryResponse.java"]
AR["ApiResponse.java"]
end
subgraph "Exceptions"
GEH["GlobalExceptionHandler.java"]
DRE["DuplicateResourceException.java"]
RNE["ResourceNotFoundException.java"]
end
CFG --> PC
CFG --> CC
PC --> PS
CC --> CS
PS --> PSI
CS --> CSI
PSI --> PR
CSI --> CR
PSI --> PE
CSI --> CE
PR --> PE
CR --> CE
PC --> PRQ
PC --> PRSP
CC --> CRQ
CC --> CRSP
GEH --> DRE
GEH --> RNE
```

**Diagram sources**
- [CatalogApplication.java:1-14](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L1-L14)
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [CategoryServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java)
- [ProductService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L1-L15)
- [CategoryService.java](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java)
- [ProductRepository.java:1-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L1-L13)
- [CategoryRepository.java:1-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L1-L10)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)
- [Category.java:1-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L1-L41)
- [ProductRequest.java:1-33](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L1-L33)
- [CategoryRequest.java:1-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L1-L14)
- [ProductResponse.java:1-22](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L1-L22)
- [CategoryResponse.java:1-16](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L1-L16)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)
- [DuplicateResourceException.java](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)

**Section sources**
- [CatalogApplication.java:1-14](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L1-L14)
- [pom.xml:1-70](file://pom.xml#L1-L70)
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)

## Core Components
- Application bootstrap and auditing: The main application class enables Spring Boot auto-configuration and JPA auditing for automatic timestamp management.
- Controllers: REST endpoints expose product and category operations under versioned paths with standardized response envelopes.
- Services: Business logic interfaces define contracts for product and category operations; implementations coordinate repositories and handle cross-cutting concerns.
- Repositories: Extending Spring Data JPA simplifies persistence operations and custom queries.
- Entities: JPA entities model the product-category relationship with auditing and foreign key constraints.
- DTOs: Request/response DTOs encapsulate API payloads and responses with validation constraints.
- Exception handling: Global exception handler centralizes error responses for domain-specific exceptions.

**Section sources**
- [CatalogApplication.java:1-14](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L1-L14)
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [ProductService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L1-L15)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [ProductRepository.java:1-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L1-L13)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)
- [ProductRequest.java:1-33](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L1-L33)
- [ProductResponse.java:1-22](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L1-L22)
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)

## Architecture Overview
The system follows a layered architecture with clear separation between presentation, business, and persistence layers. The Repository pattern is used to abstract data access, while DTOs decouple API contracts from internal entities. OpenAPI/Swagger provides interactive API documentation, and global exception handling ensures consistent error responses.

```mermaid
graph TB
Client["Client Applications"] --> API["REST Controllers"]
API --> Service["Service Layer"]
Service --> Repo["Repository Layer"]
Repo --> DB["MySQL Database"]
subgraph "Controllers"
PC["ProductController"]
CC["CategoryController"]
end
subgraph "Services"
PSI["ProductServiceImpl"]
CSI["CategoryServiceImpl"]
end
subgraph "Repositories"
PR["ProductRepository"]
CR["CategoryRepository"]
end
subgraph "Entities"
PE["Product"]
CE["Category"]
end
API --> PC
API --> CC
PSI --> PR
CSI --> CR
PR --> PE
CR --> CE
```

**Diagram sources**
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [CategoryServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java)
- [ProductRepository.java:1-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L1-L13)
- [CategoryRepository.java:1-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L1-L10)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)
- [Category.java:1-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L1-L41)

## Detailed Component Analysis

### Data Model and Relationships
The product-category relationship is modeled as a one-to-many association with cascading deletes. The ERD defines primary keys, foreign keys, uniqueness constraints, and audit columns.

```mermaid
erDiagram
CATEGORY {
bigint id PK
varchar name UK
text description
datetime created_at
datetime updated_at
}
PRODUCT {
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
CATEGORY ||--o{ PRODUCT : "has many"
```

**Diagram sources**
- [ERD.md:1-32](file://ERD.md#L1-L32)
- [Category.java:1-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L1-L41)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)

**Section sources**
- [ERD.md:1-32](file://ERD.md#L1-L32)
- [Category.java:1-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L1-L41)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)

### Product Management API Flow
The product management workflow demonstrates request validation, service orchestration, repository persistence, and standardized response formatting.

```mermaid
sequenceDiagram
participant C as "Client"
participant PC as "ProductController"
participant S as "ProductServiceImpl"
participant R as "ProductRepository"
participant DB as "MySQL"
C->>PC : "POST /api/v1/products"
PC->>S : "createProduct(ProductRequest)"
S->>R : "save(entity)"
R->>DB : "INSERT INTO products"
DB-->>R : "success"
R-->>S : "Product entity"
S-->>PC : "ProductResponse"
PC-->>C : "201 ApiResponse<ProductResponse>"
```

**Diagram sources**
- [ProductController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L30)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [ProductRepository.java:1-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L1-L13)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)

**Section sources**
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [ProductRepository.java:1-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L1-L13)

### Validation and Request Contracts
Validation constraints ensure data integrity at the API boundary. ProductRequest enforces non-blank names, positive prices and stock quantities, and required category IDs. CategoryRequest enforces non-blank names.

```mermaid
flowchart TD
Start(["Request Received"]) --> ValidateName["Validate 'name' constraints"]
ValidateName --> NameValid{"Name valid?"}
NameValid --> |No| Return400["Return 400 with validation errors"]
NameValid --> |Yes| ValidatePrice["Validate 'price' > 0"]
ValidatePrice --> PriceValid{"Price valid?"}
PriceValid --> |No| Return400
PriceValid --> |Yes| ValidateStock["Validate 'stock' >= 0"]
ValidateStock --> StockValid{"Stock valid?"}
StockValid --> |No| Return400
StockValid --> |Yes| ValidateCat["Validate 'categoryId' > 0"]
ValidateCat --> CatValid{"Category ID valid?"}
CatValid --> |No| Return400
CatValid --> |Yes| Proceed["Proceed to Service Layer"]
Return400 --> End(["End"])
Proceed --> End
```

**Diagram sources**
- [ProductRequest.java:1-33](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L1-L33)
- [CategoryRequest.java:1-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L1-L14)

**Section sources**
- [ProductRequest.java:1-33](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L1-L33)
- [CategoryRequest.java:1-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L1-L14)

### API Documentation with OpenAPI/Swagger
The project integrates springdoc-openapi to generate interactive API documentation. The OpenAPI specification defines endpoints for product and category management, including request/response schemas and status codes.

```mermaid
graph TB
Spec["openapi.yaml"] --> Docs["Swagger UI"]
Spec --> Redoc["ReDoc"]
Docs --> Endpoints["Product & Category Endpoints"]
Redoc --> Endpoints
```

**Diagram sources**
- [openapi.yaml:1-262](file://openapi.yaml#L1-L262)

**Section sources**
- [openapi.yaml:1-262](file://openapi.yaml#L1-L262)
- [application.properties:18-21](file://src/main/resources/application.properties#L18-L21)

### Error Handling Strategy
Global exception handling centralizes error responses for duplicate resources and missing resources, ensuring consistent HTTP semantics and structured messages.

```mermaid
sequenceDiagram
participant C as "Client"
participant PC as "ProductController"
participant GEH as "GlobalExceptionHandler"
participant DRE as "DuplicateResourceException"
participant RNE as "ResourceNotFoundException"
C->>PC : "Request"
PC->>GEH : "Exception thrown"
alt Duplicate resource
GEH->>DRE : "Catch DuplicateResourceException"
DRE-->>GEH : "Exception details"
else Resource not found
GEH->>RNE : "Catch ResourceNotFoundException"
RNE-->>GEH : "Exception details"
end
GEH-->>C : "Standardized error response"
```

**Diagram sources**
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)
- [DuplicateResourceException.java](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)

**Section sources**
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)
- [DuplicateResourceException.java](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)

## Dependency Analysis
The project leverages Spring Boot 3.2.5 with Java 17, integrating Spring Web MVC, Spring Data JPA, Bean Validation, MySQL Connector/J, Lombok, and springdoc-openapi. Maven manages dependencies and build lifecycle.

```mermaid
graph TB
App["CatalogApplication"] --> SBWeb["spring-boot-starter-web"]
App --> SBJPA["spring-boot-starter-data-jpa"]
App --> SBVal["spring-boot-starter-validation"]
App --> MySQL["mysql-connector-j"]
App --> Lombok["lombok"]
App --> OpenAPI["springdoc-openapi-ui"]
Build["Maven Build"] --> Plugins["spring-boot-maven-plugin"]
```

**Diagram sources**
- [pom.xml:19-51](file://pom.xml#L19-L51)
- [CatalogApplication.java:1-14](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L1-L14)

**Section sources**
- [pom.xml:1-70](file://pom.xml#L1-L70)
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)

## Performance Considerations
- Use pagination for large datasets when retrieving products or categories.
- Leverage database indexes on frequently queried columns (e.g., category name, product name).
- Minimize N+1 queries by fetching categories alongside products when needed.
- Enable connection pooling and tune database parameters for production workloads.
- Monitor JPA query performance and consider batch operations for bulk updates.

## Troubleshooting Guide
Common issues and resolutions:
- Database connectivity failures: Verify JDBC URL, credentials, and MySQL server availability.
- Schema synchronization problems: Review JPA DDL auto settings and ensure proper database permissions.
- Validation errors: Confirm request payloads match DTO constraints defined in request DTOs.
- Missing resources: Ensure IDs exist before performing update or delete operations.
- OpenAPI/Swagger not accessible: Check configured paths and ensure springdoc dependencies are present.

**Section sources**
- [application.properties:3-21](file://src/main/resources/application.properties#L3-L21)
- [ProductRequest.java:1-33](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L1-L33)
- [CategoryRequest.java:1-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L1-L14)
- [openapi.yaml:18-21](file://openapi.yaml#L18-L21)

## Conclusion
This E-Commerce Product Catalog project delivers a robust, maintainable foundation for product and category management in e-commerce systems. Its layered architecture, strong validation, comprehensive API documentation, and centralized error handling make it suitable for backend teams seeking a reliable catalog service. The modular design supports scalability, testability, and future enhancements such as advanced filtering, search indexing, and asynchronous processing.