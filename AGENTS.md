# AGENTS.md - Agent Coding Guidelines for Spring Boot Demo

## Project Overview
This is a **Spring Boot 2.7.18** Java project demonstrating MySQL and Redis integration with MyBatis Plus. The application provides REST APIs with comprehensive testing infrastructure across multiple platforms.

## Build, Test, and Lint Commands

### Maven Commands
```bash
# Build Commands
mvn clean compile           # Compile the project
mvn clean package          # Build JAR with tests
mvn clean package -DskipTests  # Build JAR skipping tests
mvn spring-boot:run        # Run the application
java -jar target/demo-1.0.0.jar  # Run built JAR

# Testing Commands
cd test                    # Navigate to test directory
./quick_test.bat          # Windows: Quick verification test
./test_api.bat            # Windows: Basic API testing
./test-api.sh             # Linux/Mac: Shell script testing
powershell -ExecutionPolicy Bypass -File test_cors.ps1  # PowerShell CORS test
node test_cors.js          # Node.js CORS testing

# Test individual endpoints manually
curl http://localhost:8082/api/hello
curl http://localhost:8082/v3/api-docs
```

### Application URLs
- **Main Application**: http://localhost:8082
- **Swagger UI**: http://localhost:8082/swagger-ui/index.html
- **OpenAPI JSON**: http://localhost:8082/v3/api-docs
- **Druid Monitor**: http://localhost:8082/druid (admin/admin123)
- **Custom API Docs**: http://localhost:8082/api/docs

## Code Style Guidelines

### Java Coding Standards

#### Package Structure
- Follow standard Maven directory structure
- Base package: `com.example.demo`
- Subpackages: `controller`, `service`, `entity`, `mapper`, `config`, `dto`

#### Imports Organization
```java
// Standard Java imports (java.*)
import java.time.LocalDateTime;
import java.util.List;

// Third-party imports (org.*, com.*)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// Project imports
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
```

#### Naming Conventions
- **Classes**: PascalCase (UserController, UserService)
- **Methods**: camelCase (createUser, getUserById)
- **Variables**: camelCase (userRepository, userId)
- **Constants**: UPPER_SNAKE_CASE (MAX_RETRY_ATTEMPTS)
- **Packages**: lowercase (com.example.demo.controller)
- **Files**: PascalCase matching class name

#### Entity Guidelines
```java
@TableName("users")
@Schema(description = "用户实体类")
public class User {
    
    @TableId(type = IdType.AUTO)
    @Schema(description = "用户ID", example = "1")
    private Long id;
    
    @TableField(value = "username")
    @Schema(description = "用户名", required = true, example = "john_doe")
    private String username;
    
    @TableField(value = "created_at", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
```

#### Controller Guidelines
```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try {
            User createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(createSuccessResponse("用户创建成功", createdUser));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(createErrorResponse(e.getMessage()));
        }
    }
}
```

### Error Handling
- Use ResponseEntity for consistent API responses
- Implement try-catch blocks in service methods
- Return meaningful error messages in Chinese
- Use appropriate HTTP status codes
- Log errors with proper context

### API Response Format
```java
// Success response
{
    "success": true,
    "message": "操作成功",
    "data": { ... }
}

// Error response
{
    "success": false,
    "message": "错误信息",
    "error": "详细错误描述"
}
```

### Database and Configuration
- Use MyBatis Plus for database operations
- Configure connection pooling with Druid
- Enable SQL logging for development: `log-impl: org.apache.ibatis.logging.stdout.StdOutImpl`
- Use camelCase for Java properties, snake_case for database columns
- Implement proper transaction management

### Documentation
- Use OpenAPI 3.0 annotations (`@Schema`)
- Document all public APIs with Swagger
- Include Chinese comments for business logic
- Provide example values in @Schema annotations

### Testing Guidelines
- No traditional unit tests (uses script-based testing)
- Test endpoints via shell scripts (.bat, .sh, .ps1)
- Include CORS testing for all cross-origin scenarios
- Test both success and error scenarios
- Use cURL for API endpoint testing

### Configuration Standards
- Use application.yml for configuration
- Externalize sensitive data (passwords, URLs)
- Use profiles for different environments
- Configure connection pooling properly
- Enable monitoring endpoints (Druid, Actuator)

### Security Considerations
- Implement proper CORS configuration
- Use HTTPS in production
- Validate all user inputs with @Valid
- Implement proper authentication/authorization when needed
- Log security-related events

## Development Workflow

1. **Setup**: Configure MySQL and Redis in application.yml
2. **Database**: Run `sql/init-database.sql` to create schema
3. **Build**: Run `mvn clean package`
4. **Test**: Use appropriate test scripts based on platform
5. **Run**: Execute `mvn spring-boot:run`
6. **Monitor**: Access Swagger UI and Druid monitor

## Environment Requirements
- Java 8+
- Maven 3.8+
- MySQL 5.7+
- Redis 5.0+
- Node.js (for JavaScript tests)
- PowerShell 5.0+ (for PowerShell tests)

## Troubleshooting
- Port conflicts: Use `taskkill //F //IM java.exe` to kill processes
- Connection issues: Verify MySQL/Redis are running
- Build failures: Check Maven dependencies and Java version
- CORS issues: Test with provided CORS scripts
