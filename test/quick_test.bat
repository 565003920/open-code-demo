@echo off
echo ========================================
echo Spring Boot Demo Application Quick Test
echo ========================================
echo.

echo 1. Building application...
cd ..
call mvn clean package -DskipTests
if %errorlevel% neq 0 (
    echo Build failed!
    exit /b 1
)
echo Build successful!
echo.

echo 2. Starting application on port 8083...
start /B java -jar ../target/demo-1.0.0.jar --server.port=8083
echo Application started. Waiting 10 seconds for initialization...
timeout /t 10 /nobreak >nul
echo.

echo 3. Testing endpoints...
echo.

echo 3.1 Testing Hello endpoint:
curl -s http://localhost:8083/api/hello
echo.
echo.

echo 3.2 Testing OpenAPI documentation:
curl -s http://localhost:8083/v3/api-docs | findstr "openapi"
echo.

echo 3.3 Testing MyBatis Plus endpoint:
curl -s http://localhost:8083/api/demo/mybatis/basic
echo.
echo.

echo 3.4 Testing Redis endpoint:
curl -s http://localhost:8083/api/demo/redis/basic
echo.
echo.

echo 4. Application URLs:
echo - API Documentation: http://localhost:8083/swagger-ui/index.html
echo - OpenAPI JSON: http://localhost:8083/v3/api-docs
echo - Druid Monitor: http://localhost:8083/druid (admin/admin123)
echo.

echo 5. To stop the application:
echo - Press Ctrl+C in the application window
echo - Or find and kill the Java process
echo.

echo Test completed!
pause