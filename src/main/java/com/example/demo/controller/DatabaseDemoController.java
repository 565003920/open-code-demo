package com.example.demo.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.RedisService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/demo")
public class DatabaseDemoController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private RedisService redisService;

    /**
     * MyBatis Plus基本操作示例
     */
    @GetMapping("/mybatis/basic")
    @Operation(summary = "MyBatis Plus基本操作", description = "演示MyBatis Plus的CRUD操作")
    public Map<String, Object> mybatisBasicOperations() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 插入数据（使用MyBatis Plus）
            User newUser = new User();
            newUser.setUsername("mybatis_test");
            newUser.setEmail("mybatis@example.com");
            
            int insertResult = userMapper.insert(newUser);
            Long newUserId = newUser.getId();
            
            // 2. 查询单条数据
            User user = userMapper.selectById(newUserId);
            
            // 3. 更新数据
            if (user != null) {
                user.setEmail("updated@example.com");
                int updateResult = userMapper.updateById(user);
                result.put("updated", updateResult > 0);
            }
            
            // 4. 查询列表数据
            List<User> userList = userMapper.selectList(null);
            
            // 5. 使用QueryWrapper进行条件查询
            QueryWrapper<User> queryWrapper = new QueryWrapper<>();
            queryWrapper.like("username", "test");
            List<User> testUsers = userMapper.selectList(queryWrapper);
            
            // 6. 统计数量
            Long userCount = userMapper.selectCount(null);
            
            // 7. 删除数据
            int deleteResult = userMapper.deleteById(newUserId);
            
            result.put("success", true);
            result.put("message", "MyBatis Plus基本操作完成");
            result.put("insertResult", insertResult);
            result.put("newUserId", newUserId);
            result.put("user", user);
            result.put("userListSize", userList.size());
            result.put("testUsersCount", testUsers.size());
            result.put("userCount", userCount);
            result.put("deleteResult", deleteResult);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "MyBatis Plus操作失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * MyBatis Plus高级功能示例
     */
    @GetMapping("/mybatis/advanced")
    @Operation(summary = "MyBatis Plus高级操作", description = "演示MyBatis Plus的高级功能")
    public Map<String, Object> mybatisAdvancedOperations() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 批量插入
            for (int i = 1; i <= 5; i++) {
                User user = new User();
                user.setUsername("batch_user_" + i);
                user.setEmail("batch" + i + "@example.com");

                userMapper.insert(user);
            }
            
            // 2. 使用自定义Mapper方法
            User userByUsername = userMapper.findByUsername("batch_user_1");
            boolean exists = userMapper.existsByUsername("batch_user_2");
            List<User> emailUsers = userMapper.findByEmailLike("example");
            Long totalCount = userMapper.countAllUsers();
            
            // 3. 复杂查询示例
            QueryWrapper<User> complexQuery = new QueryWrapper<>();
            complexQuery.like("username", "batch")
                       .orderByDesc("created_at")
                       .last("LIMIT 3");
            List<User> topUsers = userMapper.selectList(complexQuery);
            
            // 4. 清理测试数据
            QueryWrapper<User> deleteQuery = new QueryWrapper<>();
            deleteQuery.like("username", "batch_user_");
            int deletedCount = userMapper.delete(deleteQuery);
            
            result.put("success", true);
            result.put("message", "MyBatis Plus高级操作完成");
            result.put("userByUsername", userByUsername != null ? userByUsername.getUsername() : null);
            result.put("usernameExists", exists);
            result.put("emailUsersCount", emailUsers.size());
            result.put("totalCount", totalCount);
            result.put("topUsersCount", topUsers.size());
            result.put("deletedCount", deletedCount);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "MyBatis Plus高级操作失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * Redis基本操作示例
     */
    @GetMapping("/redis/basic")
    @Operation(summary = "Redis基本操作", description = "演示Redis的基本数据类型操作")
    public Map<String, Object> redisBasicOperations() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 设置字符串值
            redisTemplate.opsForValue().set("demo:string", "Hello Redis!");
            
            // 2. 获取字符串值
            String stringValue = (String) redisTemplate.opsForValue().get("demo:string");
            
            // 3. 设置带过期时间的值
            redisTemplate.opsForValue().set("demo:expiring", "This will expire", 60, TimeUnit.SECONDS);
            
            // 4. 哈希操作
            redisTemplate.opsForHash().put("demo:hash", "field1", "value1");
            redisTemplate.opsForHash().put("demo:hash", "field2", "value2");
            
            // 5. 获取哈希值
            Object hashValue = redisTemplate.opsForHash().get("demo:hash", "field1");
            
            // 6. 列表操作
            redisTemplate.opsForList().rightPush("demo:list", "item1");
            redisTemplate.opsForList().rightPush("demo:list", "item2");
            
            // 7. 获取列表
            List<Object> listItems = redisTemplate.opsForList().range("demo:list", 0, -1);
            
            // 8. 集合操作
            redisTemplate.opsForSet().add("demo:set", "member1", "member2", "member3");
            
            // 9. 检查key是否存在
            Boolean hasKey = redisTemplate.hasKey("demo:string");
            
            // 10. 删除key
            redisTemplate.delete("demo:string");
            
            result.put("success", true);
            result.put("message", "Redis基本操作完成");
            result.put("stringValue", stringValue);
            result.put("hashValue", hashValue);
            result.put("listItems", listItems);
            result.put("hasKey", hasKey);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "Redis操作失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * Redis服务类操作示例
     */
    @GetMapping("/redis/service")
    public Map<String, Object> redisServiceOperations() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 设置缓存
            redisService.set("service:demo", "RedisService demo value");
            
            // 2. 设置带过期时间的缓存
            redisService.setWithExpire("service:expiring", "Will expire in 30 seconds", 30, TimeUnit.SECONDS);
            
            // 3. 获取缓存
            Object cachedValue = redisService.get("service:demo");
            
            // 4. 检查key是否存在
            Boolean exists = redisService.hasKey("service:demo");
            
            // 5. 获取过期时间
            Long expireTime = redisService.getExpire("service:expiring", TimeUnit.SECONDS);
            
            // 6. 递增操作
            redisService.set("service:counter", "0");
            Long incremented = redisService.increment("service:counter", 5);
            
            // 7. 哈希操作
            redisService.hSet("service:user:1", "name", "John Doe");
            redisService.hSet("service:user:1", "email", "john@example.com");
            
            // 8. 获取哈希值
            Object userName = redisService.hGet("service:user:1", "name");
            
            // 9. 删除key
            redisService.delete("service:demo");
            
            result.put("success", true);
            result.put("message", "RedisService操作完成");
            result.put("cachedValue", cachedValue);
            result.put("exists", exists);
            result.put("expireTime", expireTime);
            result.put("incremented", incremented);
            result.put("userName", userName);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "RedisService操作失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 事务示例：MySQL事务
     */
    @PostMapping("/mysql/transaction")
    public Map<String, Object> mysqlTransaction() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 开始事务（Spring的@Transactional注解通常用在Service层）
            // 这里演示手动事务管理
            jdbcTemplate.execute("START TRANSACTION");
            
            // 执行多个操作
            jdbcTemplate.update("INSERT INTO demo_table (name, value) VALUES (?, ?)", 
                    "transaction1", "value1");
            jdbcTemplate.update("INSERT INTO demo_table (name, value) VALUES (?, ?)", 
                    "transaction2", "value2");
            
            // 提交事务
            jdbcTemplate.execute("COMMIT");
            
            result.put("success", true);
            result.put("message", "MySQL事务执行成功");
            
        } catch (Exception e) {
            // 回滚事务
            jdbcTemplate.execute("ROLLBACK");
            result.put("success", false);
            result.put("message", "MySQL事务执行失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 性能对比：有缓存 vs 无缓存
     */
    @GetMapping("/performance")
    public Map<String, Object> performanceComparison() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 无缓存的查询（模拟）
            long startTime = System.currentTimeMillis();
            Thread.sleep(100); // 模拟数据库查询耗时
            long dbQueryTime = System.currentTimeMillis() - startTime;
            
            // 有缓存的查询
            startTime = System.currentTimeMillis();
            Object cached = redisService.get("performance:demo");
            if (cached == null) {
                Thread.sleep(100); // 模拟数据库查询
                redisService.set("performance:demo", "cached data");
            }
            long cacheQueryTime = System.currentTimeMillis() - startTime;
            
            result.put("success", true);
            result.put("message", "性能对比完成");
            result.put("databaseQueryTime", dbQueryTime + "ms");
            result.put("cacheQueryTime", cacheQueryTime + "ms");
            result.put("improvement", ((dbQueryTime - cacheQueryTime) * 100.0 / dbQueryTime) + "%");
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "性能测试失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 清理测试数据
     */
    @DeleteMapping("/cleanup")
    public Map<String, Object> cleanupTestData() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 清理MySQL测试数据
            jdbcTemplate.update("DELETE FROM demo_table");
            
            // 清理MyBatis Plus测试数据
            QueryWrapper<User> deleteWrapper = new QueryWrapper<>();
            deleteWrapper.like("username", "mybatis_test")
                        .or()
                        .like("username", "batch_user_");
            int deletedUsers = userMapper.delete(deleteWrapper);
            
            // 清理Redis测试数据
            String[] keysToDelete = {
                "demo:string", "demo:expiring", "demo:hash", "demo:list", "demo:set",
                "service:demo", "service:expiring", "service:counter", "service:user:1",
                "performance:demo", "user:*", "users:list"
            };
            
            for (String key : keysToDelete) {
                redisTemplate.delete(key);
            }
            
            result.put("success", true);
            result.put("message", "测试数据清理完成");
            result.put("deletedUsers", deletedUsers);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "清理失败: " + e.getMessage());
        }
        
        return result;
    }
}