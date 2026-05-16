# Data Models & Database Schema

<cite>
**Referenced Files in This Document**
- [schema.sql](file://schema.sql)
- [Category.java](file://src/main/java/com/ecommerce/catalog/entity/Category.java)
- [Product.java](file://src/main/java/com/ecommerce/catalog/entity/Product.java)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java)
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java)
- [CategoryRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java)
- [ProductRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java)
- [CategoryResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java)
- [ProductResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java)
- [application.properties](file://src/main/resources/application.properties)
- [ERD.md](file://ERD.md)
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
This document provides comprehensive data model documentation for the E-Commerce Product Catalog database schema. It details the Product and Category entities, including field definitions, data types, constraints, and relationships. It explains primary keys, foreign keys, indexes, and database constraints, and documents JPA annotations usage, auditing fields, and entity lifecycle management. The complete database schema from schema.sql is explained, table creation order is described, and data integrity rules are outlined. Typical data entries are provided, and the schema’s support for e-commerce product catalog management is explained.

## Project Structure
The project follows a layered architecture with clear separation between persistence, business logic, and presentation layers. The data model is centered around two core entities: Category and Product. The schema.sql defines the database tables and constraints, while the JPA entities map these tables to Java objects. Repositories provide data access, and DTOs encapsulate request and response payloads.

```mermaid
graph TB
subgraph "Persistence Layer"
CAT["Category.java"]
PROD["Product.java"]
CAT_REPO["CategoryRepository.java"]
PROD_REPO["ProductRepository.java"]
end
subgraph "DTO Layer"
CAT_REQ["CategoryRequest.java"]
PROD_REQ["ProductRequest.java"]
CAT_RESP["CategoryResponse.java"]
PROD_RESP["ProductResponse.java"]
end
subgraph "Configuration"
APP_PROPS["application.properties"]
SCHEMA["schema.sql"]
end
CAT --> CAT_REPO
PROD --> PROD_REPO
CAT_REQ --> CAT
PROD_REQ --> PROD
CAT_RESP --> CAT
PROD_RESP --> PROD
APP_PROPS --> CAT
APP_PROPS --> PROD
SCHEMA --> CAT
SCHEMA --> PROD
```

**Diagram sources**
- [Category.java:12-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L41)
- [Product.java:12-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L50)
- [CategoryRepository.java:7-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L7-L10)
- [ProductRepository.java:9-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L9-L13)
- [CategoryRequest.java:11-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L11-L14)
- [ProductRequest.java:12-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L12-L32)
- [CategoryResponse.java:9-16](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L9-L16)
- [ProductResponse.java:9-22](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L22)
- [application.properties:3-21](file://src/main/resources/application.properties#L3-L21)
- [schema.sql:6-28](file://schema.sql#L6-L28)

**Section sources**
- [schema.sql:1-28](file://schema.sql#L1-L28)
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)

## Core Components
This section documents the Product and Category entities, their fields, JPA annotations, and auditing fields.

- Category entity
  - Fields: id (primary key), name (unique), description, createdAt, updatedAt
  - JPA annotations: @Entity, @Table, @Id, @GeneratedValue, @Column(unique=true), @OneToMany(mappedBy="category", cascade=CascadeType.ALL, orphanRemoval=true)
  - Auditing: @CreatedDate and @LastModifiedDate mapped to createdAt and updatedAt
  - Lifecycle: Managed by Spring Data JPA; cascade deletes handled by JPA and DB constraints

- Product entity
  - Fields: id (primary key), name, description, price, stock, imageUrl, category (many-to-one), createdAt, updatedAt
  - JPA annotations: @Entity, @Table, @Id, @GeneratedValue, @Column(nullable=false), @ManyToOne(fetch=LAZY), @JoinColumn(name="category_id", nullable=false)
  - Auditing: @CreatedDate and @LastModifiedDate mapped to createdAt and updatedAt
  - Lifecycle: Managed by Spring Data JPA; cascade delete behavior is coordinated by JPA and DB constraints

- Repositories
  - CategoryRepository: extends JpaRepository<Category, Long>, provides existsByName
  - ProductRepository: extends JpaRepository<Product, Long>, provides findByCategoryId

- DTOs
  - CategoryRequest: name, description (validation annotations)
  - ProductRequest: name, description, price, stock, imageUrl, categoryId (validation annotations)
  - CategoryResponse: id, name, description, createdAt
  - ProductResponse: id, name, description, price, stock, imageUrl, categoryId, categoryName, createdAt

**Section sources**
- [Category.java:12-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L41)
- [Product.java:12-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L50)
- [CategoryRepository.java:7-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L7-L10)
- [ProductRepository.java:9-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L9-L13)
- [CategoryRequest.java:11-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L11-L14)
- [ProductRequest.java:12-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L12-L32)
- [CategoryResponse.java:9-16](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L9-L16)
- [ProductResponse.java:9-22](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L22)

## Architecture Overview
The data model enforces referential integrity at both the ORM and database levels. The Category entity maintains a one-to-many relationship with Product, and deleting a Category cascades to all associated Products. The schema.sql defines primary keys, foreign keys, and constraints, while JPA annotations define the entity mappings and cascade behavior.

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
- [schema.sql:7-27](file://schema.sql#L7-L27)
- [Category.java:22-32](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L22-L32)
- [Product.java:39-41](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L39-L41)

## Detailed Component Analysis

### Database Schema Definition
The schema.sql defines the database structure and constraints:
- Database creation and selection
- Categories table
  - id: BIGINT, AUTO_INCREMENT, PRIMARY KEY
  - name: VARCHAR(255), NOT NULL, UNIQUE
  - description: TEXT
  - created_at: DATETIME, NOT NULL, DEFAULT CURRENT_TIMESTAMP
  - updated_at: DATETIME, ON UPDATE CURRENT_TIMESTAMP
- Products table
  - id: BIGINT, AUTO_INCREMENT, PRIMARY KEY
  - category_id: BIGINT, NOT NULL
  - name: VARCHAR(255), NOT NULL
  - description: TEXT
  - price: DECIMAL(10, 2), NOT NULL
  - stock: INT, NOT NULL DEFAULT 0
  - image_url: VARCHAR(500)
  - created_at: DATETIME, NOT NULL, DEFAULT CURRENT_TIMESTAMP
  - updated_at: DATETIME, ON UPDATE CURRENT_TIMESTAMP
  - Foreign key constraint: fk_product_category(category_id) REFERENCES categories(id) ON DELETE CASCADE

Table creation order:
1. Create categories table first because products table references it.
2. Create products table after categories table.

Indexes and constraints:
- Primary keys: categories.id, products.id
- Unique constraint: categories.name
- Foreign key constraint: products.category_id -> categories.id (ON DELETE CASCADE)

**Section sources**
- [schema.sql:1-28](file://schema.sql#L1-L28)

### JPA Entity Mapping and Auditing
JPA annotations define the entity mappings and lifecycle management:
- Category entity
  - @Entity, @Table(name="categories")
  - @Id, @GeneratedValue(strategy=GenerationType.IDENTITY)
  - @Column(unique=true) on name
  - @OneToMany(mappedBy="category", cascade=CascadeType.ALL, orphanRemoval=true) for bidirectional association
  - @CreatedDate and @LastModifiedDate mapped to createdAt and updatedAt
- Product entity
  - @Entity, @Table(name="products")
  - @Id, @GeneratedValue(strategy=GenerationType.IDENTITY)
  - @Column(nullable=false) on name, price, stock, category_id
  - @ManyToOne(fetch=LAZY) with @JoinColumn(name="category_id", nullable=false)
  - @CreatedDate and @LastModifiedDate mapped to createdAt and updatedAt
- Entity listeners
  - @EntityListeners(AuditingEntityListener.class) enables automatic audit timestamps

Auditing fields:
- createdAt: set once on creation, not updatable
- updatedAt: updated on every save operation

**Section sources**
- [Category.java:12-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L41)
- [Product.java:12-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L50)

### Relationship Model and Cascade Behavior
The Category and Product entities form a one-to-many relationship:
- Category (1) ——< Product (Many): One category can have multiple products; each product belongs to exactly one category.
- Foreign key: products.category_id references categories.id.
- Cascade behavior:
  - JPA: @OneToMany(cascade=CascadeType.ALL, orphanRemoval=true) ensures cascading operations on Category propagate to Products.
  - Database: ON DELETE CASCADE on the foreign key constraint ensures cascading deletion at the SQL level.

```mermaid
classDiagram
class Category {
+Long id
+String name
+String description
+Product[] products
+LocalDateTime createdAt
+LocalDateTime updatedAt
}
class Product {
+Long id
+String name
+String description
+BigDecimal price
+Integer stock
+String imageUrl
+Category category
+LocalDateTime createdAt
+LocalDateTime updatedAt
}
Category "1" o-- "many" Product : "hasMany"
```

**Diagram sources**
- [Category.java:21-32](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L21-L32)
- [Product.java:39-41](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L39-L41)

**Section sources**
- [ERD.md:25-32](file://ERD.md#L25-L32)
- [Category.java:31-32](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L31-L32)
- [Product.java:39-41](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L39-L41)
- [schema.sql:26](file://schema.sql#L26)

### Data Integrity Rules
- Not-null constraints:
  - categories.name, products.name, products.price, products.stock, products.category_id
- Unique constraint:
  - categories.name
- Numeric constraints:
  - products.price precision and scale defined by DECIMAL(10, 2)
  - products.stock default 0
- Referential integrity:
  - products.category_id must reference an existing categories.id
  - ON DELETE CASCADE ensures orphaned products are removed when a category is deleted
- Audit fields:
  - created_at defaults to current timestamp
  - updated_at updates on every change

**Section sources**
- [schema.sql:7-27](file://schema.sql#L7-L27)

### Typical Data Entries
Example rows for demonstration:
- Category row
  - id: auto-generated
  - name: "Electronics"
  - description: "Electronic devices and accessories"
  - created_at: timestamp
  - updated_at: timestamp
- Product row
  - id: auto-generated
  - category_id: references categories.id (e.g., 1)
  - name: "Wireless Headphones"
  - description: "Noise-cancelling wireless headphones"
  - price: 89.99
  - stock: 50
  - image_url: "https://example.com/images/headphones.jpg"
  - created_at: timestamp
  - updated_at: timestamp

These entries illustrate the many-to-one relationship and adherence to constraints.

**Section sources**
- [schema.sql:7-27](file://schema.sql#L7-L27)

### Business Requirements Coverage
The schema supports e-commerce product catalog management by:
- Enforcing unique category names to prevent ambiguity
- Maintaining product inventory with stock tracking
- Supporting product categorization via foreign key relationships
- Ensuring auditability with createdAt and updatedAt fields
- Providing cascading deletes to keep referential integrity when categories are removed

**Section sources**
- [schema.sql:7-27](file://schema.sql#L7-L27)
- [Category.java:26-27](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L26-L27)
- [Product.java:31-35](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L31-L35)

## Dependency Analysis
The data model integrates JPA repositories and DTOs with the database schema. Repositories extend JpaRepository to inherit common CRUD operations and provide custom queries. DTOs encapsulate request and response payloads with validation annotations.

```mermaid
graph LR
CAT["Category.java"] --> CAT_REPO["CategoryRepository.java"]
PROD["Product.java"] --> PROD_REPO["ProductRepository.java"]
CAT_REQ["CategoryRequest.java"] --> CAT
PROD_REQ["ProductRequest.java"] --> PROD
CAT_RESP["CategoryResponse.java"] --> CAT
PROD_RESP["ProductResponse.java"] --> PROD
APP_PROPS["application.properties"] --> CAT
APP_PROPS --> PROD
SCHEMA["schema.sql"] --> CAT
SCHEMA --> PROD
```

**Diagram sources**
- [Category.java:12-41](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L12-L41)
- [Product.java:12-50](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L12-L50)
- [CategoryRepository.java:7-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L7-L10)
- [ProductRepository.java:9-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L9-L13)
- [CategoryRequest.java:11-14](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L11-L14)
- [ProductRequest.java:12-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L12-L32)
- [CategoryResponse.java:9-16](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L9-L16)
- [ProductResponse.java:9-22](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L9-L22)
- [application.properties:3-21](file://src/main/resources/application.properties#L3-L21)
- [schema.sql:6-28](file://schema.sql#L6-L28)

**Section sources**
- [CategoryRepository.java:7-10](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L7-L10)
- [ProductRepository.java:9-13](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L9-L13)
- [application.properties:3-21](file://src/main/resources/application.properties#L3-L21)

## Performance Considerations
- Indexes
  - categories.id: implicit primary key index
  - categories.name: unique index (enforced by unique constraint)
  - products.category_id: implicit index on foreign key (recommended for JOINs and FK checks)
- Fetch strategy
  - Product.category uses LAZY fetching to avoid unnecessary joins
- Cascade operations
  - JPA cascade and DB cascade reduce manual cleanup but may impact performance during bulk deletions
- Audit fields
  - createdAt and updatedAt are efficient timestamp columns; ensure appropriate indexing if frequently queried

[No sources needed since this section provides general guidance]

## Troubleshooting Guide
Common issues and resolutions:
- Unique constraint violation on categories.name
  - Cause: Attempting to insert/update a category with a duplicate name
  - Resolution: Ensure unique category names or handle duplicates programmatically
- Foreign key constraint failure on products.category_id
  - Cause: Inserting/updating a product with a non-existent category_id
  - Resolution: Verify category existence before creating products
- Cascading delete behavior
  - Symptom: Deleting a category removes all associated products
  - Resolution: Confirm cascade behavior aligns with business requirements; adjust JPA or DB constraints if needed
- Audit timestamps not updating
  - Cause: Missing @EntityListeners(AuditingEntityListener.class) or auditing configuration
  - Resolution: Ensure auditing is enabled in application properties and entity listeners are configured

**Section sources**
- [schema.sql:26](file://schema.sql#L26)
- [Category.java:19](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L19)
- [Product.java:19](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L19)
- [application.properties:10](file://src/main/resources/application.properties#L10)

## Conclusion
The E-Commerce Product Catalog data model combines robust database constraints with JPA entity mappings to enforce referential integrity and support e-commerce operations. The Category and Product entities define a clear one-to-many relationship with cascading delete behavior, while auditing fields provide transparency. The schema.sql and JPA annotations together ensure data integrity, performance, and maintainability. DTOs encapsulate request and response payloads with validation, completing the model for practical application use.

[No sources needed since this section summarizes without analyzing specific files]

## Appendices

### Appendix A: Field Reference
- Categories table
  - id: BIGINT, auto-incremented, primary key
  - name: VARCHAR(255), not null, unique
  - description: TEXT
  - created_at: DATETIME, not null, default current timestamp
  - updated_at: DATETIME, on update current timestamp
- Products table
  - id: BIGINT, auto-incremented, primary key
  - category_id: BIGINT, not null, foreign key to categories.id
  - name: VARCHAR(255), not null
  - description: TEXT
  - price: DECIMAL(10, 2), not null
  - stock: INT, not null, default 0
  - image_url: VARCHAR(500)
  - created_at: DATETIME, not null, default current timestamp
  - updated_at: DATETIME, on update current timestamp

**Section sources**
- [schema.sql:7-27](file://schema.sql#L7-L27)

### Appendix B: Validation Rules
- CategoryRequest
  - name: not blank
  - description: optional
- ProductRequest
  - name: not blank
  - description: optional
  - price: not null, positive
  - stock: not null, positive or zero
  - imageUrl: optional
  - categoryId: not null, positive

**Section sources**
- [CategoryRequest.java:9-12](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L9-L12)
- [ProductRequest.java:14-31](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L14-L31)