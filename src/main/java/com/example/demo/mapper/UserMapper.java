package com.example.demo.mapper;

import com.example.demo.entity.User;
import com.example.demo.entity.dto.UserQueryDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户 Mapper 接口
 * 
 * 说明：
 * 1. @Mapper 注解：标识这是 MyBatis 的 Mapper 接口
 * 2. 方法定义：对应 XML 中的 SQL 语句
 * 3. 已在启动类使用 @MapperScan 扫描，此处 @Mapper 可省略
 */
@Mapper
public interface UserMapper {

    /**
     * 根据ID查询用户
     */
    User selectById(Long id);

    /**
     * 根据用户名查询用户
     */
    User selectByUsername(String username);

    /**
     * 查询所有用户
     */
    List<User> selectAll();

    /**
     * 条件查询用户列表（不分页）
     */
    List<User> selectByCondition(UserQueryDTO queryDTO);

    /**
     * 新增用户
     */
    int insert(User user);

    /**
     * 批量新增用户
     */
    int batchInsert(@Param("list") List<User> list);

    /**
     * 更新用户
     */
    int update(User user);

    /**
     * 根据ID删除用户
     */
    int deleteById(Long id);

    /**
     * 批量删除用户
     */
    int batchDelete(@Param("ids") List<Long> ids);

    /**
     * 统计用户数量
     */
    Long count();

}
