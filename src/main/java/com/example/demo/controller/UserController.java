package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 创建用户
     */
    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try {
            User createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(createSuccessResponse("用户创建成功", createdUser));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }

    /**
     * 获取用户详情
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        try {
            User user = userService.getUserById(id);
            return ResponseEntity.ok(createSuccessResponse("获取用户成功", user));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(createErrorResponse(e.getMessage()));
        }
    }

    /**
     * 获取所有用户
     */
    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        List<User> users = userService.getAllUsers();
        Map<String, Object> data = new HashMap<>();
        data.put("users", users);
        data.put("total", users.size());
        return ResponseEntity.ok(createSuccessResponse("获取用户列表成功", data));
    }

    /**
     * 更新用户
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        try {
            User updatedUser = userService.updateUser(id, userDetails);
            return ResponseEntity.ok(createSuccessResponse("用户更新成功", updatedUser));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(createErrorResponse(e.getMessage()));
        }
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok(createSuccessResponse("用户删除成功", null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(createErrorResponse(e.getMessage()));
        }
    }

    /**
     * 用户登录（演示Redis计数器）
     */
    @PostMapping("/{username}/login")
    public ResponseEntity<?> userLogin(@PathVariable String username) {
        try {
            User user = userService.findByUsername(username);
            if (user == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(createErrorResponse("用户不存在"));
            }

            // 增加登录次数
            Long loginCount = userService.incrementLoginCount(username);
            
            // 创建会话
            String sessionId = UUID.randomUUID().toString();
            userService.setUserSession(sessionId, user);
            
            Map<String, Object> data = new HashMap<>();
            data.put("user", user);
            data.put("sessionId", sessionId);
            data.put("loginCount", loginCount);
            
            return ResponseEntity.ok(createSuccessResponse("登录成功", data));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }

    /**
     * 获取用户登录统计
     */
    @GetMapping("/{username}/login-stats")
    public ResponseEntity<?> getLoginStats(@PathVariable String username) {
        Long loginCount = userService.getLoginCount(username);
        
        Map<String, Object> data = new HashMap<>();
        data.put("username", username);
        data.put("loginCount", loginCount);
        
        return ResponseEntity.ok(createSuccessResponse("获取登录统计成功", data));
    }

    /**
     * 验证会话
     */
    @GetMapping("/session/{sessionId}")
    public ResponseEntity<?> validateSession(@PathVariable String sessionId) {
        User user = userService.getUserSession(sessionId);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(createErrorResponse("会话无效或已过期"));
        }
        
        return ResponseEntity.ok(createSuccessResponse("会话有效", user));
    }

    /**
     * 用户登出
     */
    @PostMapping("/session/{sessionId}/logout")
    public ResponseEntity<?> logout(@PathVariable String sessionId) {
        userService.deleteUserSession(sessionId);
        return ResponseEntity.ok(createSuccessResponse("登出成功", null));
    }

    /**
     * 用户统计信息
     */
    @GetMapping("/stats")
    public ResponseEntity<?> getUserStats() {
        long totalUsers = userService.countUsers();
        
        Map<String, Object> data = new HashMap<>();
        data.put("totalUsers", totalUsers);
        data.put("database", "MySQL");
        data.put("cache", "Redis");
        
        return ResponseEntity.ok(createSuccessResponse("获取用户统计成功", data));
    }

    /**
     * 创建成功响应
     */
    private Map<String, Object> createSuccessResponse(String message, Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", message);
        response.put("data", data);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    /**
     * 创建错误响应
     */
    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }
}