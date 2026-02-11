package com.example.demo.service;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.entity.User;
import com.example.demo.entity.dto.UserQueryDTO;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 根据ID查询用户
     */
    User getById(Long id);

    /**
     * 根据用户名查询用户
     */
    User getByUsername(String username);

    /**
     * 分页查询用户列表
     */
    PageResult<User> pageList(UserQueryDTO queryDTO);

    /**
     * 查询所有用户
     */
    List<User> listAll();

    /**
     * 新增用户
     */
    Long save(User user);

    /**
     * 更新用户
     */
    void update(User user);

    /**
     * 删除用户
     */
    void delete(Long id);

    /**
     * 批量删除用户
     */
    void batchDelete(List<Long> ids);

    /**
     * 启用/禁用用户
     */
    void updateStatus(Long id, Integer status);

}
