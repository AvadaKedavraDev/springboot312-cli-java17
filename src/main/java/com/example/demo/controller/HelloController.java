package com.example.demo.controller;

import com.example.demo.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 测试控制器
 */
@RestController
@Tag(name = "测试接口", description = "用于测试服务是否正常运行")
public class HelloController {

    /**
     * 健康检查接口
     */
    @GetMapping("/")
    @Operation(summary = "首页", description = "服务根路径")
    public Result<Map<String, Object>> index() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "Spring Boot Learning Scaffold");
        info.put("version", "1.0.0");
        info.put("time", LocalDateTime.now());
        info.put("docs", "http://localhost:8080/doc.html");
        return Result.success("服务运行正常", info);
    }

    /**
     * Hello World 接口
     */
    @GetMapping("/hello")
    @Operation(summary = "Hello World", description = "测试接口")
    public Result<String> hello() {
        return Result.success("Hello, Spring Boot + MyBatis + MySQL!");
    }

}
