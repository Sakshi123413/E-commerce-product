# Exception Handling & Error Management

<cite>
**Referenced Files in This Document**
- [GlobalExceptionHandler.java](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java)
- [ResourceNotFoundException.java](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java)
- [DuplicateResourceException.java](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java)
- [ApiResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [CategoryServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java)
- [ProductRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java)
- [CategoryRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java)
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java)
- [application.properties](file://src/main/resources/application.properties)
- [CatalogApplication.java](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java)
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
This document explains the exception handling and error management system in the E-Commerce Product Catalog. It focuses on the centralized error handling mechanism, custom exception types, error response formats, and practical strategies for handling common scenarios such as invalid inputs, duplicate resources, and missing resources. It also outlines logging and debugging approaches, and discusses internationalization considerations for user-friendly error messaging.

## Project Structure
The error handling system spans several packages:
- exception: Contains custom exceptions and the global exception handler
- dto.response: Defines the standardized error response envelope
- service.impl: Implements business logic and throws custom exceptions
- dto.request: Provides validation constraints used by Spring MVC validation
- repository: Exposes repository methods that may trigger persistence-related errors
- resources: Application configuration including logging and SQL behavior

```mermaid
graph TB
subgraph "Exception Layer"
GEH["GlobalExceptionHandler.java"]
RNF["ResourceNotFoundException.java"]
DRF["DuplicateResourceException.java"]
end
subgraph "DTO Layer"
AR["ApiResponse.java"]
PR["ProductRequest.java"]
CR["CategoryRequest.java"]
end
subgraph "Service Layer"
PS["ProductServiceImpl.java"]
CS["CategoryServiceImpl.java"]
end
subgraph "Repository Layer"
PRepo["ProductRepository.java"]
CRepo["CategoryRepository.java"]
end
subgraph "Config"
APP["application.properties"]
CA["CatalogApplication.java"]
end
PS --> RNF
CS --> DRF
GEH --> AR
PS --> PRepo
CS --> CRepo
PR --> PS
CR --> CS
APP --> PS
APP --> CS
CA --> PS
CA --> CS
```

**Diagram sources**
- [GlobalExceptionHandler.java:14-46](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L14-L46)
- [ResourceNotFoundException.java:3-7](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java#L3-L7)
- [DuplicateResourceException.java:3-8](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java#L3-L8)
- [ApiResponse.java:12-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L12-L31)
- [ProductServiceImpl.java:24-81](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L81)
- [CategoryServiceImpl.java:23-67](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L23-L67)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)
- [CatalogApplication.java:7-12](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L7-L12)

**Section sources**
- [GlobalExceptionHandler.java:14-46](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L14-L46)
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)

## Core Components
- GlobalExceptionHandler: Centralized error handler using Spring’s @RestControllerAdvice. It maps custom exceptions to HTTP responses and handles validation errors and unexpected exceptions.
- ResourceNotFoundException: A runtime exception indicating a resource was not found.
- DuplicateResourceException: A runtime exception indicating a duplicate resource conflict.
- ApiResponse: Standardized error/success envelope used across all error responses.
- Service implementations: Throw custom exceptions during business validations and persistence checks.
- Request DTOs: Define validation constraints that trigger MethodArgumentNotValidException.

Key behaviors:
- ResourceNotFound triggers HTTP 404 with an error envelope.
- DuplicateResource triggers HTTP 409 with an error envelope.
- Validation failures trigger HTTP 400 with a structured error map keyed by field.
- Unexpected errors trigger HTTP 500 with a generic message.

**Section sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ResourceNotFoundException.java:3-7](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java#L3-L7)
- [DuplicateResourceException.java:3-8](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java#L3-L8)
- [ApiResponse.java:17-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L31)
- [ProductServiceImpl.java:26-78](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L26-L78)
- [CategoryServiceImpl.java:24-66](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L66)
- [ProductRequest.java:14-31](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L14-L31)
- [CategoryRequest.java:9-12](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L9-L12)

## Architecture Overview
The error handling pipeline routes exceptions from controllers/services to the GlobalExceptionHandler, which produces a uniform ApiResponse envelope with appropriate HTTP status codes.

```mermaid
sequenceDiagram
participant Client as "Client"
participant Controller as "ProductController"
participant Service as "ProductServiceImpl"
participant Repo as "ProductRepository"
participant Handler as "GlobalExceptionHandler"
participant DTO as "ApiResponse"
Client->>Controller : "HTTP Request"
Controller->>Service : "Call business method"
Service->>Repo : "Persistence operation"
Repo-->>Service : "Throws persistence error"
Service-->>Controller : "Throws ResourceNotFoundException"
Controller-->>Handler : "Exception propagated"
Handler->>DTO : "Build error envelope"
Handler-->>Client : "HTTP 404 with error payload"
```

**Diagram sources**
- [ProductServiceImpl.java:26-78](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L26-L78)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [GlobalExceptionHandler.java:17-25](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L25)
- [ApiResponse.java:25-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L25-L31)

## Detailed Component Analysis

### GlobalExceptionHandler
Responsibilities:
- Handles ResourceNotFoundException and returns HTTP 404 with an error envelope.
- Handles DuplicateResourceException and returns HTTP 409 with an error envelope.
- Handles MethodArgumentNotValidException and returns HTTP 400 with a map of field-level validation errors.
- Handles all other uncaught exceptions and returns HTTP 500 with a generic message.

Error response format:
- success: false
- message: Human-readable error message
- data: null for single error; map of field -> message for validation errors

Status code mapping:
- 404 Not Found for ResourceNotFoundException
- 409 Conflict for DuplicateResourceException
- 400 Bad Request for validation errors
- 500 Internal Server Error for unexpected exceptions

**Section sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ApiResponse.java:17-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L31)

### Custom Exceptions
- ResourceNotFoundException: Thrown when a requested resource does not exist. Used in ProductServiceImpl and CategoryServiceImpl for missing entities.
- DuplicateResourceException: Thrown when attempting to create a resource that already exists. Used in CategoryServiceImpl for duplicate names.

Behavior:
- Both extend RuntimeException and carry a message describing the failure.
- GlobalExceptionHandler maps them to distinct HTTP statuses for precise client handling.

**Section sources**
- [ResourceNotFoundException.java:3-7](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java#L3-L7)
- [DuplicateResourceException.java:3-8](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java#L3-L8)
- [ProductServiceImpl.java:26-78](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L26-L78)
- [CategoryServiceImpl.java:24-66](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L66)

### Validation Handling
Validation constraints in request DTOs:
- ProductRequest enforces non-blank name, numeric constraints for price and stock, and positive category ID.
- CategoryRequest enforces non-blank name.

When validation fails:
- Spring raises MethodArgumentNotValidException.
- GlobalExceptionHandler converts it into a structured error map keyed by field name.

**Section sources**
- [ProductRequest.java:14-31](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L14-L31)
- [CategoryRequest.java:9-12](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L9-L12)
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)

### Error Response Envelope (ApiResponse)
Structure:
- success: boolean flag indicating failure
- message: human-readable error/success message
- data: payload or null

Static helpers:
- error(message): builds an error envelope
- success(message, data): builds a success envelope

Used by:
- GlobalExceptionHandler for all error responses
- Services for successful responses (not covered here)

**Section sources**
- [ApiResponse.java:12-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L12-L31)
- [GlobalExceptionHandler.java:19,24,35-39,44](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L19,L24,L35-L39,L44)

### Service-Level Exception Scenarios
- Product creation/update: Validates category existence; throws ResourceNotFoundException if missing.
- Product deletion: Checks existence; throws ResourceNotFoundException if absent.
- Category creation: Checks uniqueness by name; throws DuplicateResourceException if duplicate.
- Category update/delete: Validates existence; throws ResourceNotFoundException if absent.

These scenarios ensure consistent error signaling across the API surface.

**Section sources**
- [ProductServiceImpl.java:26-78](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L26-L78)
- [CategoryServiceImpl.java:24-66](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L66)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)

### Repository-Level Behavior
- ProductRepository extends JpaRepository; standard JPA operations may throw persistence exceptions.
- CategoryRepository exposes existsByName; used to detect duplicates before creation.

Implications:
- Persistence exceptions propagate up to GlobalExceptionHandler, which maps them to HTTP 500 via the catch-all handler.

**Section sources**
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)

## Architecture Overview
The system centralizes error handling through a single @RestControllerAdvice. Business logic throws custom exceptions, while validation errors are captured by Spring MVC. GlobalExceptionHandler translates all exceptions into a consistent ApiResponse envelope with appropriate HTTP status codes.

```mermaid
classDiagram
class GlobalExceptionHandler {
+handleResourceNotFoundException(ex)
+handleDuplicateResourceException(ex)
+handleValidationExceptions(ex)
+handleGlobalException(ex)
}
class ResourceNotFoundException
class DuplicateResourceException
class ApiResponse {
+success
+message
+data
+error(message)
+success(message,data)
}
class ProductServiceImpl
class CategoryServiceImpl
class ProductRepository
class CategoryRepository
GlobalExceptionHandler --> ApiResponse : "builds"
ProductServiceImpl --> ResourceNotFoundException : "throws"
CategoryServiceImpl --> DuplicateResourceException : "throws"
ProductServiceImpl --> ProductRepository : "uses"
CategoryServiceImpl --> CategoryRepository : "uses"
```

**Diagram sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ResourceNotFoundException.java:3-7](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java#L3-L7)
- [DuplicateResourceException.java:3-8](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java#L3-L8)
- [ApiResponse.java:12-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L12-L31)
- [ProductServiceImpl.java:26-78](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L26-L78)
- [CategoryServiceImpl.java:24-66](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L66)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)

## Detailed Component Analysis

### Validation Flow
```mermaid
flowchart TD
Start(["Request Received"]) --> Validate["Spring Validation"]
Validate --> Valid{"Valid?"}
Valid --> |Yes| ServiceCall["Service Method Call"]
Valid --> |No| BuildErrors["Collect Field Errors"]
BuildErrors --> ApiResponse["Build ApiResponse with errors"]
ApiResponse --> Return400["Return HTTP 400"]
ServiceCall --> Success["Return Success Response"]
Success --> Return2xx["Return HTTP 2xx"]
```

**Diagram sources**
- [GlobalExceptionHandler.java:27-40](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L40)
- [ProductRequest.java:14-31](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L14-L31)
- [CategoryRequest.java:9-12](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L9-L12)

### Resource Not Found Flow
```mermaid
sequenceDiagram
participant Client as "Client"
participant Controller as "ProductController"
participant Service as "ProductServiceImpl"
participant Repo as "ProductRepository"
participant Handler as "GlobalExceptionHandler"
Client->>Controller : "GET /products/{id}"
Controller->>Service : "getProductById(id)"
Service->>Repo : "findById(id)"
Repo-->>Service : "empty result"
Service-->>Controller : "throw ResourceNotFoundException"
Controller-->>Handler : "Exception propagated"
Handler-->>Client : "HTTP 404 with error envelope"
```

**Diagram sources**
- [ProductServiceImpl.java:62-65](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L62-L65)
- [GlobalExceptionHandler.java:17-20](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L20)
- [ApiResponse.java:25-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L25-L31)

### Duplicate Resource Flow
```mermaid
sequenceDiagram
participant Client as "Client"
participant Controller as "CategoryController"
participant Service as "CategoryServiceImpl"
participant Repo as "CategoryRepository"
participant Handler as "GlobalExceptionHandler"
Client->>Controller : "POST /categories"
Controller->>Service : "createCategory(request)"
Service->>Repo : "existsByName(name)"
Repo-->>Service : "true"
Service-->>Controller : "throw DuplicateResourceException"
Controller-->>Handler : "Exception propagated"
Handler-->>Client : "HTTP 409 with error envelope"
```

**Diagram sources**
- [CategoryServiceImpl.java:24-26](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L26)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)
- [GlobalExceptionHandler.java:22-25](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L22-L25)
- [ApiResponse.java:25-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L25-L31)

## Dependency Analysis
- GlobalExceptionHandler depends on ApiResponse for response envelopes and on Spring MVC for exception detection.
- Services depend on repositories and throw custom exceptions to signal business errors.
- Request DTOs define validation constraints that trigger validation exceptions.
- application.properties configures JPA/Hibernate behavior, which influences persistence exceptions.

```mermaid
graph LR
GEH["GlobalExceptionHandler"] --> AR["ApiResponse"]
PS["ProductServiceImpl"] --> RNF["ResourceNotFoundException"]
CS["CategoryServiceImpl"] --> DRF["DuplicateResourceException"]
PS --> PRepo["ProductRepository"]
CS --> CRepo["CategoryRepository"]
PR["ProductRequest"] --> PS
CR["CategoryRequest"] --> CS
APP["application.properties"] --> PS
APP --> CS
```

**Diagram sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ApiResponse.java:12-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L12-L31)
- [ProductServiceImpl.java:26-78](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L26-L78)
- [CategoryServiceImpl.java:24-66](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L66)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)
- [ProductRequest.java:14-31](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L14-L31)
- [CategoryRequest.java:9-12](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L9-L12)
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)

**Section sources**
- [GlobalExceptionHandler.java:17-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L17-L45)
- [ProductServiceImpl.java:26-78](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L26-L78)
- [CategoryServiceImpl.java:24-66](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L66)
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)

## Performance Considerations
- Centralized exception handling avoids repetitive try/catch blocks in controllers, reducing overhead and improving maintainability.
- Validation errors are aggregated into a single map, minimizing response payload size compared to multiple error entries.
- Using ApiResponse reduces serialization overhead by standardizing the envelope shape.

[No sources needed since this section provides general guidance]

## Troubleshooting Guide
Common scenarios and strategies:
- Resource not found: Verify IDs and ensure entities exist before invoking update/delete operations. Confirm repository queries return results.
- Duplicate resource: Check uniqueness constraints in the database and repository methods before creation.
- Validation failures: Review request DTO constraints and ensure client sends valid data according to the defined rules.
- Unexpected errors: Inspect logs for stack traces and ensure application.properties enables SQL logging for debugging persistence issues.

Logging configuration:
- SQL logging is enabled via application.properties to aid in diagnosing persistence-related issues.

Debugging techniques:
- Enable SQL logging to observe executed statements and constraints violations.
- Add targeted logging in services around repository calls to capture context.
- Use Swagger/OpenAPI endpoints to test error conditions quickly.

**Section sources**
- [application.properties:11-12](file://src/main/resources/application.properties#L11-L12)
- [ProductServiceImpl.java:26-78](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L26-L78)
- [CategoryServiceImpl.java:24-66](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L66)

## Conclusion
The exception handling system provides a robust, centralized mechanism for managing errors across the API. Custom exceptions clearly communicate business errors, while GlobalExceptionHandler ensures consistent HTTP status codes and response envelopes. Validation errors are surfaced with field-level details, and unexpected errors are captured with a safe fallback. Together with logging configuration and service-level checks, this design improves reliability, debuggability, and user experience.

[No sources needed since this section summarizes without analyzing specific files]

## Appendices

### Error Response Format Reference
- success: false for errors
- message: human-readable error description
- data: null for single error; map of field -> message for validation errors

**Section sources**
- [ApiResponse.java:17-31](file://src/main/java/com/ecommerce/catalog/dto/response/ApiResponse.java#L17-L31)
- [GlobalExceptionHandler.java:27-45](file://src/main/java/com/ecommerce/catalog/exception/GlobalExceptionHandler.java#L27-L45)

### Internationalization Considerations
- Current messages are hardcoded in exceptions and DTOs.
- Recommended enhancements:
  - Externalize messages to property files with keys.
  - Use Spring’s MessageSource to resolve locale-specific messages.
  - Configure LocaleResolver and Accept-Language header support.
  - Ensure validation messages are localized by annotating constraints with message keys.

[No sources needed since this section provides general guidance]