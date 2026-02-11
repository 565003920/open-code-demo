# Spring Security JWT 认证功能说明

## 📋 概述

本项目已集成 Spring Security + JWT 认证系统，实现了完整的用户登录、权限控制和 API 认证功能。

## 🆕 新增文件

### 1. 安全配置类
- **SecurityConfig.java** (`src/main/java/com/example/demo/config/`)
  - Spring Security 主配置类
  - 配置了 JWT 认证过滤器
  - 定义了公开和受保护的路由
  - 配置了异常处理器

### 2. JWT 相关类
- **JwtTokenUtil.java** (`src/main/java/com/example/demo/security/`)
  - JWT Token 生成和验证工具类
  - 支持用户名提取、过期检查
  - Token 有效期：24 小时

- **JwtAuthenticationFilter.java** (`src/main/java/com/example/demo/security/`)
  - JWT 认证过滤器
  - 在每个请求中检查并验证 Authorization 请求头
  - 从 JWT 中提取用户信息并设置到 Security Context

- **JwtAuthenticationEntryPoint.java** (`src/main/java/com/example/demo/security/`)
  - 未认证异常处理器
  - 返回 401 Unauthorized 状态码

- **JwtAccessDeniedHandler.java** (`src/main/java/com/example/demo/security/`)
  - 权限不足异常处理器
  - 返回 403 Forbidden 状态码

- **CustomUserDetailsService.java** (`src/main/java/com/example/demo/security/`)
  - 自定义用户详情服务
  - 从数据库加载用户信息和角色

- **PasswordHashGenerator.java** (`src/main/java/com/example/demo/security/`)
  - 密码哈希生成工具
  - 用于生成 BCrypt 加密的密码

### 3. 认证控制器
- **AuthController.java** (`src/main/java/com/example/demo/controller/`)
  - 用户登录接口：`POST /api/auth/login`
  - Token 验证接口：`GET /api/auth/validate`
  - 当前用户信息接口：`GET /api/auth/me`

### 4. 测试脚本
- **test_jwt_auth.bat** (`test/`)
  - JWT 认证测试脚本
  - 测试登录、Token 使用、权限控制

- **test_swagger_jwt.bat** (`test/`)
  - Swagger JWT 认证测试指南

## 📝 修改文件

### 1. 实体类
- **User.java** (`src/main/java/com/example/demo/entity/User.java`)
  - 添加了 `password` 字段（加密存储）
  - 添加了 `role` 字段（用户角色：ADMIN/USER）

### 2. 数据库脚本
- **init-database.sql** (`sql/init-database.sql`)
  - 更新了 users 表结构，添加 password 和 role 列
  - 插入了测试用户数据（密码已使用 BCrypt 加密）

### 3. 配置文件
- **application.yml** (`src/main/resources/application.yml`)
  - 移除了 OAuth2 相关配置
  - 添加了 JWT 配置项
  ```yaml
  spring:
    security:
      jwt:
        secret: ThisIsASecretKeyForJWTTokenGenerationThatMustBeLongEnoughForHS256Algorithm
        expiration: 86400000
  ```

- **SwaggerConfig.java** (`src/main/java/com/example/demo/config/SwaggerConfig.java`)
  - 添加了 JWT Bearer 安全方案
  - 添加了 API 认证说明文档
  - 配置了全局安全要求

- **CorsConfig.java** (`src/main/java/com/example/demo/config/CorsConfig.java`)
  - 添加了 `CorsConfigurationSource` Bean
  - 与 Spring Security 集成 CORS 支持

### 4. 控制器
- **DatabaseDemoController.java** (`src/main/java/com/example/demo/controller/DatabaseDemoController.java`)
  - 为演示接口添加了 `@PreAuthorize("permitAll()")`

- **HelloController.java** (`src/main/java/com/example/demo/controller/HelloController.java`)
  - 为基础接口添加了 `@PreAuthorize("permitAll()")`

- **UserController.java** (`src/main/java/com/example/demo/controller/UserController.java`)
  - 使用 `@PreAuthorize` 注解定义了各个端点的权限要求
  - `POST /api/users` - 需要 ADMIN 角色
  - `GET /api/users` - 需要 ADMIN 角色
  - `GET/PUT /api/users/{id}` - 需要 USER 或 ADMIN 角色
  - `DELETE /api/users/{id}` - 需要 ADMIN 角色
  - `GET /api/users/stats` - 需要 ADMIN 角色

### 5. Maven 依赖
- **pom.xml** (`pom.xml`)
  - 移除了 OAuth2 Resource Server 依赖
  - 添加了 JWT 库（jjwt-api, jjwt-impl, jjwt-jackson）

## 🔐 认证流程

```
┌──────────┐           ┌──────────────┐
│  用户登录  │ ───> │ 返回 JWT Token │
│  (用户名/密码)│           └──────────────┘
└──────────┘                       │
                                   v
                            ┌──────────────┐
                            │   JWT Token    │
                            └───────┬───────┘
                                        │
                                        v
                            ┌─────────────────┐
                            │  请求 API 端点  │
                            │  (带 Token)      │
                            └─────────────────┘
                                        │
                                        v
                           ┌──────────────────┐
                           │   JWT 过滤器   │
                           │ 验证 Token      │
                           │ 设置认证信息    │
                           └──────────────────┘
```

## 🔒 权限控制

### 公开访问端点（无需 Token）
- `/api/auth/login` - 用户登录
- `/api/auth/validate` - 验证 Token
- `/api/auth/me` - 获取当前用户
- `/api/hello` - 问候接口
- `/api/status` - 应用状态
- `/api/demo/**` - 演示接口
- `/swagger-ui/**` - Swagger UI
- `/v3/api-docs/**` - OpenAPI 文档
- `/druid/**` - Druid 监控

### 需要认证的端点
- `/api/users/*` - 用户管理接口

### 权限说明
| 角色 | 说明 |
|------|--------|
| ADMIN | 完全权限，可以访问所有用户接口 |
| USER | 普通用户权限，可以查看和更新自己的信息 |

### 方法级安全注解
```java
// 需要 ADMIN 角色
@PreAuthorize("hasRole('ADMIN')")

// 需要 USER 或 ADMIN 角色
@PreAuthorize("hasRole('USER') or hasRole('ADMIN')")

// 允许所有访问
@PreAuthorize("permitAll()")
```

## 👤 测试账户

| 用户名 | 密码 | 角色 | 权限范围 |
|--------|--------|------|----------|
| admin | admin123 | ADMIN | 完全权限 |
| user1 | user123 | USER | 普通用户 |
| user2 | user123 | USER | 普通用户 |
| test | user123 | USER | 普通用户 |

## 📖 数据库初始化

### 步骤 1: 创建数据库
```sql
CREATE DATABASE demo_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 步骤 2: 初始化数据
```bash
# 方式 1: 使用 mysql 命令
mysql -u root -p < sql/init-database.sql

# 方式 2: 在 MySQL 命令行中执行
mysql -u root -p
source sql/init-database.sql
```

### 步骤 3: 验证数据
```sql
USE demo_db;
SELECT username, role FROM users;
```

## 🚀 启动应用

### 构建项目
```bash
mvn clean compile
mvn clean package -DskipTests
```

### 运行应用
```bash
# 方式 1: 使用 Maven
mvn spring-boot:run

# 方式 2: 使用 java 命令
java -jar target/demo-1.0.0.jar
```

### 应用地址
- 主应用：http://localhost:8082
- Swagger UI：http://localhost:8082/swagger-ui/index.html
- Druid 监控：http://localhost:8082/druid (admin/admin123)

## 🔑 API 使用示例

### 1. 用户登录
```bash
curl -X POST "http://localhost:8082/api/auth/login?username=admin&password=admin123"
```

**响应示例：**
```json
{
  "success": true,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGc...（JWT Token）",
    "username": "admin",
    "type": "Bearer",
    "expiresIn": "86400 秒"
  },
  "timestamp": 1707425085296
}
```

### 2. 使用 Token 访问受保护 API
```bash
# 方式 1: cURL
curl -X GET "http://localhost:8082/api/users" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"

# 方式 2: PowerShell
$headers = @{
    "Authorization" = "Bearer YOUR_JWT_TOKEN"
}
Invoke-RestMethod -Uri "http://localhost:8082/api/users" -Headers $headers -Method GET
```

### 3. 验证 Token
```bash
curl -X GET "http://localhost:8082/api/auth/validate" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 4. 获取当前用户信息
```bash
curl -X GET "http://localhost:8082/api/auth/me" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 5. 测试权限控制
```bash
# 用户 1 (USER 角色) 尝试访问需要 ADMIN 的接口
curl -X GET "http://localhost:8082/api/users" \
  -H "Authorization: Bearer USER_TOKEN"

# 应该返回 403 Forbidden
```

## 📚 Swagger UI 使用说明

### 访问 Swagger UI
```
http://localhost:8082/swagger-ui/index.html
```

### 配置 JWT Token 步骤

1. **登录获取 Token**
   ```bash
   curl -X POST "http://localhost:8082/api/auth/login?username=user1&password=user123"
   ```
   从响应中复制 `data.token` 值

2. **在 Swagger 中配置 Token**
   - 点击右上角的 🔓 "Authorize" 按钮
   - 在弹出框中输入：`Bearer YOUR_TOKEN`
   - 点击 "Authorize" 确认
   - 成功后按钮会变为锁定状态

3. **测试 API**
   - 配置 Token 后，所有请求会自动携带该 Token
   - 可以直接在 Swagger UI 中测试受保护的 API

### Swagger UI 界面说明

- 左侧：API 分组和接口列表
- 右侧：接口详情和测试区域
- 右上角：认证按钮
- 🔒 锁定图标：Token 已配置
- 🔓 开锁图标：Token 未配置

## 🧪 测试脚本

### 运行测试脚本
```bash
cd test
test_jwt_auth.bat
```

### 测试脚本功能
- 测试公开端点（无需 Token）
- 测试登录接口并获取 Token
- 测试受保护端点（需要 Token）
- 测试权限控制（不同角色）
- 测试 Token 验证
- 测试无效 Token 的错误处理

## ⚠️ 常见问题

### 1. 登录失败：用户名或密码错误
**原因：**
- 数据库未初始化
- 密码哈希不正确

**解决方案：**
```bash
# 重新初始化数据库
mysql -u root -p < sql/init-database.sql

# 验证用户数据
mysql -u root -p -e "USE demo_db; SELECT username, role FROM users;"
```

### 2. Token 无效或过期
**原因：**
- Token 已过期（24小时有效期）
- Token 被修改
- JWT 密钥不匹配

**解决方案：**
- 重新登录获取新 Token
- 检查 `application.yml` 中的 `spring.security.jwt.secret` 配置

### 3. 权限不足（403 Forbidden）
**原因：**
- 用户角色不足以访问该 API
- Token 中的角色与数据库中不匹配

**解决方案：**
- 使用具有足够权限的账户登录
- 检查用户角色配置

### 4. Swagger 无法测试 API
**原因：**
- Token 配置不正确
- Token 缺少 `Bearer ` 前缀

**解决方案：**
- 确保输入格式为：`Bearer YOUR_TOKEN`（注意有空格）
- 重新登录获取新 Token

## 🔧 配置说明

### JWT 密钥配置
在 `application.yml` 中配置：
```yaml
spring:
  security:
    jwt:
      secret: ThisIsASecretKeyForJWTTokenGenerationThatMustBeLongEnoughForHS256Algorithm
      expiration: 86400000
```

**生产环境注意事项：**
- 将 `secret` 替换为强随机密钥（至少 256 位）
- 使用环境变量存储密钥：`${JWT_SECRET}`
- 密钥不要提交到版本控制系统

### CORS 配置
已配置支持以下源的跨域请求：
- http://localhost:8082
- http://127.0.0.1:8082
- http://localhost:8083
- http://localhost:3000
- http://127.0.0.1:3000

## 📊 技术栈

- Spring Boot 2.7.18
- Spring Security 5.7.x
- JWT (jsonwebtoken 0.11.5)
- MyBatis Plus 3.5.5
- Redis 5.0+
- MySQL 8.0+
- Springdoc OpenAPI 1.7.0

## 🎯 核心功能

✅ **用户认证**
  - 基于 Spring Security 的标准认证流程
  - BCrypt 密码加密
  - JWT Token 生成和验证
  - 从数据库加载用户和角色

✅ **权限控制**
  - 方法级安全注解
  - 基于角色的访问控制
  - 自定义异常处理

✅ **API 文档**
  - Swagger UI 集成 JWT 认证
  - 安全方案配置
  - 在线 API 测试

✅ **安全性**
  - CSRF 禁用（REST API）
  - 无状态会话管理
  - CORS 支持
  - Token 过期机制

## 📌 Git 状态

当前分支：`feature/spring-security-oauth2`

**待提交文件：**
- pom.xml
- sql/init-database.sql
- src/main/java/com/example/demo/config/*
- src/main/java/com/example/demo/controller/*
- src/main/java/com/example/demo/entity/User.java
- src/main/java/com/example/demo/security/*
- src/main/resources/application.yml
- test/*

## 🎉 总结

本项目的 Spring Security 集成已完成，包括：

1. ✅ 完整的 JWT 认证系统
2. ✅ 用户登录和 Token 管理
3. ✅ 基于角色的权限控制
4. ✅ Swagger UI JWT 认证集成
5. ✅ 统一的异常处理
6. ✅ CORS 跨域支持
7. ✅ 测试脚本和文档

**项目已编译成功，可以启动使用。**
