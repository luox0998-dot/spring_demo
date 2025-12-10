package com.example.springdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 根路径健康检查控制器
 * 使用场景：
 * - 前端或测试工具（浏览器/Postman）访问根路径 "/" 时，快速确认后端是否就绪
 * - 返回一个简单的 JSON（由 Map 自动序列化），避免出现默认的 Whitelabel Error Page
 *
 * 关键注解：
 * - @RestController：等价于 @Controller + @ResponseBody，表示控制器返回的是对象/字符串，自动序列化为 JSON
 *   注意：如果需要返回页面模板，通常使用 @Controller 并结合模板引擎（本示例不涉及）
 */
@RestController
public class HomeController {

    /**
     * 根路径映射方法
     *
     * @GetMapping("/")：
     * - 将 HTTP GET 请求的 "/" 路径映射到此方法
     * - 常见用途是健康检查或提供简单的应用元信息
     *
     * 返回值 Map<String, Object>：
     * - Spring MVC 会使用 HttpMessageConverter（默认 Jackson）将 Map 序列化为 JSON
     * - 建议返回简单、可读的键值对，便于前端或监控系统消费
     */
    @GetMapping("/")
    public Map<String, Object> home() {
        // HashMap 仅用于构造一个轻量 JSON；在真实项目中可以返回一个专用 DTO 类以获得更强类型约束
        Map<String, Object> info = new HashMap<>();
        info.put("app", "SpringDemo 后端");              // 应用名称
        info.put("status", "OK");                         // 简单状态位（可扩展为详细健康检查）
        info.put("time", LocalDateTime.now().toString()); // 当前时间；会被序列化为 ISO 字符串
        info.put("tips", "可访问 /api/users 获取用户列表"); // 使用提示
        System.out.println("111111111111111111111111111111111111111");
        System.out.println(info);
        return info; // 返回后由框架自动写入响应体（Content-Type: application/json）
    }
}

