# Entity Relationship Diagram (ERD) Explanation

## Entities

### 1. `Category`
The `Category` entity represents a grouping of related products.
- **id**: Primary Key (BIGINT, auto-incremented)
- **name**: Unique name of the category (VARCHAR)
- **description**: Description of the category (TEXT)
- **created_at**: Timestamp of creation (DATETIME)
- **updated_at**: Timestamp of last modification (DATETIME)

### 2. `Product`
The `Product` entity represents an individual item available for sale.
- **id**: Primary Key (BIGINT, auto-incremented)
- **category_id**: Foreign Key mapping to `Category(id)` (BIGINT)
- **name**: Name of the product (VARCHAR)
- **description**: Detailed description (TEXT)
- **price**: Price of the product (DECIMAL)
- **stock**: Available inventory (INT)
- **image_url**: Link to product image (VARCHAR)
- **created_at**: Timestamp of creation (DATETIME)
- **updated_at**: Timestamp of last modification (DATETIME)

## Relationships

### `Category` (1) ---< `Product` (Many)
- **One-to-Many**: A single category can have multiple products associated with it.
- **Many-to-One**: Each product belongs to exactly one category.
- **Constraint**: The `category_id` in the `products` table acts as a foreign key pointing to the `id` column in the `categories` table.
- **Cascade**: Deleting a category will cascade and remove all associated products (managed by JPA's `CascadeType.ALL` and `orphanRemoval=true`, and backed by `ON DELETE CASCADE` in the DB schema).
