@echo off
echo ===========================================
echo CORS Configuration Test for Spring Boot Demo
echo ===========================================
echo.

echo 1. Starting Spring Boot application...
start /B java -jar ../target/demo-1.0.0.jar
echo Application starting... Waiting 5 seconds...
timeout /t 5 /nobreak >nul
echo.

echo 2. Testing CORS headers...
echo.

echo Test 1: Testing with Origin: http://127.0.0.1:8082
curl -v -H "Origin: http://127.0.0.1:8082" http://localhost:8082/api/hello 2>&1 | findstr "Access-Control"
echo.

echo Test 2: Testing with Origin: http://localhost:8082
curl -v -H "Origin: http://localhost:8082" http://localhost:8082/api/hello 2>&1 | findstr "Access-Control"
echo.

echo Test 3: Testing OPTIONS preflight request
curl -v -X OPTIONS -H "Origin: http://127.0.0.1:8082" -H "Access-Control-Request-Method: POST" http://localhost:8082/api/users 2>&1 | findstr "Access-Control"
echo.

echo 4. Expected CORS Headers:
echo    - Access-Control-Allow-Origin: http://127.0.0.1:8082 (or matching origin)
echo    - Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS, PATCH, HEAD
echo    - Access-Control-Allow-Headers: *
echo    - Access-Control-Allow-Credentials: true
echo    - Access-Control-Max-Age: 3600
echo.

echo 5. To stop the application:
echo    Find and kill the Java process
echo.

pause