package com.example.springdemo.service;


import com.example.springdemo.domain.Computer;
import com.example.springdemo.mapper.ComputerMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 学生业务服务层
 */
@Service
public class ComputerService {
    private final ComputerMapper computerMapper;

    public ComputerService(ComputerMapper computerMapper) {
        this.computerMapper = computerMapper;
    }

    /** 查询所有学生（避免与 User 同名） */
    public List<Computer> listAllComputers() {
        return computerMapper.listAll();
    }

    /** 新增学生 */
    public Computer addComputers(Computer computer) {
        computerMapper.add(computer);
        return computer;
    }

    /** 删除学生（按主键） */
    public boolean removeComputers(Long id) {
        return computerMapper.removeById(id) > 0;
    }

    /** 条件查询学生（id 精确；name/email 模糊） */
    public List<Computer> searchComputers(Computer computer) {
        return computerMapper.search(computer);
    }

    /** 按 id 修改姓名和邮箱 */
    public int updateComputers(Computer computer) {
        return computerMapper.update(computer);
    }
}
