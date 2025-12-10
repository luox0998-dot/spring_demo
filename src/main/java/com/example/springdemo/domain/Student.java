package com.example.springdemo.domain;

/**
 * 学生实体类
 * 对应数据库表：students
 */
public class Student {
    private Long id;
    private String name;
    private String email;
    private String call;
    private String num;

    public Student() {}

    public Student(Long id, String name, String email,String call,String num) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.call = call;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public String getCall() {return call;}
    public void setCall(String call) {this.call = call;}

    public String getNum() {return num;}

    public void setNum(String num) {this.num = num;}
}