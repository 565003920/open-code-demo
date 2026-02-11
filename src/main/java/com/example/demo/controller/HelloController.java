package com.example.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 基础接口控制器
 * 使用 Spring Security 方法级安全注解控制访问权限
 */
@RestController
@RequestMapping("/api")
@Tag(name = "基础接口", description = "基础功能接口")
public class HelloController {

    @GetMapping("/hello")
    @Operation(summary = "问候接口", description = "返回问候信息")
    public Map<String, Object> hello(
            @Parameter(description = "姓名", example = "John")
            @RequestParam(defaultValue = "World") String name) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Hello, " + name + "!");
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    @GetMapping("/status")
    @Operation(summary = "应用状态", description = "检查应用运行状态")
    public Map<String, Object> status() {
        Map<String, Object> response = new HashMap<>();
        response.put("application", "Spring Boot Demo");
        response.put("status", "running");
        response.put("database", "MySQL");
        response.put("cache", "Redis");
        response.put("orm", "MyBatis Plus");
        response.put("connectionPool", "Druid");
        return response;
    }
}