// CORS Test Script for Spring Boot Demo
const http = require('http');

const API_BASE = 'http://localhost:8082';
const TEST_ENDPOINTS = [
    '/api/hello',
    '/api/demo/mybatis/basic',
    '/api/demo/redis/basic',
    '/api/users'
];

console.log('=== CORS Test for Spring Boot Demo ===\n');

function testEndpoint(endpoint) {
    return new Promise((resolve, reject) => {
        const options = {
            hostname: 'localhost',
            port: 8082,
            path: endpoint,
            method: 'GET',
            headers: {
                'Origin': 'http://127.0.0.1:8082'
            }
        };

        const req = http.request(options, (res) => {
            let data = '';
            
            res.on('data', (chunk) => {
                data += chunk;
            });
            
            res.on('end', () => {
                const result = {
                    endpoint: endpoint,
                    statusCode: res.statusCode,
                    headers: {
                        'Access-Control-Allow-Origin': res.headers['access-control-allow-origin'],
                        'Access-Control-Allow-Methods': res.headers['access-control-allow-methods'],
                        'Access-Control-Allow-Headers': res.headers['access-control-allow-headers'],
                        'Access-Control-Allow-Credentials': res.headers['access-control-allow-credentials']
                    },
                    body: data ? JSON.parse(data) : null
                };
                resolve(result);
            });
        });

        req.on('error', (error) => {
            reject({ endpoint: endpoint, error: error.message });
        });

        req.end();
    });
}

async function runTests() {
    console.log('Testing CORS configuration...\n');
    
    for (const endpoint of TEST_ENDPOINTS) {
        try {
            console.log(`Testing: ${endpoint}`);
            const result = await testEndpoint(endpoint);
            
            console.log(`  Status: ${result.statusCode}`);
            console.log(`  CORS Headers:`);
            console.log(`    - Access-Control-Allow-Origin: ${result.headers['Access-Control-Allow-Origin'] || 'NOT SET'}`);
            console.log(`    - Access-Control-Allow-Methods: ${result.headers['Access-Control-Allow-Methods'] || 'NOT SET'}`);
            console.log(`    - Access-Control-Allow-Credentials: ${result.headers['Access-Control-Allow-Credentials'] || 'NOT SET'}`);
            
            if (result.statusCode === 200) {
                console.log(`  ✓ Success\n`);
            } else {
                console.log(`  ✗ Failed with status ${result.statusCode}\n`);
            }
        } catch (error) {
            console.log(`  ✗ Error: ${error.error}\n`);
        }
    }
    
    console.log('=== Test Complete ===');
    console.log('\nExpected CORS Headers:');
    console.log('- Access-Control-Allow-Origin: http://127.0.0.1:8082');
    console.log('- Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS, PATCH, HEAD');
    console.log('- Access-Control-Allow-Credentials: true');
}

// Run tests
runTests().catch(console.error);