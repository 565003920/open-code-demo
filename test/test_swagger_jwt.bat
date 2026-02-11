@echo off
REM Swagger JWT Authentication Test Guide
REM This script helps test JWT authentication through Swagger UI

echo ====================================
echo Swagger JWT 认证测试指南
echo ====================================
echo.

echo ====================================
echo Swagger UI 地址
echo ====================================
echo.
echo http://localhost:8082/swagger-ui/index.html
echo.
echo.

echo ====================================
echo 第一步：登录获取 JWT Token
echo ====================================
echo.
echo 使用以下账户登录：
echo.
echo 管理员账户:
echo   用户名: admin
echo   密码: admin123
echo   角色: ADMIN
echo.
echo 普通用户账户:
echo   用户名: user1
echo   密码: user123
echo   角色: USER
echo.
echo 登录命令:
echo   curl -X POST "http://localhost:8082/api/auth/login?username=user1^&password=user123"
echo.
echo.

echo ====================================
echo 第二步：在 Swagger 中配置 JWT Token
echo ====================================
echo.
echo 1. 打开浏览器访问: http://localhost:8082/swagger-ui/index.html
echo 2. 点击右上角的 🔓 "Authorize" 或 "授权" 按钮
echo 3. 在弹出框中输入 JWT Token
echo 4. 输入格式为: Bearer YOUR_TOKEN
echo 5. 点击 "Authorize" 确认
echo 6. 成功后按钮会显示为锁定状态
echo.
echo.

echo ====================================
echo 第三步：测试受保护的 API
echo ====================================
echo.
echo 现在可以直接在 Swagger UI 中测试 API：
echo - 所有请求会自动携带 JWT Token
echo - 无需手动添加 Authorization 请求头
echo.
echo.

echo ====================================
echo API 端点权限说明
echo ====================================
echo.
echo 公开访问（无需 Token）:
echo   - /api/auth/login        - 用户登录
echo   - /api/auth/validate     - 验证 Token
echo   - /api/auth/me           - 获取当前用户
echo   - /api/hello            - 问候接口
echo   - /api/status           - 应用状态
echo   - /api/demo/**          - 演示接口
echo   - /swagger-ui/**        - Swagger UI
echo   - /v3/api-docs/**       - OpenAPI 文档
echo.
echo.
echo 需要认证:
echo   - /api/users              - 获取用户列表 (需要 ADMIN)
echo   - /api/users/stats        - 用户统计 (需要 ADMIN)
echo   - /api/users/{id}        - 获取/更新用户 (需要 USER 或 ADMIN)
echo   - /druid/**              - Druid 监控
echo.
echo.

echo ====================================
echo 手动测试命令
echo ====================================
echo.

echo 1. 登录获取 Token:
echo    curl -X POST "http://localhost:8082/api/auth/login?username=user1^&password=user123"
echo.
pause

echo 2. 使用 Token 获取用户信息:
echo    curl -X GET "http://localhost:8082/api/auth/me" ^
echo      -H "Authorization: Bearer YOUR_JWT_TOKEN"
echo.
pause

echo 3. 使用 Token 获取用户列表 (需要权限):
echo    curl -X GET "http://localhost:8082/api/users" ^
echo      -H "Authorization: Bearer YOUR_JWT_TOKEN"
echo.
pause

echo ====================================
echo 完整测试流程
echo ====================================
echo.
echo 1. 首先运行登录命令获取 Token:
curl -s -X POST "http://localhost:8082/api/auth/login?username=user1&password=user123"
echo.
echo.
echo 2. 将上面返回的 token 值复制下来
echo.
echo 3. 在浏览器中打开 Swagger UI
echo    start http://localhost:8082/swagger-ui/index.html
echo.
echo.
echo 4. 点击 "Authorize" 按钮
echo.
echo 5. 输入: Bearer YOUR_COPIED_TOKEN
echo.
echo 6. 测试受保护的 API 端点
echo.
echo.

echo ====================================
echo 注意事项
echo ====================================
echo.
echo 1. Token 默认有效期: 24 小时
echo 2. Token 过期后需要重新登录
echo 3. 不同角色有不同的 API 访问权限
echo 4. 携带错误或过期的 Token 会返回 401 或 403
echo 5. Token 需要包含 "Bearer " 前缀（注意有空格）
echo.
echo.

echo ====================================
echo 测试完成！
echo ====================================
echo.
echo 请访问 http://localhost:8082/swagger-ui/index.html 进行测试
echo.
pause
