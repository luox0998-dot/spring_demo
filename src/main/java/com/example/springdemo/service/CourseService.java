package com.example.springdemo.service;


import com.example.springdemo.domain.Course;
import com.example.springdemo.mapper.CourseMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学生业务服务层
 */
@Service
public class CourseService {
    private final CourseMapper courseMapper;

    public CourseService(CourseMapper courseMapper) {
        this.courseMapper = courseMapper;
    }

    /** 查询所有学生（避免与 User 同名） */
    public List<Course> listAllCourses() {
        return courseMapper.listAll();
    }

    /** 新增学生 */
    public Course addCourses(Course course) {
        courseMapper.add(course);
        return course;
    }

    /** 删除学生（按主键） */
    public boolean removeCourses(Long id) {
        return courseMapper.removeById(id) > 0;
    }

    /** 条件查询学生（id 精确；name/email 模糊） */
    public List<Course> searchCourses(Course course) {
        return courseMapper.search(course);
    }

    /** 按 id 修改姓名和邮箱 */
    public int updateCourses(Course course) {
        return courseMapper.update(course);
    }
}
