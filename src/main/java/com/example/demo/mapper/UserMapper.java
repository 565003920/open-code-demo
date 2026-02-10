package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    
    /**
     * 根据用户名查询用户
     */
    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(@Param("username") String username);
    
    /**
     * 检查用户名是否存在
     */
    @Select("SELECT COUNT(*) FROM users WHERE username = #{username}")
    boolean existsByUsername(@Param("username") String username);
    
    /**
     * 自定义查询：根据邮箱模糊查询用户
     */
    @Select("SELECT * FROM users WHERE email LIKE CONCAT('%', #{email}, '%')")
    List<User> findByEmailLike(@Param("email") String email);
    
    /**
     * 自定义查询：查询创建时间在指定时间之后的用户
     */
    @Select("SELECT * FROM users WHERE created_at >= #{createdAt}")
    List<User> findUsersAfterCreatedAt(@Param("createdAt") String createdAt);
    
    /**
     * 统计用户数量
     */
    @Select("SELECT COUNT(*) FROM users")
    Long countAllUsers();
    
    // ========== XML Mapper 方法 ==========
    
    /**
     * 复杂条件查询用户
     */
    List<User> selectUsersByComplexCondition(@Param("username") String username,
                                            @Param("email") String email,
                                            @Param("startDate") LocalDateTime startDate,
                                            @Param("endDate") LocalDateTime endDate);
    
    /**
     * 分页查询用户（带条件）
     */
    IPage<User> selectUsersByPage(IPage<User> page, 
                                 @Param("condition") Map<String, Object> condition);
    
    /**
     * 根据条件统计用户数量
     */
    Long countUsersByCondition(@Param("username") String username,
                              @Param("email") String email);
    
    /**
     * 批量插入用户
     */
    int batchInsert(@Param("list") List<User> userList);
    
    /**
     * 批量更新用户
     */
    int batchUpdate(@Param("list") List<User> userList);
    
    /**
     * 根据ID列表查询用户（保持顺序）
     */
    List<User> selectUsersByIds(@Param("ids") List<Long> ids);
    
    /**
     * 更新用户邮箱（带乐观锁）
     */
    int updateEmailWithVersion(@Param("id") Long id, 
                              @Param("email") String email,
                              @Param("version") Integer version);
    
    /**
     * 查询用户创建时间统计（按天分组）
     */
    List<Map<String, Object>> selectUserCreationStats();
    
    /**
     * 查询热门用户名（按出现次数排序）
     */
    List<Map<String, Object>> selectPopularUsernames();
}