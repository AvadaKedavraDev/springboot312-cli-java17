package com.example.demo.service.impl;

import com.example.demo.common.PageResult;
import com.example.demo.entity.User;
import com.example.demo.entity.dto.UserQueryDTO;
import com.example.demo.exception.BusinessException;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 用户服务实现类
 * 
 * 注解说明：
 * @Service: 标识为 Spring 服务层组件
 * @RequiredArgsConstructor: Lombok 注解，生成包含 final 字段的构造器，用于依赖注入
 * @Slf4j: Lombok 注解，自动生成日志对象
 * @Transactional: 事务注解，保证数据一致性
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    @Override
    public User getById(Long id) {
        if (id == null) {
            throw new BusinessException("用户ID不能为空");
        }
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        // 敏感信息处理：不返回密码
        user.setPassword(null);
        return user;
    }

    @Override
    public User getByUsername(String username) {
        if (!StringUtils.hasText(username)) {
            throw new BusinessException("用户名不能为空");
        }
        return userMapper.selectByUsername(username);
    }

    @Override
    public PageResult<User> pageList(UserQueryDTO queryDTO) {
        // 启动分页
        PageHelper.startPage(queryDTO.getPageNum(), queryDTO.getPageSize());
        // 执行查询
        List<User> list = userMapper.selectByCondition(queryDTO);
        // 获取分页信息
        PageInfo<User> pageInfo = new PageInfo<>(list);
        // 清除密码
        list.forEach(user -> user.setPassword(null));
        return PageResult.of(pageInfo);
    }

    @Override
    public List<User> listAll() {
        List<User> list = userMapper.selectAll();
        list.forEach(user -> user.setPassword(null));
        return list;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long save(User user) {
        // 参数校验
        if (!StringUtils.hasText(user.getUsername())) {
            throw new BusinessException("用户名不能为空");
        }
        if (!StringUtils.hasText(user.getPassword())) {
            throw new BusinessException("密码不能为空");
        }
        
        // 检查用户名是否已存在
        User existUser = userMapper.selectByUsername(user.getUsername());
        if (existUser != null) {
            throw new BusinessException("用户名已存在");
        }
        
        // 设置默认值
        if (user.getStatus() == null) {
            user.setStatus(1); // 默认启用
        }
        
        // 密码加密（实际项目中使用 BCrypt 等加密方式）
        // user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        userMapper.insert(user);
        log.info("新增用户成功，用户ID: {}", user.getId());
        return user.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(User user) {
        if (user.getId() == null) {
            throw new BusinessException("用户ID不能为空");
        }
        
        // 检查用户是否存在
        User existUser = userMapper.selectById(user.getId());
        if (existUser == null) {
            throw new BusinessException("用户不存在");
        }
        
        // 如果修改用户名，检查是否与其他用户冲突
        if (StringUtils.hasText(user.getUsername()) && 
            !user.getUsername().equals(existUser.getUsername())) {
            User checkUser = userMapper.selectByUsername(user.getUsername());
            if (checkUser != null && !checkUser.getId().equals(user.getId())) {
                throw new BusinessException("用户名已存在");
            }
        }
        
        userMapper.update(user);
        log.info("更新用户成功，用户ID: {}", user.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        if (id == null) {
            throw new BusinessException("用户ID不能为空");
        }
        userMapper.deleteById(id);
        log.info("删除用户成功，用户ID: {}", id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchDelete(List<Long> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            throw new BusinessException("用户ID列表不能为空");
        }
        userMapper.batchDelete(ids);
        log.info("批量删除用户成功，数量: {}", ids.size());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(Long id, Integer status) {
        if (id == null || status == null) {
            throw new BusinessException("参数不能为空");
        }
        if (status != 0 && status != 1) {
            throw new BusinessException("状态值不正确");
        }
        
        User user = new User();
        user.setId(id);
        user.setStatus(status);
        userMapper.update(user);
        log.info("更新用户状态成功，用户ID: {}, 状态: {}", id, status);
    }

}
