-- Spring Boot MySQL & Redis Demo 数据库初始化脚本
-- 创建数据库和用户表

-- 1. 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS demo_db 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- 2. 使用数据库
USE demo_db;

-- 3. 创建用户表（Spring Data JPA会自动创建，这里提供手动创建的SQL）
CREATE TABLE IF NOT EXISTS users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    role VARCHAR(50) DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. 创建演示表（用于演示基本操作）
CREATE TABLE IF NOT EXISTS demo_table (
    id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    value VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    INDEX idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. 插入测试数据（可选）
-- 密码使用 BCrypt 加密（运行 com.example.demo.security.PasswordHashGenerator 生成）
-- admin123
-- user123
INSERT INTO users (username, password, email, role) VALUES
('admin', '$2a$10$RBlST7I1.AI97opCctvy3OUry8b9zBCKjxM0G/psLV/n/OcC595hu', 'admin@example.com', 'ADMIN'),
('user1', '$2a$10$0qMqNF/N/nHPghwkmpEFSe3/EWqJqJ2FElDy9AqeNG7HqtEQZkgfW', 'user1@example.com', 'USER'),
('user2', '$2a$10$.rS/QxXrNKpptSp8RvevwukQEIGeVsU5FiDBgKAdM0CU3YajTfEQW', 'user2@example.com', 'USER'),
('test', '$2a$10$mLVI1xG9/U77DT.Nhj3QEeNk/Jf/ISXgAT/DYliIfwsKOKAf6bHGK', 'test@example.com', 'USER');

INSERT INTO demo_table (name, value) VALUES
('demo1', '测试数据1'),
('demo2', '测试数据2'),
('demo3', '测试数据3');

-- 6. 查看表结构
SHOW TABLES;

DESCRIBE users;
DESCRIBE demo_table;

-- 7. 查看插入的数据
SELECT '用户表数据:' AS '';
SELECT * FROM users;

SELECT '演示表数据:' AS '';
SELECT * FROM demo_table;

-- 8. 创建数据库用户（可选，用于生产环境）
-- CREATE USER 'demo_user'@'localhost' IDENTIFIED BY 'your_password';
-- GRANT ALL PRIVILEGES ON demo_db.* TO 'demo_user'@'localhost';
-- FLUSH PRIVILEGES;

-- 9. 查看数据库信息
SELECT 
    DATABASE() AS '当前数据库',
    VERSION() AS 'MySQL版本',
    @@character_set_database AS '数据库字符集',
    @@collation_database AS '数据库排序规则';