package com.example.springdemo.service;


import com.example.springdemo.domain.Clazz;
import com.example.springdemo.mapper.CallMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学生业务服务层
 */
@Service
public class CallService {
    private final CallMapper callMapper;

    public CallService(CallMapper callMapper) {
        this.callMapper = callMapper;
    }

    /** 查询所有学生（避免与 User 同名） */
    public List<Clazz> listAllCalls() {
        return callMapper.listAll();
    }

    /** 新增学生 */
    public Clazz addCalls(Clazz clazz) {
        callMapper.add(clazz);
        return clazz;
    }

    /** 删除学生（按主键） */
    public boolean removeCall(Long id) {
        return callMapper.removeById(id) > 0;
    }

    /** 条件查询学生（id 精确；name/email 模糊） */
        public List<Clazz> searchCalls(Clazz clazz) {
        return callMapper.search(clazz);
    }

    /** 按 id 修改姓名和邮箱 */
    public int updateCalls(Clazz clazz) {
        return callMapper.update(clazz);
    }
}