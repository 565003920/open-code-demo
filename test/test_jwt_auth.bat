@echo off
REM Spring Security JWT Authentication Test Script
REM This script tests the JWT-based authentication and authorization

echo ====================================
echo Spring Security JWT Test Script
echo ====================================
echo.

REM Configuration
set BASE_URL=http://localhost:8082

REM Colors for output
set GREEN=[92m
set RED=[91m
set YELLOW=[93m
set NC=[0m

echo Test Configuration:
echo - Base URL: %BASE_URL%
echo.

REM ==========================================
echo Step 1: Test Public Endpoints (No Token)
echo ==========================================
echo.
echo %YELLOW%Testing public endpoints (should succeed without token)...%NC%

echo Testing /api/hello
curl -s -X GET %BASE_URL%/api/hello
echo.
echo.

echo Testing /api/status
curl -s -X GET %BASE_URL%/api/status
echo.
echo.

echo Testing /api/auth/login (should be accessible)
echo curl -s -X GET %BASE_URL%/api/auth/login
echo.
echo.

REM ==========================================
echo Step 2: Test Login and Get Token
echo ==========================================
echo.
echo %YELLOW%Testing login endpoint...%NC%

echo Login with admin (password: admin123)
curl -s -X POST "%BASE_URL%/api/auth/login?username=admin&password=admin123"
echo.
echo.

REM Extract token from response (assuming successful login)
echo Login with user1 (password: user123)
curl -s -X POST "%BASE_URL%/api/auth/login?username=user1&password=user123"
echo.
echo.

REM Note: Extract the token manually from the response above
set TOKEN=your-jwt-token-here

echo.
echo %YELLOW%Note: Please copy the 'token' value from the login response above and update TOKEN variable%NC%
echo.
pause

REM ==========================================
echo Step 3: Test Protected Endpoints (With Token)
echo ==========================================
echo.
echo %YELLOW%Testing protected endpoints with valid token...%NC%

echo Testing /api/auth/me (get current user)
curl -s -X GET %BASE_URL%/api/auth/me ^
  -H "Authorization: Bearer %TOKEN%"
echo.
echo.

echo Testing /api/users (requires authentication)
curl -s -X GET %BASE_URL%/api/users ^
  -H "Authorization: Bearer %TOKEN%"
echo.
echo.

echo Testing /api/users/stats (requires ADMIN role)
curl -s -X GET %BASE_URL%/api/users/stats ^
  -H "Authorization: Bearer %TOKEN%"
echo.
echo.

REM ==========================================
echo Step 4: Test Protected Endpoints (Without Token)
echo ==========================================
echo.
echo %YELLOW%Testing protected endpoints without token (should fail)...%NC%

echo Testing /api/users (without token)
curl -s -o nul -w "%%{http_code}" %BASE_URL%/api/users
echo.

echo Testing /api/auth/me (without token)
curl -s -o nul -w "%%{http_code}" %BASE_URL%/api/auth/me
echo.
echo.

REM ==========================================
echo Step 5: Test Token Validation
echo ==========================================
echo.
echo %YELLOW%Testing token validation...%NC%

echo Validating current token
curl -s -X GET %BASE_URL%/api/auth/validate ^
  -H "Authorization: Bearer %TOKEN%"
echo.
echo.

REM ==========================================
echo Step 6: Test Invalid Token
echo ==========================================
echo.
echo %YELLOW%Testing with invalid token (should fail)...%NC%

echo Testing with invalid token
curl -s -X GET %BASE_URL%/api/auth/me ^
  -H "Authorization: Bearer invalid-token"
echo.
echo.

REM ==========================================
echo Summary
echo ==========================================
echo.
echo Test completed!
echo.
echo Summary:
echo 1. Public endpoints work without authentication
echo 2. Login endpoint returns JWT token
echo 3. Protected endpoints require valid JWT token
echo 4. Admin endpoints require ADMIN role
echo 5. Invalid/missing tokens return 401/403
echo.
echo %GREEN%Test Accounts:%NC%
echo - admin / admin123 (ROLE_ADMIN)
echo - user1 / user123 (ROLE_USER)
echo - user2 / user123 (ROLE_USER)
echo - test / user123 (ROLE_USER)
echo.
echo %YELLOW%Note:%NC%
echo - Passwords are BCrypt encrypted in database
echo - JWT tokens expire in 24 hours by default
echo - Update TOKEN variable with actual token from login response
echo.
pause
