package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ApiDocController {

    @GetMapping("/api/docs")
    public Map<String, Object> getApiDocumentation() {
        Map<String, Object> docs = new HashMap<>();
        docs.put("application", "Spring Boot MySQL & Redis Demo");
        docs.put("description", "MySQL和Redis操作示例API文档");
        
        List<Map<String, Object>> endpoints = new ArrayList<>();
        
        // 用户管理API
        endpoints.add(createEndpoint("POST /api/users", "创建用户", "创建新用户（MySQL操作）"));
        endpoints.add(createEndpoint("GET /api/users/{id}", "获取用户", "获取用户详情（先查Redis缓存，再查MySQL）"));
        endpoints.add(createEndpoint("GET /api/users", "获取所有用户", "获取所有用户列表（使用缓存）"));
        endpoints.add(createEndpoint("PUT /api/users/{id}", "更新用户", "更新用户信息（更新MySQL并清除缓存）"));
        endpoints.add(createEndpoint("DELETE /api/users/{id}", "删除用户", "删除用户（删除MySQL数据并清除缓存）"));
        endpoints.add(createEndpoint("POST /api/users/{username}/login", "用户登录", "用户登录（演示Redis计数器）"));
        endpoints.add(createEndpoint("GET /api/users/{username}/login-stats", "登录统计", "获取用户登录次数统计"));
        endpoints.add(createEndpoint("GET /api/users/session/{sessionId}", "验证会话", "验证用户会话是否有效"));
        endpoints.add(createEndpoint("POST /api/users/session/{sessionId}/logout", "用户登出", "用户登出（删除会话）"));
        endpoints.add(createEndpoint("GET /api/users/stats", "用户统计", "获取用户统计信息"));
        
        // 数据库演示API
        endpoints.add(createEndpoint("GET /api/demo/mybatis/basic", "MyBatis Plus基本操作", "演示MyBatis Plus的CRUD操作"));
        endpoints.add(createEndpoint("GET /api/demo/mybatis/advanced", "MyBatis Plus高级操作", "演示MyBatis Plus的高级功能"));
        endpoints.add(createEndpoint("GET /api/demo/redis/basic", "Redis基本操作", "演示Redis的基本数据类型操作"));
        endpoints.add(createEndpoint("GET /api/demo/redis/service", "Redis服务操作", "演示RedisService封装的操作"));
        endpoints.add(createEndpoint("POST /api/demo/mysql/transaction", "MySQL事务", "演示MySQL事务操作"));
        endpoints.add(createEndpoint("GET /api/demo/performance", "性能对比", "对比有缓存和无缓存的性能差异"));
        endpoints.add(createEndpoint("DELETE /api/demo/cleanup", "清理数据", "清理测试数据"));
        
        // XML Mapper演示API
        endpoints.add(createEndpoint("POST /api/xml-mapper/complex-query", "复杂条件查询", "演示XML Mapper的复杂查询功能"));
        endpoints.add(createEndpoint("POST /api/xml-mapper/page-query", "分页查询", "演示XML Mapper的分页查询"));
        endpoints.add(createEndpoint("POST /api/xml-mapper/batch-operations", "批量操作", "演示XML Mapper的批量插入和更新"));
        endpoints.add(createEndpoint("GET /api/xml-mapper/stats", "统计查询", "演示XML Mapper的统计查询功能"));
        endpoints.add(createEndpoint("POST /api/xml-mapper/cached-query", "缓存查询", "演示结合Redis缓存的查询"));
        endpoints.add(createEndpoint("GET /api/xml-mapper/dynamic-sql", "动态SQL", "演示MyBatis动态SQL功能"));
        endpoints.add(createEndpoint("DELETE /api/xml-mapper/cleanup", "清理数据", "清理XML Mapper测试数据"));
        
        // 基础API
        endpoints.add(createEndpoint("GET /hello", "问候接口", "简单的问候接口"));
        endpoints.add(createEndpoint("GET /status", "状态检查", "应用状态检查"));
        
        docs.put("endpoints", endpoints);
        
        // 技术栈说明
        Map<String, String> techStack = new HashMap<>();
        techStack.put("框架", "Spring Boot 2.7.18");
        techStack.put("数据库", "MySQL 8.0+");
        techStack.put("缓存", "Redis");
        techStack.put("ORM", "MyBatis Plus 3.5.5");
        techStack.put("连接池", "Druid 1.2.20");
        techStack.put("API文档", "Swagger 3.0");
        techStack.put("构建工具", "Maven");
        techStack.put("Java版本", "Java 8");
        docs.put("techStack", techStack);
        
        // 使用示例
        List<String> examples = new ArrayList<>();
        examples.add("1. Swagger文档: 访问 http://localhost:8082/swagger-ui.html");
        examples.add("2. 创建用户: curl -X POST http://localhost:8082/api/users -H 'Content-Type: application/json' -d '{\"username\":\"testuser\",\"email\":\"test@example.com\"}'");
        examples.add("3. 获取用户: curl http://localhost:8082/api/users/1");
        examples.add("4. 用户登录: curl -X POST http://localhost:8082/api/users/testuser/login");
        examples.add("5. MyBatis Plus基本操作: curl http://localhost:8082/api/demo/mybatis/basic");
        examples.add("6. MyBatis Plus高级操作: curl http://localhost:8082/api/demo/mybatis/advanced");
        examples.add("7. Redis演示: curl http://localhost:8082/api/demo/redis/basic");
        examples.add("8. Druid监控: 访问 http://localhost:8082/druid (用户名: admin, 密码: admin123)");
        docs.put("examples", examples);
        
        return docs;
    }
    
    private Map<String, Object> createEndpoint(String path, String name, String description) {
        Map<String, Object> endpoint = new HashMap<>();
        endpoint.put("path", path);
        endpoint.put("name", name);
        endpoint.put("description", description);
        return endpoint;
    }
}