# Spring Boot MySQL & Redis 操作示例

这是一个完整的Spring Boot项目，演示了MySQL和Redis的集成操作。

## 技术栈

- **框架**: Spring Boot 2.7.18
- **数据库**: MySQL 8.0+
- **缓存**: Redis
- **ORM**: MyBatis Plus 3.5.5
- **连接池**: Druid 1.2.20
- **API文档**: Springdoc OpenAPI 1.7.0 (OpenAPI 3.0)
- **构建工具**: Maven
- **Java版本**: Java 8

## 项目结构

```
src/main/java/com/example/demo/
├── config/
│   ├── RedisConfig.java          # Redis配置类
│   ├── MyBatisPlusConfig.java    # MyBatis Plus配置
│   ├── MyMetaObjectHandler.java  # 元对象处理器
│   ├── JacksonConfig.java        # Jackson配置
│   └── SwaggerConfig.java        # Swagger配置
├── controller/
│   ├── ApiDocController.java     # API文档
│   ├── DatabaseDemoController.java # 数据库演示接口
│   ├── HelloController.java      # 基础接口
│   └── UserController.java       # 用户管理接口
├── entity/
│   └── User.java                 # 用户实体类
├── mapper/
│   └── UserMapper.java           # MyBatis Plus Mapper接口
├── service/
│   ├── RedisService.java         # Redis服务类
│   └── UserService.java          # 用户服务类
└── DemoApplication.java          # 应用启动类
```

## 功能特性

### 1. MyBatis Plus操作示例
- 基本的CRUD操作（通过MyBatis Plus）
- 分页查询
- 条件构造器（QueryWrapper/LambdaQueryWrapper）
- 自动填充字段
- 自定义Mapper方法
- Druid连接池监控

### 2. Redis操作示例
- 字符串操作
- 哈希操作
- 列表操作
- 集合操作
- 过期时间设置
- 递增/递减操作

### 3. 缓存策略
- 先查Redis缓存，再查MySQL
- 缓存穿透保护
- 缓存更新策略
- 会话管理

### 4. XML Mapper功能
- 复杂条件查询（动态SQL）
- 分页查询
- 批量操作（插入、更新）
- 统计查询
- 缓存集成查询

### 5. API文档
- Springdoc OpenAPI 3.0文档
- 自动生成API接口文档
- 在线测试接口
- 实体类和DTO文档

## 快速开始

### 环境要求
1. Java 8+
2. MySQL 8.0+
3. Redis 5.0+
4. Maven 3.6+

### 数据库配置
1. 创建数据库：
```sql
CREATE DATABASE demo_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 更新配置文件 `src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/demo_db
    username: your_username
    password: your_password
  
  redis:
    host: localhost
    port: 6379
    password: your_redis_password
```

### 启动应用
```bash
# 编译项目
mvn clean compile

# 运行应用
mvn spring-boot:run

# 或直接运行
java -jar target/demo-1.0.0.jar
```

应用将在 http://localhost:8082 启动。

## API接口

### 文档访问
- `GET /swagger-ui/index.html` - Swagger UI界面（可视化API文档，支持 JWT 认证）
- `GET /v3/api-docs` - OpenAPI 3.0 JSON文档
- `GET /api/docs` - 自定义API文档

### JWT 认证说明
本项目使用 JWT (JSON Web Token) 进行用户认证。

#### 如何在 Swagger 中使用 JWT Token:
1. **获取 Token**: 调用 `/api/auth/login` 登录获取 JWT Token
   ```bash
   curl -X POST "http://localhost:8082/api/auth/login?username=admin&password=admin123"
   ```
2. **配置 Token**: 在 Swagger UI 页面：
   - 点击右上角的 🔓 "Authorize" 按钮
   - 输入格式为 `Bearer {your_token}` (注意: Bearer 后面有空格)
   - 点击 "Authorize" 确认
   - 成功后按钮会变为锁定状态 🔒
3. **测试 API**: 所有 API 请求会自动携带 JWT Token

#### 测试账户:
| 用户名 | 密码 | 角色 | 权限 |
|--------|--------|------|--------|
| admin | admin123 | ADMIN | 完全权限 |
| user1 | user123 | USER | 普通用户权限 |
| user2 | user123 | USER | 普通用户权限 |
| test | user123 | USER | 普通用户权限 |

#### API 权限说明:
- **公开接口** (无需 Token): `/api/auth/**`, `/api/hello`, `/api/status`, `/api/demo/**`, `/swagger-ui/**`, `/v3/api-docs/**`
- **需要认证**: `/api/users` (GET/POST/DELETE), `/druid/**`
- **需要 ADMIN 角色**: `/api/users/stats`

#### 注意事项:
- JWT Token 默认有效期: 24 小时
- Token 过期后需要重新登录获取新 Token
- 携带错误或过期的 Token 会返回 401 或 403 错误

### 基础接口
- `GET /hello` - 问候接口
- `GET /status` - 应用状态

### 用户管理接口
- `POST /api/users` - 创建用户
- `GET /api/users/{id}` - 获取用户（带缓存）
- `GET /api/users` - 获取所有用户
- `PUT /api/users/{id}` - 更新用户
- `DELETE /api/users/{id}` - 删除用户
- `POST /api/users/{username}/login` - 用户登录
- `GET /api/users/{username}/login-stats` - 登录统计
- `GET /api/users/session/{sessionId}` - 验证会话
- `POST /api/users/session/{sessionId}/logout` - 用户登出
- `GET /api/users/stats` - 用户统计

### 数据库演示接口
- `GET /api/demo/mybatis/basic` - MyBatis Plus基本操作
- `GET /api/demo/mybatis/advanced` - MyBatis Plus高级操作
- `GET /api/demo/redis/basic` - Redis基本操作
- `GET /api/demo/redis/service` - Redis服务操作
- `POST /api/demo/mysql/transaction` - MySQL事务
- `GET /api/demo/performance` - 性能对比
- `DELETE /api/demo/cleanup` - 清理测试数据

### XML Mapper演示接口
- `POST /api/xml-mapper/complex-query` - 复杂条件查询
- `POST /api/xml-mapper/page-query` - 分页查询
- `POST /api/xml-mapper/batch-operations` - 批量操作
- `GET /api/xml-mapper/stats` - 统计查询
- `POST /api/xml-mapper/cached-query` - 带缓存的查询
- `GET /api/xml-mapper/dynamic-sql` - 动态SQL示例
- `DELETE /api/xml-mapper/cleanup` - 清理测试数据

## 使用示例

### 创建用户
```bash
curl -X POST http://localhost:8082/api/users \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","email":"test@example.com"}'
```

### 获取用户（带缓存）
```bash
curl http://localhost:8082/api/users/1
```

### 用户登录（演示Redis计数器）
```bash
curl -X POST http://localhost:8082/api/users/testuser/login
```

### MyBatis Plus操作演示
```bash
curl http://localhost:8082/api/demo/mybatis/basic
```

### Redis操作演示
```bash
curl http://localhost:8082/api/demo/redis/basic
```

## 测试脚本

项目包含测试脚本，可以快速验证所有功能。所有测试脚本位于 `test/` 目录下：

### 测试脚本目录结构
```
test/
├── README.md              # 测试脚本说明文档
├── *.bat                  # Windows批处理脚本
├── *.sh                   # Linux/Mac Shell脚本
├── *.ps1                  # PowerShell脚本
├── *.js                   # Node.js测试脚本
└── *.html                 # 浏览器测试页面
```

### 快速测试

#### Windows用户
```bash
cd test
quick_test.bat
```

#### Linux/Mac用户
```bash
cd test
chmod +x test-api.sh
./test-api.sh
```

#### CORS测试
```bash
cd test
# 浏览器测试：打开 cors_test.html
# 命令行测试：test_cors_simple.bat 或 node test_cors.js
```

### 详细说明
查看 `test/README.md` 获取完整的测试脚本说明和使用方法。

## 核心代码示例

### 1. Redis配置
```java
@Configuration
public class RedisConfig {
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        return template;
    }
}
```

### 2. 缓存策略实现
```java
public User getUserById(Long id) {
    String cacheKey = "user:" + id;
    
    // 先从Redis获取
    Object cachedUser = redisService.get(cacheKey);
    if (cachedUser != null) {
        return (User) cachedUser;
    }
    
    // Redis中没有，从MySQL获取
    User user = userRepository.findById(id).orElseThrow(...);
    
    // 存入Redis缓存
    redisService.setWithExpire(cacheKey, user, 24, TimeUnit.HOURS);
    
    return user;
}
```

### 3. XML Mapper示例
```xml
<!-- UserMapper.xml -->
<mapper namespace="com.example.demo.mapper.UserMapper">
    <!-- 复杂条件查询 -->
    <select id="findUsersByComplexCondition" resultType="User">
        SELECT * FROM user
        <where>
            <if test="username != null and username != ''">
                AND username LIKE CONCAT('%', #{username}, '%')
            </if>
            <if test="email != null and email != ''">
                AND email LIKE CONCAT('%', #{email}, '%')
            </if>
            <if test="startDate != null">
                AND created_at >= #{startDate}
            </if>
            <if test="endDate != null">
                AND created_at <= #{endDate}
            </if>
        </where>
        ORDER BY created_at DESC
    </select>
</mapper>
```

### 4. Redis服务封装
```java
@Service
public class RedisService {
    public void set(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }
    
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }
    
    public Boolean delete(String key) {
        return redisTemplate.delete(key);
    }
    
    public Long increment(String key, long delta) {
        return redisTemplate.opsForValue().increment(key, delta);
    }
}
```

## 配置说明

### application.yml
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/demo_db
    username: root
    password: password
  
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
  
  redis:
    host: localhost
    port: 6379
    timeout: 2000ms
    lettuce:
      pool:
        max-active: 8
        max-idle: 8
```

## 注意事项

1. **MySQL连接**：确保MySQL服务已启动，数据库已创建
2. **Redis连接**：确保Redis服务已启动
3. **缓存策略**：根据实际业务需求调整缓存过期时间
4. **事务管理**：使用@Transactional注解确保数据一致性
5. **错误处理**：所有接口都有完整的错误处理

## 监控与文档

### OpenAPI 3.0文档
访问 http://localhost:8082/swagger-ui/index.html
- 基于Springdoc OpenAPI的API文档界面
- 支持OpenAPI 3.0规范
- 在线测试API接口
- 自动生成请求参数和响应示例
- 支持分组查看不同模块的API
- 查看实体类定义和DTO结构
- 支持JSON Schema验证

### Druid监控
访问 http://localhost:8082/druid
- 用户名: admin
- 密码: admin123
- 监控SQL执行性能
- 查看连接池状态
- 检测慢SQL查询
- 防火墙保护

### 自定义API文档
访问 http://localhost:8082/api/docs
- 项目完整的API列表
- 技术栈说明
- 使用示例和curl命令
- 快速入门指南

## 扩展建议

1. **添加分页查询**：为用户列表接口添加分页功能
2. **添加搜索功能**：支持按用户名、邮箱搜索用户
3. **添加权限控制**：集成Spring Security
4. **添加监控**：集成Spring Boot Actuator
5. **添加日志**：完善操作日志记录
6. **添加测试**：编写单元测试和集成测试
7. **完善Swagger**：为所有API添加详细的文档注解
8. **添加API版本控制**：支持API版本管理

## 故障排除

1. **连接MySQL失败**：检查数据库配置、网络连接、权限设置
2. **连接Redis失败**：检查Redis服务状态、密码配置
3. **应用启动失败**：检查Java版本、依赖冲突
4. **API返回错误**：查看应用日志获取详细错误信息

## 许可证

MIT License