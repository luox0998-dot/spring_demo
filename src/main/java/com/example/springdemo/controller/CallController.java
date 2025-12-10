package com.example.springdemo.controller;


import com.example.springdemo.domain.Clazz;
import com.example.springdemo.service.CallService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生接口控制器
 */
@RestController
@RequestMapping("/api/call")
@CrossOrigin(origins = "*")
public class CallController {

    private final CallService callService;

    public CallController(CallService callService) {
        this.callService = callService;
    }

    /** 查询所有学生 */
    @GetMapping
    public List<Clazz> listAllCallsApi() {
        return callService.listAllCalls();
    }

    /** 新增学生 */
    @PostMapping("/create")
    public Clazz createCallsApi(@RequestBody Clazz clazz) {
        return callService.addCalls(clazz);
    }

    /** 删除学生：按主键 id（与现有 User 风格保持一致） */
    @RequestMapping("/id")
    public Map<String, Object> deleteCallsApi(@RequestBody Clazz clazz) {
        boolean success = callService.removeCall(clazz.getId());
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", success);
        return resp;
    }

    /** 条件查询（id 精确；name/email 模糊） */
    @PostMapping("/chazhao")
    public List<Clazz> searchCallsApi(@RequestBody Clazz clazz) {
        return callService.searchCalls(clazz);
    }

    /** 修改：按 id 修改姓名和邮箱 */
    @PostMapping("/xiugai")
    public int updateCallsApi(@RequestBody Clazz clazz) {
        return callService.updateCalls(clazz);
    }
}