package com.example.springdemo.domain;

public class Course {
    private Long id;
    private String name;
    private String teacher;
    private String num;

    public Course() {}

    public Course(Long id, String name, String teacher, String num) {
        this.id = id;
        this.name = name;
        this.teacher = teacher;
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

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }
}
