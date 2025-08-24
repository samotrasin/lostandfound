# Lost and Found API

A RESTful API for managing lost and found items. Users can post items they've found or lost, and perform CRUD operations on their items.

## Features

- User management (create, read, update, delete users)
- Item management with status (FOUND/LOST)
- Search functionality by title, location, and status
- User-specific item operations
- Input validation and error handling
- Swagger API documentation

## Technology Stack

- **Backend**: Spring Boot 3.5.4
- **Database**: MySQL 8.0+
- **ORM**: Spring Data JPA with Hibernate
- **Validation**: Jakarta Bean Validation
- **Documentation**: SpringDoc OpenAPI 3 (Swagger)
- **Build Tool**: Maven

## Setup Instructions

### Prerequisites

- Java 21
- MySQL 8.0+
- Maven 3.6+

### Database Setup

1. Install MySQL and create a database:

   ```sql
   CREATE DATABASE lostandfound_db;
   ```

2. Update the database credentials in `src/main/resources/application.properties`:

   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. Run the SQL script to create tables and sample data:
   ```bash
   mysql -u your_username -p lostandfound_db < src/main/resources/schema.sql
   ```

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The API will be available at `http://localhost:8080`

## API Documentation

### Swagger UI

Access the interactive API documentation at: `http://localhost:8080/swagger-ui.html`

### API Endpoints

#### Users

- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users/email/{email}` - Get user by email
- `POST /api/users` - Create new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

#### Items

- `GET /api/items` - Get all items
- `GET /api/items/{id}` - Get item by ID
- `GET /api/items/user/{userId}` - Get items by user ID
- `GET /api/items/status/{status}` - Get items by status (FOUND/LOST)
- `GET /api/items/search/title?title={title}` - Search items by title
- `GET /api/items/search/location?location={location}` - Search items by location
- `POST /api/items` - Create new item
- `PUT /api/items/{id}` - Update item
- `DELETE /api/items/{id}?userId={userId}` - Delete item (user authorization required)

### Request/Response Examples

#### Create User

```json
POST /api/users
{
    "name": "John Doe",
    "email": "john@example.com"
}
```

#### Create Item (Found)

```json
POST /api/items
{
    "title": "iPhone 13",
    "description": "Black iPhone 13 found near the library",
    "imageUrl": null,
    "dateFound": "2024-08-10",
    "location": "University Library",
    "status": "FOUND",
    "userId": 1
}
```

#### Create Item (Lost)

```json
POST /api/items
{
    "title": "Blue Backpack",
    "description": "Lost my blue Nike backpack with laptop inside",
    "imageUrl": null,
    "dateFound": "2024-08-09",
    "location": "Parking Lot B",
    "status": "LOST",
    "userId": 2
}
```

## Database Schema

### Users Table

- `id` (BIGINT, Primary Key, Auto Increment)
- `name` (VARCHAR(255), Not Null)
- `email` (VARCHAR(255), Unique, Not Null)

### Items Table

- `id` (BIGINT, Primary Key, Auto Increment)
- `title` (VARCHAR(255), Not Null)
- `description` (TEXT)
- `image_url` (VARCHAR(500))
- `date_found` (VARCHAR(50))
- `location` (VARCHAR(255))
- `status` (ENUM: 'FOUND', 'LOST', Not Null)
- `user_id` (BIGINT, Foreign Key to users.id)

## Error Handling

The API includes comprehensive error handling with appropriate HTTP status codes:

- `200 OK` - Successful GET requests
- `201 CREATED` - Successful POST requests
- `204 NO CONTENT` - Successful DELETE requests
- `400 BAD REQUEST` - Validation errors or business logic violations
- `404 NOT FOUND` - Resource not found
- `403 FORBIDDEN` - Authorization errors (e.g., trying to delete another user's item)
- `500 INTERNAL SERVER ERROR` - Unexpected server errors

## Security Considerations

- Input validation on all endpoints
- User authorization for item operations (users can only modify their own items)
- CORS enabled for cross-origin requests
- SQL injection protection through JPA/Hibernate

## Future Enhancements

- JWT authentication and authorization
- File upload for item images
- Email notifications for matches
- Pagination for large datasets
- Advanced search with filters
- User profiles with contact information
- Admin panel for managing all items and users
