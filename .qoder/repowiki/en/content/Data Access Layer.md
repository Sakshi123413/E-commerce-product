# Data Access Layer

<cite>
**Referenced Files in This Document**
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java)
- [Product.java](file://src/main/java/com/ecommerce/catalog/entity/Product.java)
- [Category.java](file://src/main/java/com/ecommerce/catalog/entity/Category.java)
- [application.properties](file://src/main/resources/application.properties)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [CategoryServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java)
- [ProductService.java](file://src/main/java/com/ecommerce/catalog/service/ProductService.java)
- [CategoryService.java](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java)
- [ProductRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java)
- [CategoryRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java)
- [ProductResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java)
- [CategoryResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java)
- [OpenApiConfig.java](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java)
- [pom.xml](file://pom.xml)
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
This document describes the data access layer of the E-Commerce Product Catalog. It focuses on the repository interfaces extending Spring Data JPA, the JPA entity model, and the interaction patterns between repositories, services, and persistence. It also covers custom query methods, lazy and eager loading strategies, auditing, and operational configuration for MySQL via Hibernate. Guidance on performance, indexing, and query planning is included, along with transaction and connection pooling considerations.

## Project Structure
The data access layer is organized around:
- JPA entities representing domain objects
- Spring Data JPA repositories for data access
- Service layer implementing business logic and coordinating repository usage
- Application configuration for database and JPA/Hibernate behavior
- DTOs for request/response mapping

```mermaid
graph TB
subgraph "Persistence Layer"
PR["ProductRepository"]
CR["CategoryRepository"]
PE["Product Entity"]
CE["Category Entity"]
end
subgraph "Service Layer"
PS["ProductServiceImpl"]
CS["CategoryServiceImpl"]
PIF["ProductService"]
CIF["CategoryService"]
end
subgraph "Configuration"
AP["application.properties"]
PM["pom.xml"]
SC["schema.sql"]
end
PS --> PR
CS --> CR
PR --> PE
CR --> CE
PS --> CS
AP --> PM
SC --> PE
SC --> CE
```

**Diagram sources**
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java)
- [Product.java](file://src/main/java/com/ecommerce/catalog/entity/Product.java)
- [Category.java](file://src/main/java/com/ecommerce/catalog/entity/Category.java)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [CategoryServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java)
- [application.properties](file://src/main/resources/application.properties)
- [pom.xml](file://pom.xml)
- [schema.sql](file://schema.sql)

**Section sources**
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java)
- [Product.java](file://src/main/java/com/ecommerce/catalog/entity/Product.java)
- [Category.java](file://src/main/java/com/ecommerce/catalog/entity/Category.java)
- [application.properties](file://src/main/resources/application.properties)
- [pom.xml](file://pom.xml)
- [schema.sql](file://schema.sql)

## Core Components
- ProductRepository: Extends Spring Data JPA’s JpaRepository and adds a finder method by category identifier.
- CategoryRepository: Extends Spring Data JPA’s JpaRepository and adds a uniqueness check by name.
- Product entity: Maps to the products table, defines relationships and auditing metadata.
- Category entity: Maps to the categories table, defines relationships and auditing metadata.
- Services: Orchestrate repository calls, enforce validations, and map to/from DTOs.

Key repository methods:
- ProductRepository: findById, save, delete, and a custom finder by categoryId.
- CategoryRepository: findById, save, delete, and existsByName.

Key entity mappings:
- Product belongs to Category via a foreign key column.
- Category has a collection of Products with cascade and orphan removal semantics.
- Both entities use generated identifiers and audit timestamps via JPA entity listeners.

**Section sources**
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L10)
- [Product.java:12-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L49)
- [Category.java:12-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L40)
- [ProductServiceImpl.java:24-95](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L95)
- [CategoryServiceImpl.java:22-77](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L77)

## Architecture Overview
The data access layer follows the repository pattern:
- Repositories expose typed CRUD and derived queries.
- Services encapsulate use-case logic and coordinate repository operations.
- Entities define persistence mappings and relationships.
- Configuration controls datasource, dialect, and SQL logging.

```mermaid
classDiagram
class ProductRepository {
+findByCategoryId(categoryId)
}
class CategoryRepository {
+existsByName(name)
}
class Product {
+Long id
+String name
+BigDecimal price
+Integer stock
+Category category
}
class Category {
+Long id
+String name
+Product[] products
}
class ProductServiceImpl {
+createProduct(request)
+updateProduct(id, request)
+getProductById(id)
+getAllProducts()
+deleteProduct(id)
}
class CategoryServiceImpl {
+createCategory(request)
+getAllCategories()
+getCategoryById(id)
+updateCategory(id, request)
+deleteCategory(id)
}
ProductRepository --> Product : "manages"
CategoryRepository --> Category : "manages"
ProductServiceImpl --> ProductRepository : "uses"
ProductServiceImpl --> CategoryRepository : "uses"
CategoryServiceImpl --> CategoryRepository : "uses"
Category --> Product : "owns (mapped-by)"
```

**Diagram sources**
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L10)
- [Product.java:12-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L49)
- [Category.java:12-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L40)
- [ProductServiceImpl.java:17-96](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L17-L96)
- [CategoryServiceImpl.java:16-78](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L16-L78)

## Detailed Component Analysis

### ProductRepository
- Extends JpaRepository for Product with Long identifier.
- Provides a derived query method findByCategoryId to fetch products by category.
- Benefits from Spring Data JPA’s automatic query derivation and method naming conventions.

Usage patterns:
- findById for single-entity retrieval.
- save and delete for persistence operations.
- findAll for enumeration (used in service getAllProducts).

Custom query method:
- findByCategoryId(categoryId): leverages method naming to derive JPQL/SQL.

**Section sources**
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [ProductServiceImpl.java:62-73](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L62-L73)

### CategoryRepository
- Extends JpaRepository for Category with Long identifier.
- Provides existsByName to check uniqueness before creation.

Usage patterns:
- findById for single-entity retrieval.
- save and delete for persistence operations.
- findAll for enumeration (used in service getAllCategories).

Custom query method:
- existsByName(name): leverages Spring Data JPA’s existence projection.

**Section sources**
- [CategoryRepository.java:8-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L10)
- [CategoryServiceImpl.java:22-42](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L42)

### Product Entity
- Mapped to the products table with explicit table name.
- Identity generation strategy set to auto-increment.
- Non-null constraints on name, price, stock.
- Relationship to Category configured with ManyToOne and LAZY fetch.
- Foreign key column name configured via JoinColumn.
- Auditing via CreatedDate and LastModifiedDate annotations with JPA entity listeners.

Loading strategy:
- ManyToOne to Category configured with LAZY fetch to avoid unnecessary joins and reduce payload size.

**Section sources**
- [Product.java:12-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L49)

### Category Entity
- Mapped to the categories table with explicit table name.
- Identity generation strategy set to auto-increment.
- Unique constraint on name enforced at the column level.
- OneToMany mapped-by relationship to Product with cascade ALL and orphan removal.
- Auditing via CreatedDate and LastModifiedDate annotations with JPA entity listeners.

**Section sources**
- [Category.java:12-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L40)

### Service Layer Integration
- ProductServiceImpl:
  - Validates category existence before creating/updating a product.
  - Uses ProductRepository and CategoryRepository for persistence.
  - Maps entities to ProductResponse DTOs, including category metadata.
- CategoryServiceImpl:
  - Checks uniqueness via CategoryRepository before creation.
  - Uses CategoryRepository for persistence and mapping to CategoryResponse DTOs.

```mermaid
sequenceDiagram
participant Client as "Client"
participant PS as "ProductServiceImpl"
participant CR as "CategoryRepository"
participant PR as "ProductRepository"
participant PE as "Product Entity"
participant CE as "Category Entity"
Client->>PS : createProduct(request)
PS->>CR : findById(request.categoryId)
CR-->>PS : Category
PS->>PE : build Product with category
PS->>PR : save(Product)
PR-->>PS : Product persisted
PS-->>Client : ProductResponse (includes category metadata)
```

**Diagram sources**
- [ProductServiceImpl.java:24-40](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L40)
- [CategoryRepository.java:8-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L10)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [Product.java:12-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L49)
- [Category.java:12-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L40)

**Section sources**
- [ProductServiceImpl.java:24-95](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L95)
- [CategoryServiceImpl.java:22-77](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L77)

### Custom Queries and Query Building
- Derived queries:
  - ProductRepository.findByCategoryId: automatically derived from method name.
  - CategoryRepository.existsByName: existence check derived from method name.
- JPQL/Native SQL considerations:
  - Current implementation relies on method naming and default projections.
  - No explicit @Query annotations are present; thus, no custom JPQL or native SQL is used in the current codebase.

Recommendations for future enhancements:
- Use @Query for complex filters, joins, or aggregations.
- Prefer projections or DTO constructors to limit selected columns.
- Use Pageable for pagination and Sort for ordering when scaling.

**Section sources**
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L10)

### Relationship Configurations and Loading Strategies
- Product to Category: ManyToOne with LAZY fetch and non-null foreign key.
- Category to Product: OneToMany mapped-by with cascade ALL and orphan removal.
- Auditing: Both entities use JPA entity listeners to populate created/updated timestamps.

Implications:
- Lazy loading avoids fetching category details unless accessed, reducing round-trips.
- Cascade operations propagate deletes from Category to Products, leveraging orphan removal.

**Section sources**
- [Product.java:39-41](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L39-L41)
- [Category.java:31-32](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L31-L32)

### Transaction Management and Persistence Context
- Spring Data JPA repositories are transactional by default at the service layer boundaries.
- Save, delete, and finder operations participate in the current transaction.
- No explicit @Transactional annotations are present; defaults apply.

Operational guidance:
- Keep repository calls within service transactions for consistency.
- Use separate transactions when needed (e.g., long-running reads vs writes).

**Section sources**
- [ProductServiceImpl.java:24-95](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L95)
- [CategoryServiceImpl.java:22-77](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L77)

## Dependency Analysis
External dependencies relevant to data access:
- Spring Boot Starter Data JPA for repository infrastructure.
- MySQL Connector/J for JDBC connectivity.
- Lombok for concise entity and DTO boilerplate.
- SpringDoc OpenAPI for API documentation.

```mermaid
graph TB
PM["pom.xml"]
SDJ["spring-boot-starter-data-jpa"]
SWM["spring-boot-starter-web"]
SJV["spring-boot-starter-validation"]
OAS["springdoc-openapi-starter-webmvc-ui"]
MSQL["mysql-connector-j"]
LOMBOK["lombok"]
PM --> SDJ
PM --> SWM
PM --> SJV
PM --> OAS
PM --> MSQL
PM --> LOMBOK
```

**Diagram sources**
- [pom.xml:19-51](file://pom.xml#L19-L51)

**Section sources**
- [pom.xml:19-51](file://pom.xml#L19-L51)

## Performance Considerations
Indexing and schema alignment:
- categories.name is unique; ensure a unique index exists (as per schema).
- products.category_id is a foreign key; consider adding an index for frequent lookups by category.

Query logging and diagnostics:
- SQL logging is enabled, and Hibernate dialect is set to MySQL.
- Enable query plan inspection and slow query logs in MySQL for tuning.

Optimization techniques:
- Use pagination (Pageable) and sorting (Sort) for large datasets.
- Prefer projections or DTO constructors to minimize selected columns.
- Leverage LAZY loading for associations to avoid N+1 selects.
- Batch writes for bulk updates/inserts.

Connection pooling:
- Configure HikariCP pool size, timeouts, and leak detection via application properties for production workloads.

[No sources needed since this section provides general guidance]

## Troubleshooting Guide
Common issues and resolutions:
- Missing or invalid datasource configuration:
  - Verify JDBC URL, credentials, and driver class in application properties.
- Dialect mismatch:
  - Ensure the Hibernate dialect matches the database (MySQL).
- Auditing fields not populated:
  - Confirm JPA entity listeners are registered and auditing is enabled.
- LazyInitializationException:
  - Access associated collections within the persistence context or fetch eagerly when necessary.
- Constraint violations:
  - Unique name on Category and non-null constraints on Product fields are enforced by schema and annotations.

**Section sources**
- [application.properties:3-16](file://src/main/resources/application.properties#L3-L16)
- [Product.java:26-37](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L26-L37)
- [Category.java:26-29](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L26-L29)

## Conclusion
The data access layer employs Spring Data JPA repositories and JPA entities to model the product and category domain. It leverages derived queries, auditing, and lazy loading to maintain clean separation of concerns and efficient data access. With minimal configuration and clear service boundaries, the layer supports straightforward CRUD operations and can be extended with pagination, projections, and custom queries as requirements grow.

## Appendices

### Entity-Relationship Model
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
CATEGORIES ||--o{ PRODUCTS : "has"
```

**Diagram sources**
- [schema.sql:6-27](file://schema.sql#L6-L27)

### Configuration Reference
- Datasource: MySQL JDBC URL, username, password, and driver class.
- JPA/Hibernate: DDL auto mode, SQL logging, formatting, and MySQL dialect.
- OpenAPI/Swagger: API documentation endpoints.

**Section sources**
- [application.properties:3-20](file://src/main/resources/application.properties#L3-L20)