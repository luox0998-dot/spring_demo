package com.example.springdemo.controller;

import com.example.springdemo.domain.Computer;
import com.example.springdemo.service.ComputerService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生接口控制器
 */
@RestController
@RequestMapping("/api/computer")
@CrossOrigin(origins = "*")
public class ComputerController {

    private final ComputerService computerService;

    public ComputerController(ComputerService computerService) {
        this.computerService = computerService;
    }

    /** 查询所有学生 */
    @GetMapping
    public List<Computer> listComputersApi() {
        return computerService.listAllComputers();
    }

    /** 新增学生 */
    @PostMapping("/create")
    public Computer createComputersApi(@RequestBody Computer computer) {
        return computerService.addComputers(computer);
    }

    /** 删除学生：按主键 id（与现有 User 风格保持一致） */
    @RequestMapping("/id")
    public Map<String, Object> deleteComputersApi(@RequestBody Computer computer) {
        boolean success = computerService.removeComputers(computer.getId());
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", success);
        return resp;
    }

    /** 条件查询（id 精确；name/email 模糊） */
    @PostMapping("/chazhao")
    public List<Computer> searchComputersApi(@RequestBody Computer computer) {
        return computerService.searchComputers(computer);
    }

    /** 修改：按 id 修改姓名和邮箱 */
    @PostMapping("/xiugai")
    public int updateComputerApi(@RequestBody Computer computer) {
        return computerService.updateComputers(computer);
    }
}