package com.example.springdemo.domain;

/**
 * 用户实体类（示例）
 * 说明：
 * - 对应数据库中的 users 表
 * - 字段命名采用驼峰，MyBatis 配置了下划线到驼峰的自动转换
 */
public class Specialized {
    // 主键 ID
    private Long id;
    // 用户名
    private String name;
    // 邮箱
    private String num;

    public Specialized() {}

    public Specialized(Long id, String name, String num) {
        this.id = id;
        this.name = name;
        this.num = num;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }
}

