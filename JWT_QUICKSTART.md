# JWT 认证快速开始指南

## 🚀 快速开始（5 分钟上手）

### 第一步：初始化数据库

```bash
# 连接到 MySQL
mysql -u root -p

# 创建数据库
CREATE DATABASE demo_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

# 初始化数据（包含测试用户）
source sql/init-database.sql

# 验证用户数据
USE demo_db;
SELECT username, role FROM users;

# 退出
exit;
```

### 第二步：启动应用

```bash
# 进入项目目录
cd D:\gitWorkSpace\open-code

# 编译并启动
mvn clean package -DskipTests
mvn spring-boot:run
```

### 第三步：登录获取 Token

```bash
# 使用管理员账户登录
curl -X POST "http://localhost:8082/api/auth/login?username=admin&password=admin123"
```

**复制响应中的 `data.token` 值到剪贴板**

### 第四步：在 Swagger 中配置 Token

1. 打开浏览器访问：http://localhost:8082/swagger-ui/index.html
2. 点击右上角的 🔓 "Authorize" 按钮
3. 输入：`Bearer YOUR_COPIED_TOKEN`
4. 点击 "Authorize" 确认
5. 看到按钮变为 🔒 锁定状态

### 第五步：测试 API

在 Swagger UI 中：
1. 展开 `/api/users` 分组
2. 点击 `GET /api/users` → "Try it out"
3. 执行请求
4. 查看响应 - 应该返回用户列表

## 📱 测试账户速查表

| 场景 | 用户名 | 密码 | Token | 结果 |
|------|--------|--------|-------|------|
| 管理员登录 | admin | admin123 | ✅ 获取 Token | 成功 |
| 查看所有用户 | - | admin Token | ✅ | 成功 |
| 普通用户登录 | user1 | user123 | ✅ 获取 Token | 成功 |
| 查看自己信息 | - | user1 Token | ✅ | 成功 |
| 普通用户登录 | test | user123 | ✅ 获取 Token | 成功 |
| 无 Token 访问 | - | - | ❌ 401 错误 |
| user1 访问管理员接口 | user1 | admin Token | ❌ 403 权限不足 |

## 📸 常用 API 命令

### 登录
```bash
# 管理员
curl -X POST "http://localhost:8082/api/auth/login?username=admin&password=admin123"

# 普通用户
curl -X POST "http://localhost:8082/api/auth/login?username=user1&password=user123"
```

### 获取用户列表（需要 ADMIN）
```bash
curl -X GET "http://localhost:8082/api/users" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### 获取用户信息（需要认证）
```bash
curl -X GET "http://localhost:8082/api/users/1" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### 验证 Token
```bash
curl -X GET "http://localhost:8082/api/auth/validate" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### 获取当前用户
```bash
curl -X GET "http://localhost:8082/api/auth/me" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## 🔐 Token 格式说明

### 正确格式
```
Bearer eyJhbGc...（完整的 JWT Token）
```

### 错误格式（会导致 401）
```
❌ eyJhbGc...（缺少 Bearer 前缀）
❌ Bearer: eyJhbGc...（多余冒号）
❌ BearereyJhbGc...（拼写错误）
```

### 注意事项
- `Bearer` 和 `YOUR_TOKEN` 之间必须有一个空格
- 不要有多余的空格或标点
- Token 不要包含引号

## ⚠️ 错误排查

### 401 Unauthorized - 未认证
**原因：**
- 没有携带 Token
- Token 格式不正确
- Token 已过期
- Token 无效

**解决：**
```bash
# 1. 检查是否携带了 Token
curl -v -X GET "http://localhost:8082/api/users"

# 2. 重新登录获取新 Token
curl -X POST "http://localhost:8082/api/auth/login?username=admin&password=admin123"
```

### 403 Forbidden - 权限不足
**原因：**
- 用户角色不足以访问该 API
- 使用了普通用户 Token 访问管理员接口

**解决：**
- 使用管理员账户登录
- 检查用户角色配置

## 📚 文档说明

详细的功能说明和配置指南，请查看：
- **JWT_AUTH_GUIDE.md** - 完整的 JWT 认证功能说明
- **README.md** - 项目整体说明
- **Swagger UI** - http://localhost:8082/swagger-ui/index.html

## 🎯 下一步

### 完成后可以：
1. ✅ 使用 Swagger UI 在线测试所有 API
2. ✅ 在前端应用中集成 JWT 认证
3. ✅ 实现基于角色的权限控制
4. ✅ 集成 OAuth2 第三方登录

### 生产环境注意事项：
- ⚠️ 修改 `application.yml` 中的 JWT 密钥
- ⚠️ 配置 HTTPS 证书
- ⚠️ 设置合适的 Token 过期时间
- ⚠️ 实现刷新 Token 机制
- ⚠️ 添加日志记录

## 🆘 需要帮助？

查看详细文档：
- JWT 认证说明：`JWT_AUTH_GUIDE.md`
- 项目 README：`README.md`

运行测试脚本：
```bash
cd test
test_jwt_auth.bat
```
