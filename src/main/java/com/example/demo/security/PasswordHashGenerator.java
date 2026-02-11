package com.example.demo.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * 密码哈希生成工具
 * 用于生成 BCrypt 加密的密码，用于数据库初始化
 */
public class PasswordHashGenerator {

    public static void main(String[] args) {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        // 生成测试用户的密码哈希
        String[][] users = {
                {"admin", "admin123", "ADMIN"},
                {"user1", "user123", "USER"},
                {"user2", "user123", "USER"},
                {"test", "user123", "USER"}
        };

        System.out.println("========================================");
        System.out.println("Password Hash Generator");
        System.out.println("========================================");
        System.out.println();

        System.out.println("SQL INSERT Statements:");
        System.out.println("-- Use these values in init-database.sql");
        System.out.println();

        for (String[] user : users) {
            String username = user[0];
            String password = user[1];
            String role = user[2];

            String hashedPassword = passwordEncoder.encode(password);

            // 验证哈希是否正确
            boolean isValid = passwordEncoder.matches(password, hashedPassword);

            System.out.println("-- User: " + username);
            System.out.println("-- Password: " + password);
            System.out.println("-- Role: " + role);
            System.out.println("-- Hash Valid: " + isValid);
            System.out.println("INSERT INTO users (username, password, email, role) VALUES");
            System.out.println("('" + username + "', '" + hashedPassword + "', '" + username + "@example.com', '" + role + "');");
            System.out.println();
        }

        System.out.println("========================================");
        System.out.println("Copy the INSERT statements above to init-database.sql");
        System.out.println("========================================");
    }
}
