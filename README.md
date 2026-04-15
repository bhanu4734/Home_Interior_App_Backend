# Home Interior Design Application - Backend

This is the backend service for the Home Interior Design Application, built to handle user authentication, property details, room/design selections, estimations, and vendor pricing.

## What has been done?
- **Architecture & Foundation**: Set up a Spring Boot project with Maven, integrated with PostgreSQL as the underlying database.
- **Security**: Implemented JWT-based authentication to secure endpoints endpoints and manage user sessions.
- **REST APIs**: Designed and implemented RESTful controllers across various domains (Properties, Rooms, Designs, Vendor Pricing, Estimations, Authentication).
- **Project Structure**: Organized code using standard Java enterprise practices with specific packages for controllers, exceptions, services, and models.
- **Exception Handling**: Created a `GlobalExceptionHandler` to gracefully catch constraints or runtime errors and respond with formatted error messages.

## Tech Stack
- **Framework**: Java 21, Spring Boot 3.x
- **Database**: PostgreSQL (with Spring Data JPA / Hibernate)
- **Security**: Spring Security + JWT
- **Build Tool**: Maven

## API Endpoints List

Below is a complete list of exposed API endpoints to test and verify the current working state of the application.

### 1. Authentication
Base Path: `/api/auth`
- `POST /register` : Register a new user.
- `POST /login` : Authenticate a user and receive a JWT token.

### 2. Properties (Home Management)
Base Path: `/api/properties`
- `POST /home` : Create a new property profile / home layout.
- `POST /{propertyId}/upload-floorplan` : Upload a floorplan image to parse for a property.
- `PUT /{propertyId}/rooms/{roomId}/dimensions` : Update dimensions for a specific room.

### 3. Rooms & Design Management
Base Path: `/api/rooms`
- `PUT /{roomId}/design/{designId}` : Apply/assign a specific design template to a room.
- `POST /{roomId}/generate-design` : Auto-generate a design for a specified room.

### 4. Design Templates
Base Path: `/api/designs`
- `GET /recommendations` : Get general design template recommendations.
- `GET /recommendations/home/{homeProfileId}` : Get custom design recommendations for a specific home profile.
- `GET /{id}/room-breakdown` : Get a per-room breakdown of a specific design template.
- `POST /{id}/select` : Select a specific design template.

### 5. Design Catalog
Base Path: `/api/catalog`
- `GET /recipes` : List design "recipes" (configurations of colors, furniture, materials) from the catalog.

### 6. User Design Sessions
Base Path: `/api/design-sessions`
- `POST /start` : Initialize a new design session for a user.
- `POST /{sessionId}/select-design` : Confirm a design selection within a session.
- `GET /{sessionId}` : Retrieve details of an ongoing design session.

### 7. Cost Estimation
Base Path: `/api/estimations`
- `POST /calculate` : Calculate complete cost estimations based on selected designs, room dimensions, and materials.

### 8. Vendor Pricing
Base Path: `/api/vendors`
- `GET /pricing` : Retrieve pricing information and catalog items directly from connected vendors.

## How to Run Local Environment
1. Ensure **PostgreSQL** is running and your `application.properties` (or `application.yml`) is correctly configured.
2. Ensure you have **Java 21+** installed.
3. Run the application via Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Access the API documentation via Swagger UI (if enabled) at: `http://localhost:8080/swagger-ui.html`