package com.example.demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 应用启动类
 * 
 * @SpringBootApplication: 组合注解，包含 @Configuration、@EnableAutoConfiguration、@ComponentScan
 * @MapperScan: 扫描 MyBatis Mapper 接口包路径
 */
@SpringBootApplication
@MapperScan("com.example.demo.mapper")
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("========================================");
        System.out.println("=   Spring Boot 脚手架启动成功！        =");
        System.out.println("=   访问地址: http://localhost:8080     =");
        System.out.println("=   API文档:  http://localhost:8080/doc.html");
        System.out.println("========================================");
    }

}
