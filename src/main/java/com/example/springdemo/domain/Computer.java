package com.example.springdemo.domain;


/**
 * 学生实体类
 * 对应数据库表：students
 */
public class Computer {
    private Long id;
    private String name;
    private String track;
    private String email;
    private String num;

    public Computer() {}

    public Computer(Long id, String name, String track, String email, String num) {
        this.id = id;
        this.name = name;
        this.track = track;
        this.email = email;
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

    public String getTrack() {
        return track;
    }

    public void setTrack(String track) {
        this.track = track;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }
}