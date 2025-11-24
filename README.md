# Task Manager API - Spring Boot N-tier Architecture

A comprehensive Task Management REST API built with Spring Boot, demonstrating clean N-tier architecture.

## For NestJS Developers

Coming from NestJS? Here's how Spring Boot concepts map to what you already know:

| NestJS | Spring Boot | Description |
|--------|-------------|-------------|
| `@Module()` | `@Configuration` / `@SpringBootApplication` | Application structure and dependency injection |
| `@Controller()` | `@RestController` | HTTP request handlers |
| `@Injectable()` | `@Service` / `@Component` | Injectable services |
| `@Get()`, `@Post()` | `@GetMapping`, `@PostMapping` | HTTP method decorators |
| `@Body()` | `@RequestBody` | Request body parameter |
| `@Param()` | `@PathVariable` | URL path parameter |
| `@Query()` | `@RequestParam` | Query string parameter |
| TypeORM Repository | JpaRepository | Database access layer |
| `@Entity()` | `@Entity` | Database entity/model |
| DTOs with class-validator | DTOs with jakarta.validation | Input validation |
| Exception Filters | `@RestControllerAdvice` | Global exception handling |
| `ConfigService` | `@Value` / `application.properties` | Configuration management |

## Architecture Overview

This application follows a **5-layer N-tier architecture**:

```
┌─────────────────────────────────────────┐
│  1. PRESENTATION LAYER (Controller)     │  ← HTTP Requests/Responses
├─────────────────────────────────────────┤
│  2. DTO LAYER (Request/Response)        │  ← Data Transfer Objects
├─────────────────────────────────────────┤
│  3. SERVICE LAYER (Business Logic)      │  ← Business Rules
├─────────────────────────────────────────┤
│  4. REPOSITORY LAYER (Data Access)      │  ← Database Operations
├─────────────────────────────────────────┤
│  5. ENTITY LAYER (Domain Model)         │  ← Database Tables
└─────────────────────────────────────────┘
```

### Layer Responsibilities

1. **Controller Layer** (`controller/`)
   - Handles HTTP requests and responses
   - Routes requests to appropriate services
   - Returns HTTP status codes
   - Similar to NestJS Controllers

2. **DTO Layer** (`model/dto/`)
   - Defines API contracts
   - Validates incoming data
   - Separates external API from internal models
   - Similar to NestJS DTOs with class-validator

3. **Service Layer** (`service/`)
   - Contains business logic
   - Orchestrates operations
   - Manages transactions
   - Similar to NestJS Services

4. **Repository Layer** (`repository/`)
   - Database access abstraction
   - CRUD operations
   - Custom queries
   - Similar to TypeORM Repositories

5. **Entity Layer** (`model/entity/`)
   - Database table mappings
   - Domain model
   - Similar to TypeORM Entities

## Project Structure

```
src/
├── main/
│   ├── java/com/example/taskmanager/
│   │   ├── TaskManagerApplication.java      # Main application class
│   │   ├── config/                          # Configuration classes
│   │   │   ├── WebConfig.java              # CORS, Web settings
│   │   │   └── DataInitializer.java        # Sample data seeder
│   │   ├── controller/                      # REST API endpoints
│   │   │   └── TaskController.java
│   │   ├── service/                         # Business logic
│   │   │   └── TaskService.java
│   │   ├── repository/                      # Data access
│   │   │   └── TaskRepository.java
│   │   ├── model/
│   │   │   ├── entity/                      # Database entities
│   │   │   │   └── Task.java
│   │   │   └── dto/                         # Data Transfer Objects
│   │   │       ├── TaskRequestDTO.java
│   │   │       ├── TaskResponseDTO.java
│   │   │       └── TaskUpdateDTO.java
│   │   └── exception/                       # Exception handling
│   │       ├── ResourceNotFoundException.java
│   │       ├── ErrorResponse.java
│   │       └── GlobalExceptionHandler.java
│   └── resources/
│       └── application.properties           # Application configuration
└── test/                                    # Test files
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Installation

1. Clone the repository
2. Navigate to project directory
3. Run the application:

```bash
# Using Maven wrapper (recommended)
./mvnw spring-boot:run

# Or using Maven directly
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Database

The application uses **H2 in-memory database** by default for easy development:
- Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:taskdb`
- Username: `sa`
- Password: (leave empty)

To switch to **PostgreSQL**, uncomment the PostgreSQL configuration in `application.properties` and add your database credentials.

## API Endpoints

### Tasks CRUD

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| POST | `/api/tasks` | Create a new task | TaskRequestDTO |
| GET | `/api/tasks` | Get all tasks | - |
| GET | `/api/tasks/{id}` | Get task by ID | - |
| PUT | `/api/tasks/{id}` | Full update task | TaskRequestDTO |
| PATCH | `/api/tasks/{id}` | Partial update task | TaskUpdateDTO |
| DELETE | `/api/tasks/{id}` | Delete task | - |

### Task Queries

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tasks/status/{status}` | Get tasks by status |
| GET | `/api/tasks/priority/{priority}` | Get tasks by priority |
| GET | `/api/tasks/search?keyword={keyword}` | Search tasks by title |
| GET | `/api/tasks/overdue` | Get overdue tasks |
| GET | `/api/tasks/statistics` | Get task statistics |

### Enums

**TaskStatus**: `TODO`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`
**TaskPriority**: `LOW`, `MEDIUM`, `HIGH`, `URGENT`

## API Examples

### Create a Task

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Implement user authentication",
    "description": "Add JWT-based authentication to the API",
    "status": "TODO",
    "priority": "HIGH",
    "dueDate": "2025-12-31T23:59:59"
  }'
```

### Get All Tasks

```bash
curl http://localhost:8080/api/tasks
```

### Get Task by ID

```bash
curl http://localhost:8080/api/tasks/1
```

### Update Task (Full)

```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated title",
    "description": "Updated description",
    "status": "IN_PROGRESS",
    "priority": "URGENT",
    "dueDate": "2025-12-31T23:59:59"
  }'
```

### Update Task (Partial)

```bash
curl -X PATCH http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "status": "COMPLETED"
  }'
```

### Delete Task

```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

### Search Tasks

```bash
curl http://localhost:8080/api/tasks/search?keyword=authentication
```

### Get Tasks by Status

```bash
curl http://localhost:8080/api/tasks/status/IN_PROGRESS
```

### Get Statistics

```bash
curl http://localhost:8080/api/tasks/statistics
```

## Key Concepts for NestJS Developers

### Dependency Injection

**NestJS:**
```typescript
@Injectable()
export class TaskService {
  constructor(
    @InjectRepository(Task)
    private taskRepository: Repository<Task>,
  ) {}
}
```

**Spring Boot:**
```java
@Service
@RequiredArgsConstructor  // Lombok generates constructor
public class TaskService {
    private final TaskRepository taskRepository;
}
```

### Validation

**NestJS:**
```typescript
export class CreateTaskDto {
  @IsNotEmpty()
  @MinLength(3)
  @MaxLength(200)
  title: string;
}
```

**Spring Boot:**
```java
public class TaskRequestDTO {
    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 200)
    private String title;
}
```

### Exception Handling

**NestJS:**
```typescript
@Catch()
export class HttpExceptionFilter implements ExceptionFilter {
  catch(exception: HttpException, host: ArgumentsHost) {
    // Handle exception
  }
}
```

**Spring Boot:**
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
        ResourceNotFoundException ex) {
        // Handle exception
    }
}
```

### Repository Queries

**NestJS (TypeORM):**
```typescript
@Entity()
export class Task {
  @Column()
  status: string;
}

// In repository
findByStatus(status: string): Promise<Task[]> {
  return this.find({ where: { status } });
}
```

**Spring Boot:**
```java
@Entity
public class Task {
    @Column
    private TaskStatus status;
}

// In repository interface - Spring generates implementation!
List<Task> findByStatus(TaskStatus status);
```

## Important Annotations

### Class-level Annotations

- `@SpringBootApplication` - Main application class (combines @Configuration, @EnableAutoConfiguration, @ComponentScan)
- `@RestController` - Marks class as REST controller (combines @Controller + @ResponseBody)
- `@Service` - Marks class as service component
- `@Repository` - Marks interface as repository
- `@Configuration` - Marks class as configuration
- `@Entity` - Marks class as database entity

### Method-level Annotations

- `@GetMapping`, `@PostMapping`, `@PutMapping`, `@PatchMapping`, `@DeleteMapping` - HTTP methods
- `@Transactional` - Database transaction management
- `@ExceptionHandler` - Exception handling method

### Parameter Annotations

- `@RequestBody` - Maps request body to object
- `@PathVariable` - Extracts value from URL path
- `@RequestParam` - Extracts query parameter
- `@Valid` - Enables validation

### Validation Annotations

- `@NotNull` - Field cannot be null
- `@NotBlank` - String cannot be null or empty
- `@Size(min, max)` - String length constraint
- `@Email` - Email format validation

## Development Tips

1. **Hot Reload**: Spring Boot DevTools is included - changes to Java files trigger automatic restart

2. **Lombok**: Reduces boilerplate code
   - `@Data` - Generates getters, setters, toString, equals, hashCode
   - `@NoArgsConstructor` - Generates no-arg constructor
   - `@AllArgsConstructor` - Generates constructor with all fields
   - `@RequiredArgsConstructor` - Generates constructor for final fields (DI)
   - `@Slf4j` - Generates logger

3. **JPA/Hibernate**: Automatically creates/updates database schema based on entities

4. **Testing**: Use `@SpringBootTest` for integration tests, `@WebMvcTest` for controller tests

## Building for Production

```bash
# Build JAR file
./mvnw clean package

# Run the JAR
java -jar target/task-manager-1.0.0.jar

# With production profile
java -jar target/task-manager-1.0.0.jar --spring.profiles.active=prod
```

## Common Patterns

### Service Pattern (Business Logic)

```java
@Service
@RequiredArgsConstructor
@Transactional
public class TaskService {
    private final TaskRepository repository;

    public TaskResponseDTO createTask(TaskRequestDTO dto) {
        Task task = mapToEntity(dto);
        Task saved = repository.save(task);
        return TaskResponseDTO.fromEntity(saved);
    }
}
```

### Repository Pattern (Data Access)

```java
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Method name queries - Spring generates SQL!
    List<Task> findByStatus(TaskStatus status);

    // Custom JPQL query
    @Query("SELECT t FROM Task t WHERE t.dueDate < :now")
    List<Task> findOverdue(@Param("now") LocalDateTime now);
}
```

### Controller Pattern (API Layer)

```java
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService service;

    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(
        @Valid @RequestBody TaskRequestDTO dto) {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(service.createTask(dto));
    }
}
```

## Next Steps

1. Add pagination and sorting to list endpoints
2. Implement user authentication with Spring Security
3. Add API documentation with Swagger/OpenAPI
4. Write unit and integration tests
5. Add caching with Spring Cache
6. Implement audit logging
7. Add search with Elasticsearch

## Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Spring Web MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [Jakarta Bean Validation](https://beanvalidation.org/)

## License

MIT
