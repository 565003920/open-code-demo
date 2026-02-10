@echo off
echo Testing Spring Boot Application...
echo.

echo 1. Testing Hello endpoint:
curl -s http://localhost:8082/api/hello
echo.
echo.

echo 2. Testing OpenAPI documentation:
curl -s http://localhost:8082/v3/api-docs | findstr "openapi"
echo.

echo 3. Testing Swagger UI:
echo Open http://localhost:8082/swagger-ui/index.html in browser
echo.

echo 4. Testing MyBatis Plus endpoint:
curl -s http://localhost:8082/api/demo/mybatis/basic
echo.
echo.

echo 5. Testing Redis endpoint:
curl -s http://localhost:8082/api/demo/redis/basic
echo.
echo.

echo Test completed.