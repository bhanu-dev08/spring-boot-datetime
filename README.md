# DateTime API - Spring Boot Application

A simple Spring Boot REST API that returns the current date and time.

## Requirements

- Java 17 or higher
- Maven 3.6+

## Running the Application

```bash
mvn spring-boot:run
```

Or build and run the JAR:

```bash
mvn clean package
java -jar target/datetime-api-1.0.0.jar
```

## API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/datetime` | GET | Returns current date and time |
| `/api/date` | GET | Returns current date only |
| `/api/time` | GET | Returns current time only |

## Example Responses

### GET /api/datetime
```json
{
  "dateTime": "2025-12-05 14:30:45",
  "date": "2025-12-05",
  "time": "14:30:45"
}
```

### GET /api/date
```json
{
  "date": "2025-12-05"
}
```

### GET /api/time
```json
{
  "time": "14:30:45"
}
```

