package com.example.springdemo.controller;

import com.example.springdemo.domain.Student;
import com.example.springdemo.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生接口控制器
 */
@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /** 查询所有学生 */
    @GetMapping
    public List<Student> listStudentsApi() {
        return studentService.listAllStudents();
    }

    /** 新增学生 */
    @PostMapping("/create")
    public Student createStudentApi(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    /** 删除学生：按主键 id（与现有 User 风格保持一致） */
    @RequestMapping("/id")
    public Map<String, Object> deleteStudentApi(@RequestBody Student student) {
        boolean success = studentService.removeStudent(student.getId());
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", success);
        return resp;
    }

    /** 条件查询（id 精确；name/email 模糊） */
    @PostMapping("/chazhao")
    public List<Student> searchStudentsApi(@RequestBody Student student) {
        return studentService.searchStudents(student);
    }

    /** 修改：按 id 修改姓名和邮箱 */
    @PostMapping("/xiugai")
    public int updateStudentApi(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }
}