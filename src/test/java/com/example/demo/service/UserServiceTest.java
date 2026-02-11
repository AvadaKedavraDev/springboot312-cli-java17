package com.example.demo.service;

import com.example.demo.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 用户服务测试类
 */
@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    void testGetById() {
        User user = userService.getById(1L);
        assertNotNull(user);
        System.out.println("用户信息: " + user);
    }

    @Test
    void testListAll() {
        List<User> list = userService.listAll();
        assertNotNull(list);
        assertFalse(list.isEmpty());
        System.out.println("用户数量: " + list.size());
        list.forEach(u -> System.out.println(" - " + u.getUsername() + ": " + u.getNickname()));
    }

    @Test
    void testSaveAndDelete() {
        // 创建测试用户
        User user = new User();
        user.setUsername("test_" + System.currentTimeMillis());
        user.setPassword("123456");
        user.setNickname("测试用户");
        user.setEmail("test@example.com");
        user.setPhone("13800138000");
        
        // 保存
        Long id = userService.save(user);
        assertNotNull(id);
        System.out.println("新增用户ID: " + id);
        
        // 查询验证
        User saved = userService.getById(id);
        assertNotNull(saved);
        assertEquals(user.getUsername(), saved.getUsername());
        
        // 删除
        userService.delete(id);
        System.out.println("删除用户成功");
    }

}
