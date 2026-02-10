# Spring Boot Demo Application - Test Guide

## Application Overview
This is a complete Spring Boot demo application with:
- Spring Boot 2.7.18
- MySQL 8.0+ database
- Redis caching
- MyBatis Plus ORM
- Druid connection pool
- Springdoc OpenAPI documentation

## Quick Start

### 1. Prerequisites
- Java 8+
- MySQL 8.0+ (running on localhost:3306)
- Redis (running on localhost:6379, password: 111111)

### 2. Database Setup
```sql
CREATE DATABASE demo_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE demo_db;

CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_created_at (created_at)
);

CREATE TABLE demo_table (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    value VARCHAR(255),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

### 3. Build and Run
```bash
# Build the application
mvn clean package -DskipTests

# Run on default port (8082)
java -jar target/demo-1.0.0.jar

# Or run on custom port
java -jar target/demo-1.0.0.jar --server.port=8083
```

### 4. Using Maven Spring Boot Plugin
```bash
# Run with Maven
mvn spring-boot:run
```

## API Endpoints

### Hello World
```
GET /api/hello
```
Returns a simple greeting message.

### Database Demo Endpoints
```
GET /api/demo/mybatis/basic      # MyBatis Plus基本操作
GET /api/demo/mybatis/advanced   # MyBatis Plus高级操作
GET /api/demo/redis/basic        # Redis基本操作
GET /api/demo/redis/service      # Redis服务类操作
POST /api/demo/mysql/transaction # MySQL事务示例
GET /api/demo/performance        # 性能对比测试
DELETE /api/demo/cleanup         # 清理测试数据
```

### XML Mapper Endpoints
```
POST /api/xml-mapper/complex-query    # 复杂条件查询
POST /api/xml-mapper/page-query       # 分页查询
POST /api/xml-mapper/batch-operations # 批量操作
GET /api/xml-mapper/stats             # 统计查询
POST /api/xml-mapper/cached-query     # 带缓存的查询
GET /api/xml-mapper/dynamic-sql       # 动态SQL示例
DELETE /api/xml-mapper/cleanup        # 清理测试数据
```

### API Documentation
```
GET /v3/api-docs              # OpenAPI JSON文档
GET /swagger-ui/index.html    # Swagger UI界面
```

## Monitoring and Management

### Druid Monitor
- URL: `http://localhost:8082/druid`
- Username: `admin`
- Password: `admin123`

### Health Check
```
GET /actuator/health
```

## Test Scripts

### Test Scripts Location
All test scripts are located in the `test/` directory. See `test/README.md` for complete documentation.

### Basic Test Scripts

#### Windows (test/quick_test.bat)
```batch
cd test
quick_test.bat
```

#### Linux/Mac (test/test-api.sh)
```bash
cd test
chmod +x test-api.sh
./test-api.sh
```

#### CORS Testing
```bash
cd test
# Browser test: Open cors_test.html
# Command line: test_cors_simple.bat or node test_cors.js
# PowerShell: powershell -ExecutionPolicy Bypass -File test_cors.ps1
```

### Available Test Scripts
- `test/quick_test.bat` - Quick verification test
- `test/fix_cors_test.bat` - Comprehensive CORS test
- `test/test_cors.ps1` - PowerShell CORS test
- `test/test_cors.js` - Node.js CORS test
- `test/cors_test.html` - Browser CORS test
- `test/test-api.sh` - Linux/Mac API test
- `test/test-api.bat` - Windows API test

## Common Issues and Solutions

### 1. Port Already in Use
```bash
# Find process using port 8082
netstat -ano | findstr :8082

# Kill the process (Windows)
taskkill /F /PID <PID>

# Or run on different port
java -jar target/demo-1.0.0.jar --server.port=8083
```

### 2. Database Connection Issues
- Verify MySQL is running: `mysql -u root -p`
- Check database exists: `SHOW DATABASES;`
- Update application.yml with correct credentials

### 3. Redis Connection Issues
- Verify Redis is running: `redis-cli ping`
- Check Redis password: `AUTH 111111`
- Update application.yml with correct Redis configuration

### 4. Swagger Documentation Not Showing
- Check Springdoc dependencies in pom.xml
- Verify @OpenAPIDefinition annotation in SwaggerConfig
- Access Swagger UI at: `http://localhost:8082/swagger-ui/index.html`

## Performance Testing

### Cache Performance Test
```bash
# Test cache performance
curl -s http://localhost:8082/api/demo/performance
```

### XML Mapper Cache Test
```bash
# Test XML mapper with cache
curl -X POST http://localhost:8082/api/xml-mapper/cached-query \
  -H "Content-Type: application/json" \
  -d '{"username":"test"}'
```

## Cleanup

### Clean Test Data
```bash
# Clean all test data
curl -X DELETE http://localhost:8082/api/demo/cleanup
curl -X DELETE http://localhost:8082/api/xml-mapper/cleanup
```

### Reset Application
```bash
# Stop application
Ctrl+C

# Clear Redis cache
redis-cli -a 111111 FLUSHALL

# Clear MySQL test data
mysql -u root -p demo_db -e "DELETE FROM user; DELETE FROM demo_table;"
```

## Next Steps

1. **Add Unit Tests**: Create comprehensive test suite
2. **Add Integration Tests**: Test database and Redis integration
3. **Add Security**: Implement Spring Security with JWT
4. **Add Logging**: Configure comprehensive logging
5. **Add Monitoring**: Integrate with Prometheus and Grafana
6. **Containerize**: Create Docker configuration
7. **CI/CD**: Set up GitHub Actions pipeline

## Support
For issues or questions:
1. Check application logs in `logs/` directory
2. Review Druid monitor for database statistics
3. Check Redis monitor for cache statistics
4. Review API documentation at `/swagger-ui/index.html`
