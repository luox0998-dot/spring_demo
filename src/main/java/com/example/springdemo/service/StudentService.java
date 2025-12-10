package com.example.springdemo.service;

import com.example.springdemo.domain.Student;
import com.example.springdemo.mapper.StudentMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学生业务服务层
 */
@Service
public class StudentService {
    private final StudentMapper studentMapper;

    public StudentService(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    /** 查询所有学生（避免与 User 同名） */
    public List<Student> listAllStudents() {
        return studentMapper.listAll();
    }

    /** 新增学生 */
    public Student addStudent(Student student) {
        studentMapper.add(student);
        return student;
    }

    /** 删除学生（按主键） */
    public boolean removeStudent(Long id) {
        return studentMapper.removeById(id) > 0;
    }

    /** 条件查询学生（id 精确；name/email 模糊） */
    public List<Student> searchStudents(Student student) {
        return studentMapper.search(student);
    }

    /** 按 id 修改姓名和邮箱 */
    public int updateStudent(Student student) {
        return studentMapper.update(student);
    }
}