# Business Logic & Services

<cite>
**Referenced Files in This Document**
- [ProductService.java](file://src/main/java/com/ecommerce/catalog/service/ProductService.java)
- [CategoryService.java](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java)
- [ProductServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java)
- [CategoryServiceImpl.java](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java)
- [ProductRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java)
- [CategoryRequest.java](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java)
- [ProductResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java)
- [CategoryResponse.java](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java)
- [Product.java](file://src/main/java/com/ecommerce/catalog/entity/Product.java)
- [Category.java](file://src/main/java/com/ecommerce/catalog/entity/Category.java)
- [ProductRepository.java](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java)
- [CategoryRepository.java](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java)
- [ProductController.java](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java)
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java)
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
10. [Appendices](#appendices)

## Introduction
This document explains the business logic layer of the E-Commerce Product Catalog focusing on ProductService and CategoryService. It details the separation of concerns, service responsibilities, business rules, validation, error handling, and integration points with repositories and controllers. It also covers transaction management, method signatures, return types, and practical scenarios such as product-category relationships, inventory considerations, and data integrity.

## Project Structure
The service layer is organized around clean interfaces and implementations:
- Interfaces define the contract for product and category operations.
- Implementations encapsulate business logic, validation, and persistence orchestration.
- DTOs model request/response payloads.
- Entities represent domain data with JPA mappings and auditing.
- Repositories abstract persistence operations.
- Controllers expose REST endpoints delegating to services.

```mermaid
graph TB
subgraph "Presentation Layer"
PC["ProductController"]
CC["CategoryController"]
end
subgraph "Service Layer"
PS["ProductService (interface)"]
CS["CategoryService (interface)"]
PSI["ProductServiceImpl"]
CSI["CategoryServiceImpl"]
end
subgraph "Domain & Persistence"
PE["Product (entity)"]
CE["Category (entity)"]
PR["ProductRepository"]
CR["CategoryRepository"]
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
```

**Diagram sources**
- [ProductController.java:17-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L60)
- [CategoryController.java:17-60](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L17-L60)
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [CategoryService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L8-L14)
- [ProductServiceImpl.java:19-97](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L19-L97)
- [CategoryServiceImpl.java:18-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L18-L79)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)
- [Product.java:20-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L20-L49)
- [Category.java:20-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L20-L40)

**Section sources**
- [ProductController.java:17-60](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L60)
- [CategoryController.java:17-60](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L17-L60)
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [CategoryService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L8-L14)

## Core Components
- ProductService: Defines product lifecycle operations (create, update, read, list, delete).
- CategoryService: Defines category lifecycle operations (create, list, read, update, delete).
- ProductServiceImpl: Implements product operations with category validation, mapping, and persistence.
- CategoryServiceImpl: Implements category operations with uniqueness validation and persistence.
- DTOs: Request/response DTOs for product and category operations.
- Entities: JPA-mapped domain models with auditing and foreign key relationships.
- Repositories: Spring Data JPA interfaces for persistence operations.

Key responsibilities:
- Validation: Request DTOs enforce field constraints; services validate referential integrity.
- Business rules: Products require a valid category; categories must be unique by name.
- Error handling: Services throw domain-specific exceptions for missing or duplicate resources.
- Mapping: Services transform entities to response DTOs.

**Section sources**
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [CategoryService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L8-L14)
- [ProductServiceImpl.java:19-97](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L19-L97)
- [CategoryServiceImpl.java:18-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L18-L79)
- [ProductRequest.java:12-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L12-L32)
- [CategoryRequest.java:7-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L7-L13)
- [Product.java:20-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L20-L49)
- [Category.java:20-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L20-L40)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)

## Architecture Overview
The service layer sits between controllers and repositories, encapsulating business logic and ensuring data consistency.

```mermaid
sequenceDiagram
participant C as "Client"
participant CtrlP as "ProductController"
participant SvcP as "ProductServiceImpl"
participant RepoP as "ProductRepository"
participant RepoC as "CategoryRepository"
C->>CtrlP : "POST /api/v1/products"
CtrlP->>SvcP : "createProduct(ProductRequest)"
SvcP->>RepoC : "findById(categoryId)"
RepoC-->>SvcP : "Category"
SvcP->>RepoP : "save(Product)"
RepoP-->>SvcP : "Saved Product"
SvcP-->>CtrlP : "ProductResponse"
CtrlP-->>C : "201 Created + ApiResponse"
```

**Diagram sources**
- [ProductController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L30)
- [ProductServiceImpl.java:24-40](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L40)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)

## Detailed Component Analysis

### ProductService and Implementation
Responsibilities:
- Validate category existence before creating/updating a product.
- Map persisted entities to ProductResponse DTOs.
- Enforce referential integrity and handle missing resources.

Method-level breakdown:
- createProduct(request): Validates category presence, builds Product entity, persists, and maps to response.
- updateProduct(id, request): Loads product and category, updates attributes, persists, and maps to response.
- getProductById(id): Loads product by id and maps to response.
- getAllProducts(): Loads all products and maps to list of responses.
- deleteProduct(id): Ensures product exists, then deletes.

Validation and business rules:
- ProductRequest enforces non-blank name, positive price, non-negative stock, and positive category id.
- ProductServiceImpl ensures category id exists before creating/updating a product.
- ProductResponse includes category metadata for client consumption.

Error handling:
- Throws ResourceNotFoundException when a product/category is not found.
- Delegates to repository for cascading delete behavior.

Return types and signatures:
- Methods return ProductResponse or List<ProductResponse>, or void for delete.

```mermaid
classDiagram
class ProductService {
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
class Category {
+Long id
+String name
+String description
+Product[] products
+LocalDateTime createdAt
+LocalDateTime updatedAt
}
ProductService <|.. ProductServiceImpl
ProductServiceImpl --> ProductRepository : "uses"
ProductServiceImpl --> CategoryRepository : "uses"
ProductServiceImpl --> ProductRequest : "maps"
ProductServiceImpl --> ProductResponse : "returns"
Product --> Category : "belongs to"
```

**Diagram sources**
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [ProductServiceImpl.java:19-97](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L19-L97)
- [ProductRequest.java:12-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L12-L32)
- [ProductResponse.java:11-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L11-L21)
- [Product.java:20-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L20-L49)
- [Category.java:20-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L20-L40)

**Section sources**
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [ProductServiceImpl.java:24-81](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L81)
- [ProductRequest.java:12-32](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L12-L32)
- [ProductResponse.java:11-21](file://src/main/java/com/ecommerce/catalog/dto/response/ProductResponse.java#L11-L21)
- [Product.java:20-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L20-L49)
- [Category.java:20-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L20-L40)

### CategoryService and Implementation
Responsibilities:
- Ensure category name uniqueness during creation.
- Load, update, and delete categories with proper error handling.
- Map entities to CategoryResponse DTOs.

Method-level breakdown:
- createCategory(request): Checks uniqueness by name, builds Category entity, persists, and maps to response.
- getAllCategories(): Loads all categories and maps to list of responses.
- getCategoryById(id): Loads category by id and maps to response.
- updateCategory(id, request): Loads category, updates attributes, persists, and maps to response.
- deleteCategory(id): Loads category and deletes it.

Validation and business rules:
- CategoryRequest enforces non-blank name.
- CategoryServiceImpl checks uniqueness via CategoryRepository.existsByName.
- CategoryResponse excludes internal details and exposes creation timestamp.

Error handling:
- Throws DuplicateResourceException on duplicate name.
- Throws ResourceNotFoundException when a category is not found.

Return types and signatures:
- Methods return CategoryResponse or List<CategoryResponse>, or void for delete.

```mermaid
classDiagram
class CategoryService {
+createCategory(request) CategoryResponse
+getAllCategories() CategoryResponse[]
+getCategoryById(id) CategoryResponse
+updateCategory(id, request) CategoryResponse
+deleteCategory(id) void
}
class CategoryServiceImpl {
-categoryRepository CategoryRepository
+createCategory(request) CategoryResponse
+getAllCategories() CategoryResponse[]
+getCategoryById(id) CategoryResponse
+updateCategory(id, request) CategoryResponse
+deleteCategory(id) void
}
class CategoryRequest {
+String name
+String description
}
class CategoryResponse {
+Long id
+String name
+String description
+LocalDateTime createdAt
}
class Category {
+Long id
+String name
+String description
+Product[] products
+LocalDateTime createdAt
+LocalDateTime updatedAt
}
CategoryService <|.. CategoryServiceImpl
CategoryServiceImpl --> CategoryRepository : "uses"
CategoryServiceImpl --> CategoryRequest : "maps"
CategoryServiceImpl --> CategoryResponse : "returns"
Category --> Product : "contains"
```

**Diagram sources**
- [CategoryService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L8-L14)
- [CategoryServiceImpl.java:18-79](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L18-L79)
- [CategoryRequest.java:7-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L7-L13)
- [CategoryResponse.java:10-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L10-L15)
- [Category.java:20-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L20-L40)
- [Product.java:20-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L20-L49)

**Section sources**
- [CategoryService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L8-L14)
- [CategoryServiceImpl.java:22-68](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L68)
- [CategoryRequest.java:7-13](file://src/main/java/com/ecommerce/catalog/dto/request/CategoryRequest.java#L7-L13)
- [CategoryResponse.java:10-15](file://src/main/java/com/ecommerce/catalog/dto/response/CategoryResponse.java#L10-L15)
- [Category.java:20-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L20-L40)
- [Product.java:20-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L20-L49)

### Business Rules and Data Consistency
- Product-category relationship:
  - Product.category is mandatory and mapped via category_id.
  - ProductServiceImpl validates category existence before persisting.
- Category uniqueness:
  - Category.name is unique; CategoryServiceImpl prevents duplicates.
- Inventory considerations:
  - Product.stock is validated to be non-negative via ProductRequest.
- Auditing:
  - Both Product and Category inherit createdAt/updatedAt via JPA entity listeners.
- Cascade and orphan removal:
  - Category.products uses cascade and orphan removal for integrity.

```mermaid
erDiagram
CATEGORY {
bigint id PK
string name UK
string description
timestamp createdAt
timestamp updatedAt
}
PRODUCT {
bigint id PK
string name
string description
decimal price
int stock
string imageUrl
bigint category_id FK
timestamp createdAt
timestamp updatedAt
}
CATEGORY ||--o{ PRODUCT : "contains"
```

**Diagram sources**
- [Category.java:22-32](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L22-L32)
- [Product.java:22-41](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L22-L41)

**Section sources**
- [ProductServiceImpl.java:26-27](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L26-L27)
- [CategoryServiceImpl.java:24-26](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L26)
- [ProductRequest.java:14-25](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L14-L25)
- [Category.java:26-32](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L26-L32)
- [Product.java:39-41](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L39-L41)

### Transaction Management
- Spring-managed transactions wrap service methods by default.
- Persistence operations are executed within the same transactional boundary.
- No explicit transaction demarcation is present in the service layer, relying on defaults.

**Section sources**
- [ProductServiceImpl.java:24-81](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L81)
- [CategoryServiceImpl.java:22-68](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L68)

### Method Signatures and Return Types
- ProductService:
  - createProduct(ProductRequest) → ProductResponse
  - updateProduct(Long, ProductRequest) → ProductResponse
  - getProductById(Long) → ProductResponse
  - getAllProducts() → List<ProductResponse>
  - deleteProduct(Long) → void
- CategoryService:
  - createCategory(CategoryRequest) → CategoryResponse
  - getAllCategories() → List<CategoryResponse>
  - getCategoryById(Long) → CategoryResponse
  - updateCategory(Long, CategoryRequest) → CategoryResponse
  - deleteCategory(Long) → void

**Section sources**
- [ProductService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/ProductService.java#L8-L14)
- [CategoryService.java:8-14](file://src/main/java/com/ecommerce/catalog/service/CategoryService.java#L8-L14)

### Complex Business Scenarios

#### Scenario 1: Product Creation with Category Validation
- Validate category existence before creating a product.
- Persist product and return enriched ProductResponse including category metadata.

```mermaid
sequenceDiagram
participant Client as "Client"
participant Ctrl as "ProductController"
participant Svc as "ProductServiceImpl"
participant CatRepo as "CategoryRepository"
participant ProdRepo as "ProductRepository"
Client->>Ctrl : "POST /api/v1/products"
Ctrl->>Svc : "createProduct(request)"
Svc->>CatRepo : "findById(categoryId)"
CatRepo-->>Svc : "Category"
Svc->>ProdRepo : "save(Product)"
ProdRepo-->>Svc : "Product"
Svc-->>Ctrl : "ProductResponse"
Ctrl-->>Client : "201 Created"
```

**Diagram sources**
- [ProductController.java:25-30](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L30)
- [ProductServiceImpl.java:24-40](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L24-L40)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)

#### Scenario 2: Category Uniqueness Enforcement
- Prevent duplicate category names by checking existence before save.

```mermaid
flowchart TD
Start(["createCategory(request)"]) --> CheckName["Check existsByName(name)"]
CheckName --> Exists{"Exists?"}
Exists --> |Yes| ThrowDup["Throw DuplicateResourceException"]
Exists --> |No| Build["Build Category entity"]
Build --> Save["Save to CategoryRepository"]
Save --> Map["Map to CategoryResponse"]
Map --> Return(["Return CategoryResponse"])
ThrowDup --> End(["End"])
Return --> End
```

**Diagram sources**
- [CategoryServiceImpl.java:22-35](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L22-L35)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)

#### Scenario 3: Inventory Considerations
- ProductRequest enforces non-negative stock; ProductServiceImpl updates stock on updateProduct.

```mermaid
flowchart TD
Enter(["updateProduct(id, request)"]) --> LoadProd["Load Product by id"]
LoadProd --> LoadCat["Load Category by categoryId"]
LoadCat --> ValidateStock["Validate stock >= 0 via ProductRequest"]
ValidateStock --> UpdateFields["Update name/description/price/stock/imageUrl/category"]
UpdateFields --> Persist["Persist Product"]
Persist --> MapResp["Map to ProductResponse"]
MapResp --> Exit(["Return ProductResponse"])
```

**Diagram sources**
- [ProductServiceImpl.java:42-59](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L42-L59)
- [ProductRequest.java:23-25](file://src/main/java/com/ecommerce/catalog/dto/request/ProductRequest.java#L23-L25)

### Data Integrity Maintenance
- Foreign key constraint: Product.category_id references Category.id.
- Unique constraint: Category.name is unique.
- Cascade and orphan removal: Deleting a Category removes associated Products.

**Section sources**
- [Product.java:39-41](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L39-L41)
- [Category.java:26-32](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L26-L32)
- [CategoryServiceImpl.java:64-68](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L64-L68)

## Dependency Analysis
Service-layer dependencies emphasize low coupling and high cohesion:
- Services depend on repositories, not on each other.
- DTOs decouple request/response payloads from entities.
- Controllers depend on services, not on repositories.

```mermaid
graph LR
PC["ProductController"] --> PS["ProductService"]
CC["CategoryController"] --> CS["CategoryService"]
PS --> PSI["ProductServiceImpl"]
CS --> CSI["CategoryServiceImpl"]
PSI --> PR["ProductRepository"]
CSI --> CR["CategoryRepository"]
PSI --> PE["Product (entity)"]
CSI --> CE["Category (entity)"]
```

**Diagram sources**
- [ProductController.java:23](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L23)
- [CategoryController.java:23](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L23)
- [ProductServiceImpl.java:21-22](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L21-L22)
- [CategoryServiceImpl.java:20](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L20)
- [ProductRepository.java:10-12](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L10-L12)
- [CategoryRepository.java:8-9](file://src/main/java/com/ecommerce/catalog/repository/CategoryRepository.java#L8-L9)
- [Product.java:20-49](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L20-L49)
- [Category.java:20-40](file://src/main/java/com/ecommerce/catalog/entity/Category.java#L20-L40)

**Section sources**
- [ProductController.java:23](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L23)
- [CategoryController.java:23](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L23)
- [ProductServiceImpl.java:21-22](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L21-L22)
- [CategoryServiceImpl.java:20](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L20)

## Performance Considerations
- Lazy loading: Product.category uses LAZY fetch to avoid unnecessary joins.
- Stream mapping: Services map collections using streams for concise transformations.
- Repository queries: findByCategoryId is available for filtered retrieval.
- Recommendations:
  - Consider pagination for getAllProducts and getAllCategories for large datasets.
  - Add caching for frequently accessed categories and products (e.g., @Cacheable on service methods).
  - Batch operations for bulk updates where applicable.
  - Index category_id in products for efficient filtering.

**Section sources**
- [Product.java:39-41](file://src/main/java/com/ecommerce/catalog/entity/Product.java#L39-L41)
- [ProductRepository.java:11](file://src/main/java/com/ecommerce/catalog/repository/ProductRepository.java#L11)
- [ProductServiceImpl.java:69-73](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L69-L73)
- [CategoryServiceImpl.java:38-42](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L38-L42)

## Troubleshooting Guide
Common exceptions and their triggers:
- DuplicateResourceException: Thrown when creating a category with an existing name.
- ResourceNotFoundException: Thrown when retrieving/updating/deleting non-existent product or category.

Resolution strategies:
- Validate inputs using ProductRequest and CategoryRequest constraints.
- Ensure category ids exist before creating/updating products.
- Use appropriate HTTP status codes: 201 for creation, 200 for updates/deletions, 404 for missing resources, 409 for duplicates.

**Section sources**
- [CategoryServiceImpl.java:24-26](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L24-L26)
- [ProductServiceImpl.java:44-48](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L44-L48)
- [ProductServiceImpl.java:77-79](file://src/main/java/com/ecommerce/catalog/service/impl/ProductServiceImpl.java#L77-L79)
- [CategoryServiceImpl.java:64-67](file://src/main/java/com/ecommerce/catalog/service/impl/CategoryServiceImpl.java#L64-L67)
- [DuplicateResourceException.java:1-9](file://src/main/java/com/ecommerce/catalog/exception/DuplicateResourceException.java#L1-L9)
- [ResourceNotFoundException.java:1-8](file://src/main/java/com/ecommerce/catalog/exception/ResourceNotFoundException.java#L1-L8)

## Conclusion
The service layer cleanly separates business logic from presentation and persistence. ProductService and CategoryService define clear contracts, while their implementations enforce validation, maintain referential integrity, and handle errors consistently. The design supports scalability, testability, and maintainability with room for enhancements such as caching and pagination.

## Appendices

### API Endpoints and Service Mapping
- Product endpoints delegate to ProductService.
- Category endpoints delegate to CategoryService.

**Section sources**
- [ProductController.java:25-58](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L25-L58)
- [CategoryController.java:25-58](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L25-L58)