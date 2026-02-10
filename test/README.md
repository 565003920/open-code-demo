# Test Scripts Directory

This directory contains various test scripts for the Spring Boot Demo application.

## Script Overview

### Windows Batch Files (.bat)

| File | Description | Usage |
|------|-------------|-------|
| `test_api.bat` | Basic API testing script | `test_api.bat` |
| `quick_test.bat` | Quick verification test | `quick_test.bat` |
| `test_cors_simple.bat` | Simple CORS test | `test_cors_simple.bat` |
| `fix_cors_test.bat` | Comprehensive CORS test | `fix_cors_test.bat` |
| `test-api.bat` | Alternative API test | `test-api.bat` |
| `start.bat` | Application startup script | `start.bat` |

### Shell Scripts (.sh)

| File | Description | Usage |
|------|-------------|-------|
| `test-api.sh` | Linux/Mac API test | `chmod +x test-api.sh && ./test-api.sh` |
| `start.sh` | Linux/Mac startup | `chmod +x start.sh && ./start.sh` |

### PowerShell Scripts (.ps1)

| File | Description | Usage |
|------|-------------|-------|
| `test_cors.ps1` | PowerShell CORS test | `powershell -ExecutionPolicy Bypass -File test_cors.ps1` |

### JavaScript Files (.js)

| File | Description | Usage |
|------|-------------|-------|
| `test_cors.js` | Node.js CORS test | `node test_cors.js` |

### HTML Files

| File | Description | Usage |
|------|-------------|-------|
| `cors_test.html` | Browser CORS test | Open in web browser |

## Quick Start

### Windows Users
1. Build the application first:
   ```bash
   mvn clean package -DskipTests
   ```

2. Run the quick test:
   ```bash
   cd test
   quick_test.bat
   ```

### Linux/Mac Users
1. Build the application first:
   ```bash
   mvn clean package -DskipTests
   ```

2. Run the test:
   ```bash
   cd test
   chmod +x test-api.sh
   ./test-api.sh
   ```

## CORS Testing

To test CORS configuration:

### Option 1: Browser Test
1. Open `cors_test.html` in a browser
2. Click test buttons to verify CORS headers

### Option 2: Command Line Test
```bash
# Windows
test_cors_simple.bat

# PowerShell
powershell -ExecutionPolicy Bypass -File test_cors.ps1

# Node.js
node test_cors.js
```

## Script Details

### `quick_test.bat`
- Builds the application
- Starts on port 8083
- Tests key endpoints
- Provides application URLs

### `fix_cors_test.bat`
- Comprehensive CORS testing
- Tests multiple origins
- Verifies preflight requests
- Checks all CORS headers

### `test_cors.ps1`
- PowerShell-based CORS test
- Starts application automatically
- Tests endpoints with proper headers
- Cleans up after testing

### `test_cors.js`
- Node.js CORS test
- Tests multiple endpoints
- Checks CORS header responses
- Command-line output

## Environment Requirements

- Java 8+
- Maven 3.6+
- MySQL 8.0+ (for database tests)
- Redis (for cache tests)
- Node.js (for JavaScript tests)
- PowerShell 5.0+ (for PowerShell tests)

## Notes

1. **Application must be built first** before running most tests
2. **Database and Redis** should be running for full functionality tests
3. **Port conflicts** - Some scripts use port 8083 to avoid conflicts
4. **Cleanup** - Scripts may start/stop the application automatically

## Troubleshooting

### "Application not found" errors
- Ensure you've built the application: `mvn clean package -DskipTests`
- Check that `target/demo-1.0.0.jar` exists

### "Port already in use" errors
- Kill existing Java processes: `taskkill //F //IM java.exe`
- Or use a different port by modifying the scripts

### "Connection refused" errors
- Ensure the application is running
- Check the port number in the script matches the running application

### PowerShell execution policy errors
```powershell
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
```

## Adding New Tests

When adding new test scripts:
1. Place them in this directory
2. Update this README with script details
3. Ensure they follow the naming convention
4. Include clear usage instructions