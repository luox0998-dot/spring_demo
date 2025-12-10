package com.example.springdemo.controller;

import com.example.springdemo.domain.Course;
import com.example.springdemo.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生接口控制器
 */
@RestController
@RequestMapping("/api/course")
@CrossOrigin(origins = "*")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    /** 查询所有学生 */
    @GetMapping
    public List<Course> listCoursesApi() {
        return courseService.listAllCourses();
    }

    /** 新增学生 */
    @PostMapping("/create")
    public Course createCoursesApi(@RequestBody Course course) {
        return courseService.addCourses(course);
    }

    /** 删除学生：按主键 id（与现有 User 风格保持一致） */
    @RequestMapping("/id")
    public Map<String, Object> deleteCoursesApi(@RequestBody Course course) {
        boolean success = courseService.removeCourses(course.getId());
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", success);
        return resp;
    }

    /** 条件查询（id 精确；name/email 模糊） */
    @PostMapping("/chazhao")
    public List<Course> searchCoursesApi(@RequestBody Course course) {
        return courseService.searchCourses(course);
    }

    /** 修改：按 id 修改姓名和邮箱 */
    @PostMapping("/xiugai")
    public int updateCourseApi(@RequestBody Course course) {
        return courseService.updateCourses(course);
    }
}
