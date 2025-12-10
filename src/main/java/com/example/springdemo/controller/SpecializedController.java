package com.example.springdemo.controller;

import

import com.example.springdemo.domain.Specialized;
import com.example.springdemo.service.SpecializedService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户接口控制器
 *
 * 设计说明：
 * - 采用 REST 风格，资源路径以名词复数 "/api/specializeds" 表示用户集合
 * - 使用 @RestController 以 JSON 作为默认响应格式，适合前后端分离
 *
 * 常用注解说明：
 * - @RestController：组合注解，等价于 @Controller + @ResponseBody
 *   返回对象会自动被序列化为 JSON，适合 API 控制器
 * - @RequestMapping("/api/specializeds")：为类内所有方法提供公共路径前缀，便于归类
 * - @CrossOrigin(origins = "*")：允许来自任意源的浏览器请求（开发调试方便）
 *   提示：生产环境下建议收敛到具体的前端域名，并按需限制方法与头信息
 */
@RestController
@RequestMapping("/api/specializeds")
@CrossOrigin(origins = "*")
public class SpecializedController {

    // 依赖注入：通过构造器注入业务服务（推荐做法，便于测试与解耦）
    private final SpecializedService specializedService;

    /**
     * 构造器注入 SpecializedService
     * Spring 会在容器中找到 SpecializedService 的实现并自动注入
     * 这样控制器只负责“协调”，具体业务逻辑由服务层承担
     */
    public SpecializedController(SpecializedService specializedService) {
        this.specializedService = specializedService;
    }

    /**
     * 查询所有用户
     *
     * @GetMapping：
     * - GET /api/specializeds
     * - 语义为“读取资源列表”
     *
     * 返回值 List<Specialized>：
     * - 自动序列化为 JSON 数组，前端可直接渲染
     * - 如需分页/过滤，可进一步设计查询参数并在服务层实现
     */
    @GetMapping
    public List<Specialized> list() {
        return specializedService.listSpecializeds();
    }

    /**
     * 新增用户
     *
     * @PostMapping：
     * - POST /api/specializeds
     * - 语义为“创建资源”
     *
     * @RequestBody Specialized specialized：
     * - 告诉 Spring 从请求体中读取 JSON 并转换为 Specialized 对象
     * - 需要客户端以 Content-Type: application/json 发送数据
     *
     * 返回值 Specialized：
     * - 通常返回“创建后的完整对象”（包括生成的 id 等），前端可据此更新列表
     * - 若需自定义响应码（如 201 Created）或 Location 头部，可改用 ResponseEntity
     */
    @PostMapping("/create")
    public Specialized create(@RequestBody Specialized specialized) {
        return specializedService.createSpecialized(specialized);
    }

    @RequestMapping("/ok")
    public  Map<String, Object> getSpecializedService() {
        Map<String, Object> info = new HashMap<>();
        info.put("通知", "休息休息休息");              // 应用名称
        info.put("status", "OK");
        return info;
    }

    //删除
    @RequestMapping("/id")
    public Map<String, Object> delete(@RequestBody Specialized specialized) {
        boolean success = specializedService.deleteSpecialized(specialized.getId());
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", success);
        return resp;
    }
    //查找（按用户名，POST 请求体）
    @PostMapping("/chazhao")
    public Specialized find(@RequestBody Specialized specialized) {
        return specializedService.findSpecializeds(specialized);
    }
    //修改 ，按id修改用户名、邮箱
    @RequestMapping("/xiugai")
    public int modify(@RequestBody Specialized specialized) {
        return specializedService.modify(specialized);
    }


}

