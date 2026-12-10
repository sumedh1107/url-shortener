# url-shortener
Backend Java related Skills Demonstration 
# URL Shortener

A RESTful URL Shortening application built using Java and Spring Boot. This project demonstrates backend development concepts including REST APIs, dependency injection, Spring Data JPA, database persistence, input validation, exception handling and automated testing.

## Features

- Create shortened URLs using unique 7-character alphanumeric shortcodes.
- Generate shortcodes using Java's SecureRandom.
- Check shortcode availability and retry when collisions occur.
- Persist original URLs and shortcodes in MySQL.
- Redirect users to original URLs using HTTP 302.
- Retrieve stored URLs using their database IDs.
- Validate incoming URLs using Jakarta Bean Validation.
- Centralized exception handling with structured JSON error responses.
- Interactive API documentation using Swagger UI.
- Unit, controller and repository tests.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 4.0.9 | Application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database access |
| Hibernate | ORM |
| MySQL | Application database |
| Jakarta Bean Validation | Request validation |
| JUnit 5 | Automated testing |
| Mockito | Mocking dependencies |
| MockMvc | Controller testing |
| H2 Database | Repository integration testing |
| Springdoc OpenAPI 3.2.1 | Swagger documentation |
| Maven | Dependency management and build |

## Application Architecture

The application follows a layered architecture.

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic, shortcode generation workflow and URL retrieval.
- **Repository:** Handles database operations using Spring Data JPA.
- **Entity:** Represents the URL database table.
- **DTO:** Separates incoming request data from outgoing response data.
- **Helper:** Contains shortcode generation logic.
- **Exception:** Contains custom exceptions and centralized exception handling.

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.sumedh.urlshortner
│   │       ├── controller
│   │       ├── service
│   │       ├── repository
│   │       ├── entity
│   │       ├── DTO
│   │       ├── helper
│   │       └── exception
│   └── resources
│       └── application.properties
│
└── test
    └── java
        └── com.sumedh.urlshortner
            ├── controller
            ├── service
            ├── repository
            └── helper
```

## Prerequisites

- Java 17 or later
- Maven
- MySQL
- Eclipse or another Java IDE (optional)

## Database Configuration

Create the MySQL database:

```sql
CREATE DATABASE url_shortener;
```

The application uses the following database configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/url_shortener
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Set the `DB_PASSWORD` environment variable before starting the application.

For Windows PowerShell:

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

For Linux/macOS:

```bash
export DB_PASSWORD="your_mysql_password"
```

Do not commit actual database credentials to GitHub.

## Running the Application

Clone the repository:

```bash
git clone https://github.com/sumedh1107/url-shortener.git
```

Navigate into the project directory:

```bash
cd url-shortener
```

Build the project:

```bash
mvn clean install
```

Start the application:

```bash
mvn spring-boot:run
```

The application runs on the default Spring Boot port:

```text
http://localhost:8080
```

## API Documentation — Swagger

Swagger UI provides interactive API documentation and allows developers to explore and execute endpoints.

After starting the application, open:

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI JSON documentation:

```text
http://localhost:8080/v3/api-docs
```

## API Endpoints

Base URL:

```text
http://localhost:8080/api/v1
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/hello` | Simple greeting endpoint |
| GET | `/helloname/{name}` | Greeting using a path variable |
| POST | `/urls` | Demonstration endpoint returning a greeting response |
| POST | `/save` | Persist original URL and return database ID |
| POST | `/saveurlwithshortcode` | Create and persist a shortened URL |
| GET | `/urls/id/{id}` | Retrieve a URL using its database ID |
| GET | `/urls/{shortcode}` | Redirect to the original URL |

### Create a Shortened URL

**Request:**

```http
POST /api/v1/saveurlwithshortcode
Content-Type: application/json
```

Request body:

```json
{
  "originalUrl": "https://example.com"
}
```

**Sample response:**

```json
{
  "id": 1,
  "originalUrl": "https://example.com",
  "shortCode": "abc1234"
}
```

### Retrieve URL by ID

```http
GET /api/v1/urls/id/1
```

Returns the corresponding URL details.

### Redirect Using Shortcode

```http
GET /api/v1/urls/abc1234
```

If the shortcode exists, the API returns:

```http
302 Found
Location: https://example.com
```

The browser or HTTP client can follow the redirect to the original URL.

## Validation and Exception Handling

Incoming URL requests are validated using Jakarta Bean Validation.

- `@NotBlank` rejects null, empty and whitespace-only values.
- `@Pattern` checks that the URL starts with HTTP or HTTPS and contains no whitespace.

The application uses `@RestControllerAdvice` for centralized exception handling.

| HTTP Status | Scenario |
|---|---|
| 400 Bad Request | Invalid request data |
| 404 Not Found | URL or shortcode does not exist |
| 500 Internal Server Error | Unexpected application exception |

Error responses contain:

- Timestamp
- HTTP status
- Error description
- Error message
- Request path

## Testing

The project uses multiple testing approaches.

### Unit Testing

JUnit 5 and Mockito are used to test:

- ShortCodeGenerator
- UrlService
- Shortcode generation and collision handling
- URL retrieval and exception scenarios
- Database interaction behavior through mocked repositories

### Controller Testing

MockMvc and Mockito are used to test:

- Request validation
- Successful URL creation
- URL retrieval by ID
- HTTP redirects
- Not-found responses
- Unexpected exception handling

### Repository Integration Testing

`@DataJpaTest` and H2 are used to test:

- URL persistence
- Retrieval by ID
- Finding URLs by shortcode
- Checking shortcode existence

Run all tests using:

```bash
mvn test
```

## Learning Outcomes

This project demonstrates practical implementation of:

- Spring Boot application development
- Dependency Injection and IoC
- Layered application architecture
- REST API design
- DTO and Entity separation
- Spring Data JPA and Hibernate
- MySQL integration
- Request validation
- Centralized exception handling
- Mockito-based unit testing
- MockMvc controller testing
- Repository integration testing
- OpenAPI and Swagger documentation

