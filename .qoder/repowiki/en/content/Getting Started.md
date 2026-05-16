# Getting Started

<cite>
**Referenced Files in This Document**
- [pom.xml](file://pom.xml)
- [application.properties](file://src/main/resources/application.properties)
- [schema.sql](file://schema.sql)
- [CatalogApplication.java](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java)
- [OpenApiConfig.java](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java)
- [ProductController.java](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java)
- [CategoryController.java](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java)
- [openapi.yaml](file://openapi.yaml)
- [ERD.md](file://ERD.md)
</cite>

## Table of Contents
1. [Introduction](#introduction)
2. [Prerequisites](#prerequisites)
3. [Installation and Setup](#installation-and-setup)
4. [Environment Configuration](#environment-configuration)
5. [Database Setup](#database-setup)
6. [Running the Application](#running-the-application)
7. [API Access and Verification](#api-access-and-verification)
8. [Troubleshooting](#troubleshooting)
9. [Conclusion](#conclusion)

## Introduction
This guide helps you set up and run the E-Commerce Product Catalog application locally. It covers installing prerequisites, configuring the development environment, setting up the MySQL database, running migrations, and starting the Spring Boot application. By the end, you will have a working local instance with Swagger UI for API exploration.

## Prerequisites
Before you begin, ensure you have the following installed on your machine:
- Java 17 JDK
- Apache Maven
- MySQL server
- Git (for cloning the repository)

These versions are required by the project configuration:
- Java version is set to 17 in the project properties.
- The project uses Spring Boot 3.2.5 and MySQL Connector/J runtime dependency.

**Section sources**
- [pom.xml:16-18](file://pom.xml#L16-L18)
- [pom.xml:38-41](file://pom.xml#L38-L41)

## Installation and Setup
Follow these steps to prepare your development environment:

1. **Install Java 17**
   - Download and install the Java 17 JDK from your preferred vendor.
   - Verify installation by running:
     ```
     java -version
     javac -version
     ```

2. **Install Apache Maven**
   - Download and install Apache Maven.
   - Verify installation by running:
     ```
     mvn -version
     ```

3. **Install MySQL**
   - Install MySQL server and client tools.
   - Ensure you can connect to MySQL using a command-line client.

4. **Clone the Repository**
   - Clone the repository to your local machine using Git:
     ```
     git clone <repository-url>
     cd <repository-directory>
     ```

5. **Verify Project Structure**
   - Confirm the presence of key files:
     - Maven POM: pom.xml
     - Spring Boot main class: CatalogApplication.java
     - Application configuration: application.properties
     - Database schema: schema.sql
     - OpenAPI/Swagger configuration: OpenApiConfig.java and openapi.yaml

**Section sources**
- [pom.xml:1-70](file://pom.xml#L1-L70)
- [CatalogApplication.java:1-14](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L1-L14)
- [application.properties:1-21](file://src/main/resources/application.properties#L1-L21)
- [schema.sql:1-28](file://schema.sql#L1-L28)
- [OpenApiConfig.java:1-23](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L1-L23)
- [openapi.yaml:1-262](file://openapi.yaml#L1-L262)

## Environment Configuration
Configure the application to connect to your MySQL database and adjust ports as needed.

1. **Database Properties**
   - Open the application configuration file and review the database connection settings:
     - JDBC URL, username, password, and driver class are defined here.
   - Adjust the values to match your local MySQL setup if needed.

2. **Server Port**
   - The server runs on port 8080 by default. If this port is in use, change it in the configuration.

3. **OpenAPI/Swagger Paths**
   - The API documentation endpoints are configured under springdoc properties.

4. **Hibernate Settings**
   - DDL auto mode is set to update, which allows Hibernate to manage schema changes automatically.
   - SQL logging is enabled for easier debugging during development.

**Section sources**
- [application.properties:3-20](file://src/main/resources/application.properties#L3-L20)

## Database Setup
Set up the MySQL database and run the schema migration script.

1. **Create Database**
   - Connect to your MySQL server and create the database:
     - The schema script includes a CREATE DATABASE statement and uses the database name defined in the application configuration.

2. **Run Schema Migration**
   - Execute the schema.sql script against your MySQL server to create tables and constraints:
     - The script creates the categories and products tables with appropriate columns and foreign key relationships.

3. **Verify Schema**
   - After running the script, confirm that:
     - The database exists and is selected.
     - Both categories and products tables are present with correct columns and constraints.

4. **Entity Relationship Overview**
   - Review the ERD documentation to understand the relationship between categories and products:
     - One category can have many products (one-to-many).
     - Deleting a category cascades to remove associated products.

**Section sources**
- [schema.sql:1-28](file://schema.sql#L1-L28)
- [ERD.md:1-32](file://ERD.md#L1-L32)

## Running the Application
Start the Spring Boot application using Maven.

1. **Build the Project**
   - From the project root, run:
     ```
     mvn clean install
     ```
   - This compiles the code, runs tests, and packages the application.

2. **Start the Application**
   - Run the Spring Boot application:
     ```
     mvn spring-boot:run
     ```
   - Alternatively, you can run the main class directly using your IDE’s run configuration.

3. **Verify Startup**
   - Check the console logs for successful startup messages.
   - Confirm that the application binds to the configured port (default 8080).

4. **Access the API Documentation**
   - Open your browser and navigate to:
     - Swagger UI: http://localhost:8080/swagger-ui.html
     - OpenAPI JSON: http://localhost:8080/v3/api-docs

**Section sources**
- [CatalogApplication.java:9-12](file://src/main/java/com/ecommerce/catalog/CatalogApplication.java#L9-L12)
- [application.properties:15-20](file://src/main/resources/application.properties#L15-L20)
- [OpenApiConfig.java:13-21](file://src/main/java/com/ecommerce/catalog/config/OpenApiConfig.java#L13-L21)
- [openapi.yaml:12-14](file://openapi.yaml#L12-L14)

## API Access and Verification
Explore the APIs exposed by the application.

1. **Base Path**
   - All endpoints are prefixed with /api/v1.

2. **Product Endpoints**
   - Create a product: POST /api/v1/products
   - Retrieve all products: GET /api/v1/products
   - Retrieve a product by ID: GET /api/v1/products/{id}
   - Update a product: PUT /api/v1/products/{id}
   - Delete a product: DELETE /api/v1/products/{id}

3. **Category Endpoints**
   - Create a category: POST /api/v1/categories
   - Retrieve all categories: GET /api/v1/categories
   - Retrieve a category by ID: GET /api/v1/categories/{id}
   - Update a category: PUT /api/v1/categories/{id}
   - Delete a category: DELETE /api/v1/categories/{id}

4. **Response Pattern**
   - All endpoints return a standardized ApiResponse wrapper containing success flag, message, and data payload.

5. **Initial Health Check**
   - Access the base application URL to verify the server is reachable:
     - http://localhost:8080

**Section sources**
- [ProductController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/ProductController.java#L17-L59)
- [CategoryController.java:17-59](file://src/main/java/com/ecommerce/catalog/controller/CategoryController.java#L17-L59)
- [openapi.yaml:15-141](file://openapi.yaml#L15-L141)

## Troubleshooting
Common setup issues and their resolutions:

1. **Java Version Mismatch**
   - Symptom: Build fails with Java-related errors.
   - Resolution: Ensure you are using Java 17. Verify with:
     ```
     java -version
     javac -version
     ```

2. **MySQL Connection Failure**
   - Symptom: Application fails to start with database connection errors.
   - Resolution:
     - Confirm MySQL is running.
     - Verify credentials and JDBC URL in application configuration.
     - Ensure the database exists and is accessible.

3. **Port Already in Use**
   - Symptom: Application fails to bind to port 8080.
   - Resolution: Change the server.port property in application configuration to an available port.

4. **Schema Not Applied**
   - Symptom: Tables missing or foreign keys not created.
   - Resolution: Re-run the schema.sql script against your database.

5. **Swagger UI Not Loading**
   - Symptom: 404 when accessing Swagger UI.
   - Resolution: Confirm the springdoc swagger-ui path is correct and the application is running on the expected port.

6. **Hibernate DDL Auto Behavior**
   - Symptom: Unexpected schema changes or missing tables.
   - Resolution: Review the ddl-auto setting in application configuration. For development, update is suitable; for production, consider stricter settings.

7. **Maven Build Issues**
   - Symptom: Build failures or dependency resolution errors.
   - Resolution: Clean and rebuild the project:
     ```
     mvn clean install
     ```

**Section sources**
- [application.properties:3-20](file://src/main/resources/application.properties#L3-L20)
- [schema.sql:1-28](file://schema.sql#L1-L28)
- [pom.xml:19-51](file://pom.xml#L19-L51)

## Conclusion
You have successfully installed the prerequisites, configured the environment, set up the MySQL database, and started the Spring Boot application. You can now explore the APIs using Swagger UI and verify the application’s health. If you encounter issues, refer to the troubleshooting section for quick fixes. For future development, keep the database schema synchronized with your model changes and adjust configuration properties as needed.