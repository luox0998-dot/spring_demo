package com.example.springdemo.domain;

public class Clazz {
    private Long id;
    private String callname;
    private String college;
    public Clazz() {}

    public Clazz(Long id, String callname, String college) {
        this.id = id;
        this.callname = callname;
        this.college = college;
    }

    public String getCallname() {
        return callname;
    }

    public void setCallname(String callname) {
        this.callname = callname;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
