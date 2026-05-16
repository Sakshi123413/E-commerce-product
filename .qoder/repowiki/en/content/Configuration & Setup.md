# Configuration & Setup

<cite>
**Referenced Files in This Document**
- [application.properties](file://src/main/resources/application.properties)
- [OpenApiConfig.java](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java)
- [pom.xml](file://pom.xml)
- [openapi.yaml](file://openapi.yaml)
- [schema.sql](file://schema.sql)
- [CatalogApplication.java](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java)
- [ProductController.java](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java)
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java)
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
This document provides comprehensive configuration documentation for the E-Commerce Product Catalog application. It covers all application.properties settings, database connectivity, JPA/Hibernate properties, server configuration, logging behavior, and OpenAPI/Swagger integration. It also explains how to externalize configuration via environment variables, manage environment-specific profiles, and apply production-ready tuning. Security, CORS, and rate limiting are discussed conceptually with guidance on where to apply them in the stack.

## Project Structure
The configuration surface spans a small set of focused files:
- Application configuration is centralized in application.properties.
- OpenAPI/Swagger configuration is defined programmatically via a Spring bean and complemented by an OpenAPI YAML specification.
- Database schema is defined in schema.sql.
- Maven dependencies define runtime behavior for web, JPA, MySQL driver, and OpenAPI UI.

```mermaid
graph TB
A["application.properties"] --> B["Spring Boot Auto-Configuration"]
B --> C["DataSource (MySQL)"]
B --> D["JPA/Hibernate"]
B --> E["Web MVC"]
F["OpenApiConfig.java"] --> G["springdoc-openapi UI"]
H["openapi.yaml"] --> G
I["schema.sql"] --> C
J["pom.xml"] --> E
J --> C
J --> D
J --> G
```

**Diagram sources**
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)
- [OpenApiConfig.java:1-23](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L1-L23)
- [openapi.yaml:1-262](file://openapi.yaml#L1-L262)
- [schema.sql:1-28](file://schema.sql#L1-L28)
- [pom.xml:1-70](file://pom.xml#L1-L70)

**Section sources**
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)
- [pom.xml:1-70](file://pom.xml#L1-L70)

## Core Components
This section documents the primary configuration areas and their roles.

- Application metadata
  - spring.application.name: Sets the application’s logical name used by various Spring components and monitoring integrations.

- Database connectivity
  - spring.datasource.url: JDBC URL for connecting to MySQL.
  - spring.datasource.username: Database user.
  - spring.datasource.password: Database password.
  - spring.datasource.driver-class-name: JDBC driver class for MySQL Connector/J.

- JPA and Hibernate
  - spring.jpa.hibernate.ddl-auto: Controls schema generation strategy; here set to update.
  - spring.jpa.show-sql: Enables SQL logging for development.
  - spring.jpa.properties.hibernate.format_sql: Formats SQL logs for readability.
  - spring.jpa.properties.hibernate.dialect: Specifies MySQL dialect for Hibernate.

- Server configuration
  - server.port: HTTP port the application listens on.

- OpenAPI and Swagger UI
  - springdoc.api-docs.path: Path to expose OpenAPI JSON.
  - springdoc.swagger-ui.path: Path to serve Swagger UI.

Notes:
- Logging levels are not explicitly configured in application.properties; defaults apply. To enable debug logging for specific packages, add logging.level entries.
- No explicit connection pool settings are present; defaults apply. Consider adding HikariCP settings for production.

**Section sources**
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)

## Architecture Overview
The configuration architecture ties together Spring Boot auto-configuration, datasource/JPA, web MVC, and OpenAPI/Swagger.

```mermaid
graph TB
subgraph "Runtime"
SBA["Spring Boot App"]
DS["DataSource"]
ORM["JPA/Hibernate"]
WEB["Web MVC"]
OAS["OpenAPI/Springdoc"]
end
CFG["application.properties"] --> SBA
SBA --> DS
SBA --> ORM
SBA --> WEB
SBA --> OAS
OASY["openapi.yaml"] --> OAS
OACFG["OpenApiConfig.java"] --> OAS
```

**Diagram sources**
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)
- [OpenApiConfig.java:1-23](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L1-L23)
- [openapi.yaml:1-262](file://openapi.yaml#L1-L262)

## Detailed Component Analysis

### OpenAPI and Swagger UI Configuration
- Programmatic OpenAPI info bean
  - The OpenApiConfig bean defines API metadata (title, description, version, contact, license) and is registered as a Spring bean.
- OpenAPI YAML
  - The openapi.yaml file defines servers, paths, tags, and schemas for the API. It aligns with the documented endpoints and DTOs.
- Springdoc paths
  - springdoc.api-docs.path controls the OpenAPI JSON endpoint.
  - springdoc.swagger-ui.path controls the Swagger UI endpoint.

```mermaid
sequenceDiagram
participant Client as "Client"
participant Web as "Web MVC"
participant OAS as "springdoc-openapi"
participant Spec as "openapi.yaml"
Client->>Web : "GET /swagger-ui.html"
Web->>OAS : "Serve Swagger UI"
OAS->>Spec : "Load OpenAPI spec"
Spec-->>OAS : "Specification"
OAS-->>Client : "Swagger UI rendered"
Client->>Web : "GET /v3/api-docs"
Web-->>Client : "OpenAPI JSON"
```

**Diagram sources**
- [OpenApiConfig.java:1-23](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L1-L23)
- [openapi.yaml:1-262](file://openapi.yaml#L1-L262)
- [application.properties:18-21](file://src/main/resources/application.properties#L18-L21)

**Section sources**
- [OpenApiConfig.java:1-23](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L1-L23)
- [openapi.yaml:1-262](file://openapi.yaml#L1-L262)
- [application.properties:18-21](file://src/main/resources/application.properties#L18-L21)

### Database and JPA Configuration
- DataSource
  - JDBC URL, credentials, and driver class are defined in application.properties.
- JPA/Hibernate
  - DDL strategy, SQL logging, formatting, and dialect are configured.
- Schema
  - The schema.sql script creates the database and tables with appropriate constraints and cascading behavior.

```mermaid
flowchart TD
Start(["Startup"]) --> LoadProps["Load application.properties"]
LoadProps --> InitDS["Initialize DataSource"]
InitDS --> InitJPA["Initialize JPA/Hibernate"]
InitJPA --> ValidateSchema["Validate/Update Schema (DDL)"]
ValidateSchema --> Ready(["Application Ready"])
```

**Diagram sources**
- [application.properties:3-16](file://src/main/resources/application.properties#L3-L16)
- [schema.sql:1-28](file://schema.sql#L1-L28)

**Section sources**
- [application.properties:3-16](file://src/main/resources/application.properties#L3-L16)
- [schema.sql:1-28](file://schema.sql#L1-L28)

### Controllers and API Paths
- ProductController and CategoryController define the REST endpoints under /api/v1/products and /api/v1/categories respectively.
- These paths align with the paths documented in openapi.yaml.

```mermaid
sequenceDiagram
participant Client as "Client"
participant ProdCtrl as "ProductController"
participant CatCtrl as "CategoryController"
participant Service as "Service Layer"
participant Repo as "Repositories"
Client->>ProdCtrl : "POST /api/v1/products"
ProdCtrl->>Service : "createProduct(...)"
Service->>Repo : "persist Product"
Repo-->>Service : "saved Product"
Service-->>ProdCtrl : "ProductResponse"
ProdCtrl-->>Client : "201 ApiResponse"
Client->>CatCtrl : "GET /api/v1/categories"
CatCtrl->>Service : "getAllCategories()"
Service->>Repo : "findAll Categories"
Repo-->>Service : "List<Category>"
Service-->>CatCtrl : "List<CategoryResponse>"
CatCtrl-->>Client : "200 ApiResponse"
```

**Diagram sources**
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [CategoryController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L1-L60)
- [openapi.yaml:15-141](file://openapi.yaml#L15-L141)

**Section sources**
- [ProductController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L1-L60)
- [CategoryController.java:1-60](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L1-L60)
- [openapi.yaml:15-141](file://openapi.yaml#L15-L141)

## Dependency Analysis
External dependencies relevant to configuration:
- Web starter: Provides embedded server and MVC.
- JPA starter: Provides JPA/Hibernate support.
- MySQL driver: Required for MySQL connectivity.
- springdoc-openapi UI: Enables OpenAPI/Swagger UI.

```mermaid
graph LR
POM["pom.xml"] --> WEB["spring-boot-starter-web"]
POM --> JPA["spring-boot-starter-data-jpa"]
POM --> MYSQL["mysql-connector-j"]
POM --> OASUI["springdoc-openapi-starter-webmvc-ui"]
```

**Diagram sources**
- [pom.xml:19-51](file://pom.xml#L19-L51)

**Section sources**
- [pom.xml:19-51](file://pom.xml#L19-L51)

## Performance Considerations
- Database connection pooling
  - Add HikariCP settings to tune pool size, timeouts, and leak detection. Example keys: spring.datasource.hikari.maximum-pool-size, spring.datasource.hikari.minimum-idle, spring.datasource.hikari.connection-timeout, spring.datasource.hikari.leak-detection-threshold.
- SQL logging
  - Keep spring.jpa.show-sql enabled only during development; disable in staging/production to reduce overhead.
- DDL strategy
  - Prefer validate in production to prevent accidental schema changes; update is suitable for development.
- OpenAPI/Swagger
  - Expose /v3/api-docs and serve Swagger UI only when needed; avoid exposing UI in production environments.
- Logging
  - Set logging.level for targeted packages (e.g., org.hibernate.SQL, org.hibernate.type.descriptor.sql.BasicBinder) to monitor SQL and bind parameters in development.

[No sources needed since this section provides general guidance]

## Troubleshooting Guide
Common configuration issues and remedies:
- Cannot connect to MySQL
  - Verify JDBC URL, credentials, and driver class in application.properties.
  - Confirm the database exists and is reachable from the host/port.
  - Check network policies and firewall rules.
- DDL auto-creation failures
  - Review schema.sql for correctness and ensure permissions allow schema updates.
  - Switch to validate or none in production to avoid unintended migrations.
- OpenAPI/Swagger not visible
  - Confirm springdoc.api-docs.path and springdoc.swagger-ui.path are accessible.
  - Ensure springdoc-openapi UI dependency is present in pom.xml.
- Unexpected SQL logging
  - Disable spring.jpa.show-sql or adjust logging level for Hibernate SQL categories.
- Port conflicts
  - Change server.port if 8080 is in use.

**Section sources**
- [application.properties:3-21](file://src/main/resources/application.properties#L3-L21)
- [pom.xml:32-36](file://pom.xml#L32-L36)
- [schema.sql:1-28](file://schema.sql#L1-L28)

## Conclusion
The application’s configuration is intentionally minimal and focused. The current setup enables rapid development with sensible defaults for database connectivity, JPA/Hibernate, and OpenAPI/Swagger. For production, externalize secrets via environment variables, tune connection pooling and SQL logging, and harden exposure of API documentation endpoints.

[No sources needed since this section summarizes without analyzing specific files]

## Appendices

### Environment Variables and Externalized Configuration
- Externalize sensitive values
  - spring.datasource.username and spring.datasource.password can be supplied via environment variables.
  - spring.datasource.url can be externalized similarly.
- Profile-specific configuration
  - Use application-{profile}.properties to override settings per environment (e.g., dev, test, prod).
  - Activate a profile via spring.profiles.active or environment variable SPRING_PROFILES_ACTIVE.
- Property precedence
  - Command-line args > Environment variables > application-{profile}.properties > application.properties.

[No sources needed since this section provides general guidance]

### Production-Ready Checklist
- Secrets
  - Externalize credentials and URLs using environment variables.
- Database
  - Configure HikariCP pool sizing and timeouts.
  - Use validate for DDL and restrict schema changes.
- Logging
  - Reduce verbosity; enable structured logging if applicable.
- OpenAPI/Swagger
  - Restrict access to internal networks or require authentication.
- Health and metrics
  - Enable actuator endpoints and configure security for production.

[No sources needed since this section provides general guidance]