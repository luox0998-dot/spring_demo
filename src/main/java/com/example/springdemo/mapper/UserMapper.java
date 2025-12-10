package com.example.springdemo.mapper;

import com.example.springdemo.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户 Mapper 接口（MyBatis 映射）
 * 说明：
 * - 使用 XML 方式定义 SQL（见 resources/mapper/UserMapper.xml）
 * - @Mapper 注解让其被 MyBatis/Spring 扫描
 */
@Mapper
public interface UserMapper {

    /**
     * 查询所有用户
     */
    List<User> findAll();


    /**
     * 查询所有用户
     */
    List<User> getUsers(User user);
    /**
     * 新增用户（使用自增主键）
     */
    int insert(User user);

    /**
     * 按主键删除用户
     */
    int deleteById(@Param("id") Long id);
    /**
     * 按用户名精确查询用户
     */
    User findByUsername(User user);
    /**
     * 按id精确修改用户名和邮箱
     */
    int modify(User user);
}

