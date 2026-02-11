@echo off
REM OAuth2 Security Test Script for Spring Boot Demo
REM This script tests the OAuth2 resource server configuration

echo ====================================
echo OAuth2 Security Test Script
echo ====================================
echo.

REM Configuration
set BASE_URL=http://localhost:8082
set AUTH_SERVER=https://your-auth-server
set TOKEN_ENDPOINT=%AUTH_SERVER%/oauth/token
set CLIENT_ID=your-client-id
set CLIENT_SECRET=your-client-secret

REM Colors for output
set GREEN=[92m
set RED=[91m
set YELLOW=[93m
set NC=[0m

echo Test Configuration:
echo - Base URL: %BASE_URL%
echo - Auth Server: %AUTH_SERVER%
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

echo Testing /swagger-ui/index.html (should be accessible)
curl -s -o nul -w "%%{http_code}" %BASE_URL%/swagger-ui/index.html
echo.
echo.

REM ==========================================
echo Step 2: Test Protected Endpoints (No Token)
echo ==========================================
echo.
echo %YELLOW%Testing protected endpoints (should fail without token)...%NC%

echo Testing /api/users (without token)
curl -s -o nul -w "%%{http_code}" %BASE_URL%/api/users
echo.
echo.

echo Testing /api/users/stats (without token)
curl -s -o nul -w "%%{http_code}" %BASE_URL%/api/users/stats
echo.
echo.

REM ==========================================
echo Step 3: Obtain OAuth2 Token
echo ==========================================
echo.
echo %YELLOW%Obtaining OAuth2 access token...%NC%
echo NOTE: This step requires a valid OAuth2 authorization server
echo If you don't have one, you can use a mock JWT for testing
echo.

REM Mock JWT for testing (replace with actual token from your auth server)
REM Example: eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9...
set MOCK_TOKEN=eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJ1c2VyMSIsInJvbGVzIjpbIlVTRVIiXSwiaWF0IjoxNjM0NTY3ODkwLCJleHAiOjE2MzQ1NzE0OTB9.mock-signature

echo Using mock token for demonstration:
echo %MOCK_TOKEN%
echo.

REM Real OAuth2 flow (uncomment when using real auth server):
REM curl -X POST %TOKEN_ENDPOINT% ^
REM   -u %CLIENT_ID%:%CLIENT_SECRET% ^
REM   -d "grant_type=client_credentials" ^
REM   -d "scope=read write"

REM ==========================================
echo Step 4: Test Protected Endpoints (With Token)
echo ==========================================
echo.
echo %YELLOW%Testing protected endpoints with valid token...%NC%

echo Testing /api/users (with token)
curl -s -X GET %BASE_URL%/api/users ^
  -H "Authorization: Bearer %MOCK_TOKEN%"
echo.
echo.

echo Testing /api/users/stats (with token, requires ADMIN role)
curl -s -X GET %BASE_URL%/api/users/stats ^
  -H "Authorization: Bearer %MOCK_TOKEN%"
echo.
echo.

echo Testing /api/demo/mybatis/basic (should be accessible via permitAll)
curl -s -X GET %BASE_URL%/api/demo/mybatis/basic ^
  -H "Authorization: Bearer %MOCK_TOKEN%"
echo.
echo.

REM ==========================================
echo Step 5: Test CORS Headers
echo ==========================================
echo.
echo %YELLOW%Testing CORS headers...%NC%

echo Testing OPTIONS preflight request
curl -s -X OPTIONS %BASE_URL%/api/users ^
  -H "Origin: http://localhost:3000" ^
  -H "Access-Control-Request-Method: GET" ^
  -H "Access-Control-Request-Headers: authorization" ^
  -v 2>&1 | findstr "Access-Control"
echo.
echo.

REM ==========================================
echo Summary
echo ==========================================
echo.
echo Test completed!
echo.
echo Summary:
echo 1. Public endpoints should work without authentication
echo 2. Protected endpoints should require a valid JWT token
echo 3. Admin endpoints require ADMIN role in the token
echo 4. CORS headers should be properly configured
echo.
echo %GREEN%To test with a real OAuth2 server:%NC%
echo 1. Update the AUTH_SERVER, CLIENT_ID, and CLIENT_SECRET variables
echo 2. Uncomment the real OAuth2 flow section
echo 3. Replace MOCK_TOKEN with the actual access token
echo.
echo %YELLOW%Note:%NC%
echo - Security configuration uses JWK Set URI for JWT validation
echo - Update spring.security.oauth2.resourceserver.jwt.jwk-set-uri in application.yml
echo - The mock token above is for demonstration only
echo.
pause
