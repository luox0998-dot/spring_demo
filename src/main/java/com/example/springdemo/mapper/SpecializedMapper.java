package com.example.springdemo.mapper;

import com.example.springdemo.domain.Specialized;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户 Mapper 接口（MyBatis 映射）
 * 说明：
 * - 使用 XML 方式定义 SQL（见 resources/mapper/SpecializedMapper.xml）
 * - @Mapper 注解让其被 MyBatis/Spring 扫描
 */
@Mapper
public interface SpecializedMapper {

    /**
     * 查询所有用户
     */
    List<Specialized> findAll();


    /**
     * 查询所有用户
     */
    List<Specialized> getSpecializeds(Specialized specialized);
    /**
     * 新增用户（使用自增主键）
     */
    int insert(Specialized specialized);

    /**
     * 按主键删除用户
     */
    int deleteById(@Param("id") Long id);
    /**
     * 按用户名精确查询用户
     */
    Specialized findBySpecializedname(Specialized specialized);
    /**
     * 按id精确修改用户名和邮箱
     */
    int modify(Specialized specialized);
}

