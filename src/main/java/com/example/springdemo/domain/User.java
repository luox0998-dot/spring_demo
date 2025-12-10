package com.example.springdemo.domain;

/**
 * 用户实体类（示例）
 * 说明：
 * - 对应数据库中的 users 表
 * - 字段命名采用驼峰，MyBatis 配置了下划线到驼峰的自动转换
 */
public class User {
    // 主键 ID
    private Long id;
    // 用户名
    private String username;
    // 邮箱
    private String email;

    public User() {}

    public User(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

