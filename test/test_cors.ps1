# PowerShell script to test CORS configuration

Write-Host "=== CORS Test for Spring Boot Demo ===" -ForegroundColor Cyan
Write-Host ""

# Start the application
Write-Host "1. Starting Spring Boot application..." -ForegroundColor Yellow
$process = Start-Process -FilePath "java" -ArgumentList "-jar ../target/demo-1.0.0.jar" -PassThru -NoNewWindow
Write-Host "Application started with PID: $($process.Id)"
Write-Host "Waiting 10 seconds for initialization..."
Start-Sleep -Seconds 10
Write-Host ""

# Test endpoints
Write-Host "2. Testing endpoints..." -ForegroundColor Yellow
Write-Host ""

# Test Hello endpoint
Write-Host "2.1 Testing /api/hello endpoint:" -ForegroundColor Green
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8082/api/hello" -Method GET
    Write-Host "   Status: $($response.StatusCode) $($response.StatusDescription)" -ForegroundColor Green
    Write-Host "   Response: $($response.Content)" -ForegroundColor Gray
} catch {
    Write-Host "   Error: $_" -ForegroundColor Red
}
Write-Host ""

# Test CORS headers
Write-Host "2.2 Testing CORS headers with Origin: http://127.0.0.1:8082" -ForegroundColor Green
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8082/api/hello" -Method GET -Headers @{
        "Origin" = "http://127.0.0.1:8082"
    }
    
    Write-Host "   Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "   CORS Headers:" -ForegroundColor Gray
    foreach ($header in $response.Headers.Keys) {
        if ($header -like "*Access-Control*") {
            Write-Host "     $header : $($response.Headers[$header])" -ForegroundColor Gray
        }
    }
} catch {
    Write-Host "   Error: $_" -ForegroundColor Red
}
Write-Host ""

# Test OPTIONS preflight
Write-Host "2.3 Testing OPTIONS preflight request:" -ForegroundColor Green
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8082/api/users" -Method OPTIONS -Headers @{
        "Origin" = "http://127.0.0.1:8082"
        "Access-Control-Request-Method" = "POST"
        "Access-Control-Request-Headers" = "Content-Type"
    }
    
    Write-Host "   Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "   Preflight Headers:" -ForegroundColor Gray
    foreach ($header in $response.Headers.Keys) {
        if ($header -like "*Access-Control*") {
            Write-Host "     $header : $($response.Headers[$header])" -ForegroundColor Gray
        }
    }
} catch {
    Write-Host "   Error: $_" -ForegroundColor Red
}
Write-Host ""

# Test Users API
Write-Host "2.4 Testing Users API:" -ForegroundColor Green
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8082/api/users" -Method GET -Headers @{
        "Origin" = "http://127.0.0.1:8082"
    }
    Write-Host "   Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "   Response length: $($response.Content.Length) characters" -ForegroundColor Gray
} catch {
    Write-Host "   Error: $_" -ForegroundColor Red
}
Write-Host ""

# Display expected configuration
Write-Host "3. Expected CORS Configuration:" -ForegroundColor Cyan
Write-Host "   - Allowed Origins: localhost:8082, 127.0.0.1:8082, localhost:8083, 127.0.0.1:8083, localhost:3000, 127.0.0.1:3000" -ForegroundColor Gray
Write-Host "   - Allowed Methods: GET, POST, PUT, DELETE, OPTIONS, PATCH, HEAD" -ForegroundColor Gray
Write-Host "   - Allowed Headers: *" -ForegroundColor Gray
Write-Host "   - Allow Credentials: true" -ForegroundColor Gray
Write-Host "   - Max Age: 3600 seconds" -ForegroundColor Gray
Write-Host ""

# Display URLs
Write-Host "4. Application URLs:" -ForegroundColor Cyan
Write-Host "   - API Base: http://localhost:8082/api" -ForegroundColor Gray
Write-Host "   - Swagger UI: http://localhost:8082/swagger-ui/index.html" -ForegroundColor Gray
Write-Host "   - OpenAPI JSON: http://localhost:8082/v3/api-docs" -ForegroundColor Gray
Write-Host "   - Druid Monitor: http://localhost:8082/druid (admin/admin123)" -ForegroundColor Gray
Write-Host "   - API Documentation: http://localhost:8082/api/docs" -ForegroundColor Gray
Write-Host ""

# Stop the application
Write-Host "5. Stopping application..." -ForegroundColor Yellow
Stop-Process -Id $process.Id -Force
Write-Host "Application stopped." -ForegroundColor Green
Write-Host ""

Write-Host "=== Test Complete ===" -ForegroundColor Cyan