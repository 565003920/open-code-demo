@echo off
echo ===========================================
echo CORS Fix Test - Spring Boot Demo
echo ===========================================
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

echo 2. Starting application on port 8082...
start /B java -jar ../target/demo-1.0.0.jar
echo Application started. Waiting 8 seconds for initialization...
timeout /t 8 /nobreak >nul
echo.

echo 3. Testing CORS configuration...
echo.

echo 3.1 Testing Hello endpoint (should work now):
curl -s http://localhost:8082/api/hello
echo.
echo.

echo 3.2 Testing CORS headers with Origin: http://127.0.0.1:8082
curl -v -H "Origin: http://127.0.0.1:8082" http://localhost:8082/api/hello 2>&1 | findstr "Access-Control"
echo.

echo 3.3 Testing CORS headers with Origin: http://localhost:8082
curl -v -H "Origin: http://localhost:8082" http://localhost:8082/api/hello 2>&1 | findstr "Access-Control"
echo.

echo 3.4 Testing Users API endpoint:
curl -s http://localhost:8082/api/users
echo.
echo.

echo 3.5 Testing OPTIONS preflight for Users API:
curl -v -X OPTIONS -H "Origin: http://127.0.0.1:8082" -H "Access-Control-Request-Method: POST" http://localhost:8082/api/users 2>&1 | findstr "Access-Control"
echo.

echo 4. Testing Swagger documentation:
echo - Swagger UI: http://localhost:8082/swagger-ui/index.html
echo - OpenAPI JSON: http://localhost:8082/v3/api-docs
echo.

echo 5. Testing other API endpoints:
echo 5.1 MyBatis Plus demo:
curl -s http://localhost:8082/api/demo/mybatis/basic | findstr "success"
echo.

echo 5.2 Redis demo:
curl -s http://localhost:8082/api/demo/redis/basic | findstr "success"
echo.

echo 6. Expected CORS Headers (should see these):
echo    - Access-Control-Allow-Origin: http://127.0.0.1:8082 (or matching origin)
echo    - Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS, PATCH, HEAD
echo    - Access-Control-Allow-Headers: *
echo    - Access-Control-Allow-Credentials: true
echo    - Access-Control-Max-Age: 3600
echo.

echo 7. Application URLs:
echo - API Base: http://localhost:8082/api
echo - Swagger UI: http://localhost:8082/swagger-ui/index.html
echo - Druid Monitor: http://localhost:8082/druid (admin/admin123)
echo - API Documentation: http://localhost:8082/api/docs
echo.

echo 8. To test from browser:
echo - Open cors_test.html in browser
echo - Or open http://127.0.0.1:8082 in browser to test frontend
echo.

echo 9. To stop the application:
echo - Press Ctrl+C in the application window
echo - Or run: taskkill //F //IM java.exe
echo.

echo Test completed!
pause