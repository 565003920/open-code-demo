package com.example.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.dto.UserQueryDTO;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RedisService redisService;

    private static final String USER_CACHE_PREFIX = "user:";
    private static final String USER_LIST_CACHE_KEY = "users:list";
    private static final long CACHE_EXPIRE_HOURS = 24;

    /**
     * 创建用户（MyBatis Plus操作）
     */
    @Transactional
    public User createUser(User user) {
        // 检查用户名是否已存在
        if (existsByUsername(user.getUsername())) {
            throw new RuntimeException("用户名已存在");
        }
        
        // 插入用户（创建时间会自动填充）
        int result = userMapper.insert(user);
        if (result <= 0) {
            throw new RuntimeException("创建用户失败");
        }
        
        // 清除用户列表缓存
        redisService.delete(USER_LIST_CACHE_KEY);
        
        return user;
    }

    /**
     * 获取用户（先查Redis缓存，再查MySQL）
     */
    public User getUserById(Long id) {
        String cacheKey = USER_CACHE_PREFIX + id;
        
        // 先从Redis获取
        Object cachedUser = redisService.get(cacheKey);
        if (cachedUser != null) {
            return (User) cachedUser;
        }
        
        // Redis中没有，从MySQL获取
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        // 存入Redis缓存
        redisService.setWithExpire(cacheKey, user, CACHE_EXPIRE_HOURS, TimeUnit.HOURS);
        
        return user;
    }

    /**
     * 获取所有用户（使用缓存）
     */
    public List<User> getAllUsers() {
        // 先从Redis获取
        Object cachedList = redisService.get(USER_LIST_CACHE_KEY);
        if (cachedList != null) {
            return (List<User>) cachedList;
        }
        
        // Redis中没有，从MySQL获取
        List<User> users = userMapper.selectList(null);
        
        // 存入Redis缓存
        redisService.setWithExpire(USER_LIST_CACHE_KEY, users, CACHE_EXPIRE_HOURS, TimeUnit.HOURS);
        
        return users;
    }

    /**
     * 分页查询用户
     */
    public IPage<User> getUsersByPage(int pageNum, int pageSize) {
        Page<User> page = new Page<>(pageNum, pageSize);
        return userMapper.selectPage(page, null);
    }

    /**
     * 更新用户（更新MySQL并清除Redis缓存）
     */
    @Transactional
    public User updateUser(Long id, User userDetails) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        // 更新用户信息
        if (userDetails.getUsername() != null) {
            user.setUsername(userDetails.getUsername());
        }
        if (userDetails.getEmail() != null) {
            user.setEmail(userDetails.getEmail());
        }
        
        int result = userMapper.updateById(user);
        if (result <= 0) {
            throw new RuntimeException("更新用户失败");
        }
        
        // 清除相关缓存
        String cacheKey = USER_CACHE_PREFIX + id;
        redisService.delete(cacheKey);
        redisService.delete(USER_LIST_CACHE_KEY);
        
        return user;
    }

    /**
     * 删除用户（删除MySQL数据并清除Redis缓存）
     */
    @Transactional
    public boolean deleteUser(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        int result = userMapper.deleteById(id);
        if (result <= 0) {
            return false;
        }
        
        // 清除相关缓存
        String cacheKey = USER_CACHE_PREFIX + id;
        redisService.delete(cacheKey);
        redisService.delete(USER_LIST_CACHE_KEY);
        
        return true;
    }

    /**
     * 根据用户名查找用户（MyBatis Plus操作）
     */
    public User findByUsername(String username) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        return userMapper.selectOne(queryWrapper);
    }

    /**
     * 检查用户名是否存在（MyBatis Plus操作）
     */
    public boolean existsByUsername(String username) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        return userMapper.selectCount(queryWrapper) > 0;
    }

    /**
     * 根据邮箱模糊查询用户
     */
    public List<User> findByEmailLike(String email) {
        return userMapper.findByEmailLike(email);
    }

    /**
     * 统计用户数量（MyBatis Plus操作）
     */
    public long countUsers() {
        return userMapper.selectCount(null);
    }

    /**
     * 使用QueryWrapper进行复杂查询
     */
    public List<User> findUsersByCondition(String username, String email) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        
        if (username != null && !username.isEmpty()) {
            queryWrapper.like("username", username);
        }
        
        if (email != null && !email.isEmpty()) {
            queryWrapper.like("email", email);
        }
        
        queryWrapper.orderByDesc("created_at");
        
        return userMapper.selectList(queryWrapper);
    }

    // ========== XML Mapper 方法 ==========
    
    /**
     * 复杂条件查询用户（使用XML Mapper）
     */
    public List<User> findUsersByComplexCondition(UserQueryDTO queryDTO) {
        return userMapper.selectUsersByComplexCondition(
                queryDTO.getUsername(),
                queryDTO.getEmail(),
                queryDTO.getStartDate(),
                queryDTO.getEndDate()
        );
    }
    
    /**
     * 分页查询用户（使用XML Mapper）
     */
    public IPage<User> findUsersByPage(UserQueryDTO queryDTO) {
        Page<User> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
        Map<String, Object> condition = queryDTO.toConditionMap();
        return userMapper.selectUsersByPage(page, condition);
    }
    
    /**
     * 根据条件统计用户数量（使用XML Mapper）
     */
    public Long countUsersByCondition(String username, String email) {
        return userMapper.countUsersByCondition(username, email);
    }
    
    /**
     * 批量插入用户（使用XML Mapper）
     */
    @Transactional
    public int batchInsertUsers(List<User> userList) {
        if (userList == null || userList.isEmpty()) {
            return 0;
        }
        
        int result = userMapper.batchInsert(userList);
        
        // 清除缓存
        redisService.delete(USER_LIST_CACHE_KEY);
        
        return result;
    }
    
    /**
     * 批量更新用户（使用XML Mapper）
     */
    @Transactional
    public int batchUpdateUsers(List<User> userList) {
        if (userList == null || userList.isEmpty()) {
            return 0;
        }
        
        int result = userMapper.batchUpdate(userList);
        
        // 清除相关缓存
        for (User user : userList) {
            String cacheKey = USER_CACHE_PREFIX + user.getId();
            redisService.delete(cacheKey);
        }
        redisService.delete(USER_LIST_CACHE_KEY);
        
        return result;
    }
    
    /**
     * 根据ID列表查询用户（保持顺序，使用XML Mapper）
     */
    public List<User> findUsersByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        return userMapper.selectUsersByIds(ids);
    }
    
    /**
     * 更新用户邮箱（带乐观锁，使用XML Mapper）
     */
    @Transactional
    public boolean updateEmailWithVersion(Long id, String email, Integer version) {
        int result = userMapper.updateEmailWithVersion(id, email, version);
        
        if (result > 0) {
            // 清除缓存
            String cacheKey = USER_CACHE_PREFIX + id;
            redisService.delete(cacheKey);
            redisService.delete(USER_LIST_CACHE_KEY);
            return true;
        }
        
        return false;
    }
    
    /**
     * 查询用户创建时间统计（使用XML Mapper）
     */
    public List<Map<String, Object>> getUserCreationStats() {
        return userMapper.selectUserCreationStats();
    }
    
    /**
     * 查询热门用户名（使用XML Mapper）
     */
    public List<Map<String, Object>> getPopularUsernames() {
        return userMapper.selectPopularUsernames();
    }
    
    /**
     * 综合查询示例：结合XML Mapper和缓存
     */
    public List<User> findUsersWithCache(UserQueryDTO queryDTO) {
        String cacheKey = "users:query:" + queryDTO.hashCode();
        
        // 先从Redis获取
        Object cachedUsers = redisService.get(cacheKey);
        if (cachedUsers != null) {
            return (List<User>) cachedUsers;
        }
        
        // Redis中没有，从数据库查询
        List<User> users = findUsersByComplexCondition(queryDTO);
        
        // 存入Redis缓存（5分钟过期）
        redisService.setWithExpire(cacheKey, users, 5, TimeUnit.MINUTES);
        
        return users;
    }

    /**
     * Redis操作示例：用户登录次数统计
     */
    public Long incrementLoginCount(String username) {
        String key = "login:count:" + username;
        return redisService.increment(key, 1);
    }

    /**
     * Redis操作示例：获取用户登录次数
     */
    public Long getLoginCount(String username) {
        String key = "login:count:" + username;
        Object count = redisService.get(key);
        return count != null ? Long.parseLong(count.toString()) : 0L;
    }

    /**
     * Redis操作示例：存储用户会话信息
     */
    public void setUserSession(String sessionId, User user) {
        String key = "session:" + sessionId;
        redisService.setWithExpire(key, user, 2, TimeUnit.HOURS);
    }

    /**
     * Redis操作示例：获取用户会话信息
     */
    public User getUserSession(String sessionId) {
        String key = "session:" + sessionId;
        Object session = redisService.get(key);
        return session != null ? (User) session : null;
    }

    /**
     * Redis操作示例：删除用户会话
     */
    public void deleteUserSession(String sessionId) {
        String key = "session:" + sessionId;
        redisService.delete(key);
    }
}