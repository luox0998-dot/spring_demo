package com.example.springdemo.controller;

import com.example.springdemo.domain.User;
import com.example.springdemo.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户接口控制器
 *
 * 设计说明：
 * - 采用 REST 风格，资源路径以名词复数 "/api/users" 表示用户集合
 * - 使用 @RestController 以 JSON 作为默认响应格式，适合前后端分离
 *
 * 常用注解说明：
 * - @RestController：组合注解，等价于 @Controller + @ResponseBody
 *   返回对象会自动被序列化为 JSON，适合 API 控制器
 * - @RequestMapping("/api/users")：为类内所有方法提供公共路径前缀，便于归类
 * - @CrossOrigin(origins = "*")：允许来自任意源的浏览器请求（开发调试方便）
 *   提示：生产环境下建议收敛到具体的前端域名，并按需限制方法与头信息
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    // 依赖注入：通过构造器注入业务服务（推荐做法，便于测试与解耦）
    private final UserService userService;

    /**
     * 构造器注入 UserService
     * Spring 会在容器中找到 UserService 的实现并自动注入
     * 这样控制器只负责“协调”，具体业务逻辑由服务层承担
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 查询所有用户
     *
     * @GetMapping：
     * - GET /api/users
     * - 语义为“读取资源列表”
     *
     * 返回值 List<User>：
     * - 自动序列化为 JSON 数组，前端可直接渲染
     * - 如需分页/过滤，可进一步设计查询参数并在服务层实现
     */
    @GetMapping
    public List<User> list() {
        // 委派到服务层，保持控制器简单清晰
        return userService.listUsers();
    }

    /**
     * 新增用户
     *
     * @PostMapping：
     * - POST /api/users
     * - 语义为“创建资源”
     *
     * @RequestBody User user：
     * - 告诉 Spring 从请求体中读取 JSON 并转换为 User 对象
     * - 需要客户端以 Content-Type: application/json 发送数据
     *
     * 返回值 User：
     * - 通常返回“创建后的完整对象”（包括生成的 id 等），前端可据此更新列表
     * - 若需自定义响应码（如 201 Created）或 Location 头部，可改用 ResponseEntity
     */
    @PostMapping("/create")
    public User create(@RequestBody User user) {
        // 真实项目中可在此添加参数校验（例如非空、邮箱格式）
        // 也可结合 Bean Validation（@Valid）与全局异常处理统一返回错误信息
        return userService.createUser(user);
    }

    @RequestMapping("/ok")
    public  Map<String, Object> getUserService() {
        Map<String, Object> info = new HashMap<>();
        info.put("通知", "休息休息休息");              // 应用名称
        info.put("status", "OK");
        return info;
    }
    
    //删除
    @RequestMapping("/id")
    public Map<String, Object> delete(@RequestBody User user) {
        boolean success = userService.deleteUser(user.getId());
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", success);
        return resp;
    }
    //查找（按用户名，POST 请求体）
    @PostMapping("/chazhao")
    public User find(@RequestBody User user) {
        return userService.findUsers(user);
    }
    //修改 ，按id修改用户名、邮箱
    @RequestMapping("/xiugai")
    public int modify(@RequestBody User user) {
        return userService.modify(user);
    }

    
}
