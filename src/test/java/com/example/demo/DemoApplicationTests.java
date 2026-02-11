package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 基础测试类
 */
@SpringBootTest
class DemoApplicationTests {

    @Test
    void contextLoads() {
        // 验证 Spring 上下文是否能正常加载
        System.out.println("Spring Boot 上下文加载成功！");
    }

}
