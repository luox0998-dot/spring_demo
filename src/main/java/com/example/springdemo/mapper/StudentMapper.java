package com.example.springdemo.mapper;

import com.example.springdemo.domain.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 学生 Mapper 接口（MyBatis 映射）
 */
@Mapper
public interface StudentMapper {

    /** 查询所有学生（避免与 User 同名） */
    List<Student> listAll();

    /** 条件查询学生（id 精确；name/email 模糊） */
    List<Student> search(Student student);

    /** 新增学生 */
    int add(Student student);

    /** 按主键删除学生 */
    int removeById(@Param("id") Long id);

    /** 按姓名/邮箱精确查询学生（可传入部分字段） */
    Student getByName(Student student);

    /** 按id修改姓名和邮箱 */
    int update(Student student);
}