package com.example.demo.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.dto.UserQueryDTO;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/xml-mapper")
@Tag(name = "XML Mapper演示", description = "XML Mapper功能演示")
public class XmlMapperDemoController {

    @Autowired
    private UserService userService;

    /**
     * 复杂条件查询示例
     */
    @PostMapping("/complex-query")
    @Operation(summary = "复杂条件查询", description = "演示XML Mapper的复杂查询功能")
    public Map<String, Object> complexQuery(
            @Parameter(description = "查询条件", required = true)
            @RequestBody UserQueryDTO queryDTO) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            List<User> users = userService.findUsersByComplexCondition(queryDTO);
            
            result.put("success", true);
            result.put("message", "复杂查询完成");
            result.put("data", users);
            result.put("total", users.size());
            result.put("query", queryDTO);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 分页查询示例
     */
    @PostMapping("/page-query")
    public Map<String, Object> pageQuery(@RequestBody UserQueryDTO queryDTO) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            IPage<User> page = userService.findUsersByPage(queryDTO);
            
            result.put("success", true);
            result.put("message", "分页查询完成");
            result.put("data", page.getRecords());
            result.put("total", page.getTotal());
            result.put("pages", page.getPages());
            result.put("current", page.getCurrent());
            result.put("size", page.getSize());
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "分页查询失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 批量操作示例
     */
    @PostMapping("/batch-operations")
    public Map<String, Object> batchOperations() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 批量插入
            List<User> usersToInsert = new ArrayList<>();
            for (int i = 1; i <= 3; i++) {
                User user = new User();
                user.setUsername("batch_xml_" + i);
                user.setEmail("batch_xml_" + i + "@example.com");
                usersToInsert.add(user);
            }
            
            int insertCount = userService.batchInsertUsers(usersToInsert);
            
            // 2. 查询刚插入的用户
            List<Long> ids = new ArrayList<>();
            for (User user : usersToInsert) {
                if (user.getId() != null) {
                    ids.add(user.getId());
                }
            }
            
            List<User> insertedUsers = userService.findUsersByIds(ids);
            
            // 3. 批量更新
            for (User user : insertedUsers) {
                user.setEmail("updated_" + user.getEmail());
            }
            
            int updateCount = userService.batchUpdateUsers(insertedUsers);
            
            // 4. 条件统计
            Long count = userService.countUsersByCondition("batch_xml_", null);
            
            result.put("success", true);
            result.put("message", "批量操作完成");
            result.put("insertCount", insertCount);
            result.put("updateCount", updateCount);
            result.put("userCount", count);
            result.put("insertedUsers", insertedUsers);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "批量操作失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 统计查询示例
     */
    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 用户创建时间统计
            List<Map<String, Object>> creationStats = userService.getUserCreationStats();
            
            // 2. 热门用户名统计
            List<Map<String, Object>> popularUsernames = userService.getPopularUsernames();
            
            // 3. 总用户数
            long totalUsers = userService.countUsers();
            
            result.put("success", true);
            result.put("message", "统计查询完成");
            result.put("creationStats", creationStats);
            result.put("popularUsernames", popularUsernames);
            result.put("totalUsers", totalUsers);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "统计查询失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 带缓存的查询示例
     */
    @PostMapping("/cached-query")
    public Map<String, Object> cachedQuery(@RequestBody UserQueryDTO queryDTO) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            long startTime = System.currentTimeMillis();
            
            // 第一次查询（会查数据库并缓存）
            List<User> users1 = userService.findUsersWithCache(queryDTO);
            long time1 = System.currentTimeMillis() - startTime;
            
            // 第二次查询（应该从缓存获取）
            startTime = System.currentTimeMillis();
            List<User> users2 = userService.findUsersWithCache(queryDTO);
            long time2 = System.currentTimeMillis() - startTime;
            
            result.put("success", true);
            result.put("message", "缓存查询完成");
            result.put("data", users1);
            result.put("firstQueryTime", time1 + "ms");
            result.put("secondQueryTime", time2 + "ms");
            result.put("cacheHit", time2 < time1);
            result.put("performanceImprovement", 
                    String.format("%.2f%%", (time1 - time2) * 100.0 / time1));
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "缓存查询失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 动态SQL示例
     */
    @GetMapping("/dynamic-sql")
    public Map<String, Object> dynamicSqlDemo() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 测试不同的查询条件组合
            
            // 1. 只按用户名查询
            UserQueryDTO query1 = new UserQueryDTO();
            query1.setUsername("test");
            List<User> result1 = userService.findUsersByComplexCondition(query1);
            
            // 2. 只按邮箱查询
            UserQueryDTO query2 = new UserQueryDTO();
            query2.setEmail("example");
            List<User> result2 = userService.findUsersByComplexCondition(query2);
            
            // 3. 按时间范围查询
            UserQueryDTO query3 = new UserQueryDTO();
            query3.setStartDate(LocalDateTime.now().minusDays(7));
            query3.setEndDate(LocalDateTime.now());
            List<User> result3 = userService.findUsersByComplexCondition(query3);
            
            // 4. 组合条件查询
            UserQueryDTO query4 = new UserQueryDTO("test", "example");
            query4.setStartDate(LocalDateTime.now().minusDays(30));
            List<User> result4 = userService.findUsersByComplexCondition(query4);
            
            result.put("success", true);
            result.put("message", "动态SQL演示完成");
            result.put("query1_result", result1.size());
            result.put("query2_result", result2.size());
            result.put("query3_result", result3.size());
            result.put("query4_result", result4.size());
            result.put("demonstrates", "展示了MyBatis动态SQL根据条件生成不同SQL语句的能力");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "动态SQL演示失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 清理测试数据
     */
    @DeleteMapping("/cleanup")
    public Map<String, Object> cleanup() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 这里可以添加清理逻辑
            // 在实际项目中，可能需要根据业务逻辑清理测试数据
            
            result.put("success", true);
            result.put("message", "XML Mapper测试数据清理完成（注：实际清理逻辑需要根据业务实现）");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "清理失败: " + e.getMessage());
        }
        
        return result;
    }
}