# Development Guidelines & Best Practices

<cite>
**Referenced Files in This Document**
- [CatalogApplication.java](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java)
- [OpenApiConfig.java](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java)
- [ProductController.java](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java)
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java)
- [ProductService.java](file://src/main/java/com/ecommerce/catalog/service/ProductService.java)
- [CategoryService.java](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [CategoryServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java)
- [ProductRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java)
- [CategoryRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java)
- [ProductResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java)
- [CategoryResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)
- [Product.java](file://src/main/java/com/ecommerce/catalog/entity/Product.java)
- [Category.java](file://src/main/java/com/ecommerce/catalog/entity/Category.java)
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java)
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)
- [DuplicateResourceException.java](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)
- [pom.xml](file://pom.xml)
- [application.properties](file://src/main/resources/application.properties)
- [ERD.md](file://ERD.md)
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
8. [Testing Strategies](#testing-strategies)
9. [Code Review & Pull Request Guidelines](#code-review--pull-request-guidelines)
10. [Quality Assurance Practices](#quality-assurance-practices)
11. [Adding New Features & Extending Functionality](#adding-new-features--extending-functionality)
12. [Troubleshooting Guide](#troubleshooting-guide)
13. [Conclusion](#conclusion)

## Introduction
This document defines development guidelines and best practices for the E-Commerce Product Catalog project. It consolidates coding standards, naming conventions, architectural patterns, SOLID adherence, DTO and validation usage, exception handling, testing strategies, and operational practices. The goal is to ensure consistent, maintainable, and scalable development across the codebase.

## Project Structure
The project follows a layered architecture with clear separation of concerns:
- Presentation: REST controllers expose endpoints for product and category management.
- Application: Services encapsulate business logic and orchestrate domain operations.
- Persistence: JPA repositories abstract data access.
- Domain: Entities model business concepts with auditing support.
- DTOs: Request/response transfer objects decouple APIs from internal models.
- Configuration: OpenAPI configuration and Spring Boot application entry point.
- Exceptions: Centralized global exception handling for consistent error responses.

```mermaid
graph TB
subgraph "Presentation Layer"
PC["ProductController"]
CC["CategoryController"]
end
subgraph "Application Layer"
PS["ProductService"]
CS["CategoryService"]
PSI["ProductServiceImpl"]
CSI["CategoryServiceImpl"]
end
subgraph "Persistence Layer"
PR["ProductRepository"]
CR["CategoryRepository"]
end
subgraph "Domain Layer"
PE["Product Entity"]
CE["Category Entity"]
end
subgraph "DTO Layer"
PRQ["ProductRequest"]
CReq["CategoryRequest"]
PRES["ProductResponse"]
CRES["CategoryResponse"]
AR["ApiResponse"]
end
subgraph "Configuration"
APP["CatalogApplication"]
OAC["OpenApiConfig"]
end
subgraph "Exceptions"
GEH["GlobalExceptionHandler"]
DRE["DuplicateResourceException"]
RNF["ResourceNotFoundException"]
end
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
CC --> CReq
PSI --> PRES
CSI --> CRES
APP --> OAC
GEH --> DRE
GEH --> RNF
```

**Diagram sources**
- [CatalogApplication.java:1-14](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L1-L14)
- [OpenApiConfig.java:1-23](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L1-L23)
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [CategoryController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L1-L60)
- [ProductService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L1-L15)
- [CategoryService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L1-L15)
- [ProductServiceImpl.java:1-97](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L1-L97)
- [CategoryServiceImpl.java:1-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L1-L79)
- [ProductRepository.java:1-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L1-L13)
- [CategoryRepository.java:1-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L1-L10)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)
- [Category.java:1-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L1-L41)
- [ProductRequest.java:1-33](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L1-L33)
- [CategoryRequest.java:1-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L1-L14)
- [ProductResponse.java:1-22](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L1-L22)
- [CategoryResponse.java:1-16](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L1-L16)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)
- [GlobalExceptionHandler.java:1-47](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L1-L47)
- [DuplicateResourceException.java:1-9](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java#L1-L9)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)

**Section sources**
- [CatalogApplication.java:1-14](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L1-L14)
- [OpenApiConfig.java:1-23](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L1-L23)

## Core Components
- Controllers: Expose REST endpoints for CRUD operations on products and categories. They validate requests, delegate to services, and wrap responses using a unified ApiResponse envelope.
- Services: Define business contracts and implement core logic. They coordinate repositories and handle cross-entity validations.
- Repositories: Extend Spring Data JPA to provide data access capabilities with custom query methods.
- Entities: Model domain concepts with JPA annotations and auditing support.
- DTOs: Encapsulate request/response payloads with validation constraints and builder-style construction.
- Exception Handling: Centralized advice handles domain-specific and validation exceptions consistently.

**Section sources**
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [CategoryController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L1-L60)
- [ProductService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L1-L15)
- [CategoryService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L1-L15)
- [ProductServiceImpl.java:1-97](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L1-L97)
- [CategoryServiceImpl.java:1-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L1-L79)
- [ProductRepository.java:1-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L1-L13)
- [CategoryRepository.java:1-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L1-L10)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)
- [Category.java:1-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L1-L41)
- [ProductRequest.java:1-33](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L1-L33)
- [CategoryRequest.java:1-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L1-L14)
- [ProductResponse.java:1-22](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L1-L22)
- [CategoryResponse.java:1-16](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L1-L16)
- [GlobalExceptionHandler.java:1-47](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L1-L47)

## Architecture Overview
The system adheres to a layered architecture:
- Presentation: Controllers handle HTTP requests and responses.
- Application: Services encapsulate business rules and coordinate domain operations.
- Persistence: Repositories abstract persistence concerns.
- Domain: Entities represent business concepts with JPA and auditing.
- Configuration: OpenAPI and Spring Boot configuration enable API documentation and application startup.

```mermaid
graph TB
Client["Client"] --> PC["ProductController"]
Client --> CC["CategoryController"]
PC --> PS["ProductService"]
CC --> CS["CategoryService"]
PS --> PSI["ProductServiceImpl"]
CS --> CSI["CategoryServiceImpl"]
PSI --> PR["ProductRepository"]
CSI --> CR["CategoryRepository"]
PSI --> PE["Product Entity"]
CSI --> CE["Category Entity"]
PC --> AR["ApiResponse"]
CC --> AR
```

**Diagram sources**
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [CategoryController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L1-L60)
- [ProductService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L1-L15)
- [CategoryService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L1-L15)
- [ProductServiceImpl.java:1-97](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L1-L97)
- [CategoryServiceImpl.java:1-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L1-L79)
- [ProductRepository.java:1-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L1-L13)
- [CategoryRepository.java:1-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L1-L10)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)
- [Category.java:1-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L1-L41)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)

## Detailed Component Analysis

### Controllers: Product and Category
- Responsibilities:
  - Validate incoming requests using @Valid.
  - Delegate to respective service interfaces.
  - Wrap responses using ApiResponse for consistent structure.
- Patterns:
  - Lombok @RequiredArgsConstructor for constructor injection.
  - Swagger @Tag and @Operation for API documentation.
- HTTP semantics:
  - Use appropriate status codes (201 for creation, 200 for success, 404 for missing resources).

```mermaid
sequenceDiagram
participant Client as "Client"
participant PC as "ProductController"
participant PS as "ProductService"
participant PSI as "ProductServiceImpl"
participant PR as "ProductRepository"
participant PE as "Product Entity"
Client->>PC : "POST /api/v1/products"
PC->>PS : "createProduct(ProductRequest)"
PS->>PSI : "delegate"
PSI->>PR : "save(Product)"
PR-->>PSI : "persisted Product"
PSI-->>PS : "ProductResponse"
PS-->>PC : "ProductResponse"
PC-->>Client : "201 ApiResponse<ProductResponse>"
```

**Diagram sources**
- [ProductController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L30)
- [ProductService.java](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L9)
- [ProductServiceImpl.java:24-40](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L40)
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)

**Section sources**
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [CategoryController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L1-L60)

### Services: Business Contracts and Implementations
- Interfaces define method contracts for product and category operations.
- Implementations:
  - Validate existence of related entities (e.g., category for product).
  - Map between DTOs and entities.
  - Handle exceptions and return consistent responses.

```mermaid
classDiagram
class ProductService {
+createProduct(request) ProductResponse
+updateProduct(id, request) ProductResponse
+getProductById(id) ProductResponse
+getAllProducts() ProductResponse[]
+deleteProduct(id) void
}
class CategoryService {
+createCategory(request) CategoryResponse
+getAllCategories() CategoryResponse[]
+getCategoryById(id) CategoryResponse
+updateCategory(id, request) CategoryResponse
+deleteCategory(id) void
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
class CategoryServiceImpl {
-categoryRepository CategoryRepository
+createCategory(request) CategoryResponse
+getAllCategories() CategoryResponse[]
+getCategoryById(id) CategoryResponse
+updateCategory(id, request) CategoryResponse
+deleteCategory(id) void
}
ProductService <|.. ProductServiceImpl
CategoryService <|.. CategoryServiceImpl
```

**Diagram sources**
- [ProductService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L1-L15)
- [CategoryService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L1-L15)
- [ProductServiceImpl.java:1-97](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L1-L97)
- [CategoryServiceImpl.java:1-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L1-L79)

**Section sources**
- [ProductService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L1-L15)
- [CategoryService.java:1-15](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L1-L15)
- [ProductServiceImpl.java:1-97](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L1-L97)
- [CategoryServiceImpl.java:1-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L1-L79)

### DTO Pattern and Validation
- Request DTOs:
  - Enforce constraints using Jakarta Bean Validation annotations.
  - Use Lombok @Data for concise POJOs.
- Response DTOs:
  - Use Lombok @Data and @Builder for immutable-like structures.
- ApiResponse:
  - Standardized wrapper for all HTTP responses.

```mermaid
classDiagram
class ProductRequest {
+String name
+String description
+BigDecimal price
+Integer stock
+String imageUrl
+Long categoryId
}
class CategoryRequest {
+String name
+String description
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
class CategoryResponse {
+Long id
+String name
+String description
+LocalDateTime createdAt
}
class ApiResponse {
+boolean success
+String message
+Object data
}
```

**Diagram sources**
- [ProductRequest.java:1-33](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L1-L33)
- [CategoryRequest.java:1-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L1-L14)
- [ProductResponse.java:1-22](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L1-L22)
- [CategoryResponse.java:1-16](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L1-L16)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)

**Section sources**
- [ProductRequest.java:1-33](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L1-L33)
- [CategoryRequest.java:1-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L1-L14)
- [ProductResponse.java:1-22](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L1-L22)
- [CategoryResponse.java:1-16](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L1-L16)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)

### Entities and Repositories
- Entities:
  - Use JPA annotations (@Entity, @Table, @Column).
  - Enable auditing via @CreatedDate and @LastModifiedDate with AuditingEntityListener.
- Repositories:
  - Extend JpaRepository for standard CRUD.
  - Add custom finder methods (e.g., findByCategoryId).

```mermaid
erDiagram
CATEGORY {
bigint id PK
string name UK
text description
timestamp createdAt
timestamp updatedAt
}
PRODUCT {
bigint id PK
string name
text description
decimal price
int stock
string imageUrl
bigint category_id FK
timestamp createdAt
timestamp updatedAt
}
CATEGORY ||--o{ PRODUCT : "has many"
```

**Diagram sources**
- [Category.java:1-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L1-L41)
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L9)

**Section sources**
- [Product.java:1-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L1-L50)
- [Category.java:1-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L1-L41)
- [ProductRepository.java:1-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L1-L13)
- [CategoryRepository.java:1-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L1-L10)

### Exception Handling
- GlobalExceptionHandler centralizes:
  - Resource not found handling.
  - Duplicate resource handling.
  - Validation exception mapping to field-level errors.
  - Generic catch-all for unexpected errors.

```mermaid
flowchart TD
Start(["Exception Thrown"]) --> CheckType{"Exception Type"}
CheckType --> |ResourceNotFoundException| NotFound["Return 404 ApiResponse"]
CheckType --> |DuplicateResourceException| Conflict["Return 409 ApiResponse"]
CheckType --> |MethodArgumentNotValidException| ValidationErr["Map Field Errors<br/>Return 400 ApiResponse"]
CheckType --> |Other| InternalErr["Return 500 ApiResponse"]
NotFound --> End(["Response Sent"])
Conflict --> End
ValidationErr --> End
InternalErr --> End
```

**Diagram sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)
- [DuplicateResourceException.java:1-9](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java#L1-L9)

**Section sources**
- [GlobalExceptionHandler.java:1-47](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L1-L47)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)
- [DuplicateResourceException.java:1-9](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java#L1-L9)

## Dependency Analysis
External dependencies and configuration:
- Spring Boot Starter Web for REST and MVC.
- Springdoc OpenAPI for API documentation.
- Spring Data JPA and Hibernate for persistence.
- Lombok for boilerplate reduction.
- Jakarta Validation for bean validation.

```mermaid
graph TB
POM["pom.xml"] --> WEB["spring-boot-starter-web"]
POM --> OPENAPI["springdoc-openapi-ui"]
POM --> DATAJPA["spring-boot-starter-data-jpa"]
POM --> VALIDATION["jakarta-validation-api"]
POM --> LOMBOK["lombok"]
POM --> DB["h2 / postgresql (via properties)"]
```

**Diagram sources**
- [pom.xml](file://pom.xml)
- [application.properties](file://src/main/resources/application.properties)

**Section sources**
- [pom.xml](file://pom.xml)
- [application.properties](file://src/main/resources/application.properties)

## Performance Considerations
- Lazy loading and fetch strategies:
  - Use LAZY fetching for associations to avoid N+1 selects.
- Pagination and sorting:
  - Prefer Pageable for large datasets in controllers/services.
- Caching:
  - Introduce Spring Cache for repeated reads of immutable data (e.g., categories).
- Query optimization:
  - Use projection DTOs to limit selected columns.
  - Add database indexes for frequently filtered columns (e.g., category name).
- Auditing overhead:
  - Keep auditing fields minimal; avoid unnecessary updates to updatedAt.
- Memory management:
  - Stream large collections when mapping to DTOs.
  - Avoid retaining large object graphs unnecessarily.

[No sources needed since this section provides general guidance]

## Testing Strategies
- Unit tests:
  - Mock repositories and services to test controller and service logic in isolation.
  - Verify ApiResponse wrapping and HTTP status codes.
- Integration tests:
  - Use @DataJpaTest for repository layers.
  - Use @WebMvcTest for controller layers with @MockBean for services.
  - Use @ImportAutoConfiguration for OpenAPI configuration in tests.
- Exception handling tests:
  - Assert proper error responses for validation failures and missing resources.
- DTO mapping tests:
  - Validate that entity-to-DTO conversions preserve data integrity.
- Test data:
  - Use @BeforeEach to seed test data and clean up after each test.

[No sources needed since this section doesn't analyze specific files]

## Code Review & Pull Request Guidelines
- Naming conventions:
  - Classes: PascalCase.
  - Methods: camelCase.
  - Constants: UPPER_SNAKE_CASE.
  - Packages: lowercase.
- Lombok usage:
  - Prefer @RequiredArgsConstructor for dependency injection.
  - Use @Builder for immutable DTOs; avoid excessive setters.
- Validation:
  - Apply constraints on DTOs; keep business rules in services.
- Separation of concerns:
  - Controllers only handle HTTP concerns; services encapsulate business logic.
- Error handling:
  - Throw domain-specific exceptions; handle centrally in GlobalExceptionHandler.
- API documentation:
  - Annotate controllers with @Tag and @Operation; keep OpenAPI accurate.
- PR checklist:
  - Tests included.
  - No commented-out code.
  - Clear commit messages and PR descriptions.
  - Minimal diff; focused changes.

[No sources needed since this section doesn't analyze specific files]

## Quality Assurance Practices
- Static analysis:
  - Enforce code style and checkstyle rules via Maven plugins.
- Security:
  - Validate inputs and escape outputs; avoid SQL injection via JPQL.
- Observability:
  - Log at appropriate levels; avoid sensitive data in logs.
- CI/CD:
  - Run tests and linters in pipeline; gate deployments on success.

[No sources needed since this section doesn't analyze specific files]

## Adding New Features & Extending Functionality
- Follow the established layers:
  - Add DTOs under dto/request and dto/response.
  - Add entity under entity; define relationships and indexes.
  - Add repository under repository; implement custom queries.
  - Add service interface and implementation under service and service/impl.
  - Add controller under controller; annotate with @Tag and @Operation.
  - Update GlobalExceptionHandler if new domain exceptions are introduced.
- Maintain DTO pattern:
  - Keep request/response DTOs separate from entities.
- Preserve ApiResponse:
  - Wrap all controller responses using ApiResponse.
- Keep validation close to DTOs:
  - Use Jakarta Validation annotations on DTOs.
- Audit trail:
  - Ensure auditing fields are present on new entities.

[No sources needed since this section doesn't analyze specific files]

## Troubleshooting Guide
- Validation failures:
  - Ensure @Valid is applied on controller method parameters.
  - Confirm GlobalExceptionHandler maps MethodArgumentNotValidException to field errors.
- Resource not found:
  - Verify repository existence checks and exception throwing.
- Duplicate resource:
  - Confirm repository uniqueness checks and DuplicateResourceException usage.
- OpenAPI documentation:
  - Validate OpenApiConfig bean and swagger annotations.

**Section sources**
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)
- [ProductServiceImpl.java:77-81](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L77-L81)
- [CategoryServiceImpl.java:24-26](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L26)
- [OpenApiConfig.java:13-21](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L13-L21)

## Conclusion
This guide consolidates the development practices and architectural decisions in the E-Commerce Product Catalog project. By adhering to layered architecture, DTO patterns, centralized validation and exception handling, and SOLID principles, the team can maintain a consistent, scalable, and robust codebase. Follow the provided guidelines for adding features, writing tests, and conducting code reviews to ensure high-quality outcomes.