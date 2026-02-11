package com.example.demo.controller;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.entity.User;
import com.example.demo.entity.dto.UserQueryDTO;
import com.example.demo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理控制器
 * 
 * 注解说明：
 * @RestController: 组合注解，包含 @Controller 和 @ResponseBody，返回 JSON 数据
 * @RequestMapping: 定义基础请求路径
 * @RequiredArgsConstructor: Lombok 注解，构造函数依赖注入
 * @Tag: Swagger 文档标签
 */
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Tag(name = "用户管理", description = "用户相关的 CRUD 操作")
public class UserController {

    private final UserService userService;

    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询用户", description = "根据用户ID获取用户详情")
    public Result<User> getById(
            @Parameter(description = "用户ID", required = true)
            @PathVariable Long id) {
        return Result.success(userService.getById(id));
    }

    /**
     * 根据用户名查询用户
     */
    @GetMapping("/username/{username}")
    @Operation(summary = "根据用户名查询用户", description = "根据用户名获取用户详情")
    public Result<User> getByUsername(
            @Parameter(description = "用户名", required = true)
            @PathVariable String username) {
        return Result.success(userService.getByUsername(username));
    }

    /**
     * 分页查询用户列表
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询用户列表", description = "支持条件筛选的分页查询")
    public Result<PageResult<User>> pageList(
            @Valid @RequestBody UserQueryDTO queryDTO) {
        return Result.success(userService.pageList(queryDTO));
    }

    /**
     * 查询所有用户
     */
    @GetMapping("/list")
    @Operation(summary = "查询所有用户", description = "获取所有用户列表（不分页）")
    public Result<List<User>> listAll() {
        return Result.success(userService.listAll());
    }

    /**
     * 新增用户
     */
    @PostMapping
    @Operation(summary = "新增用户", description = "创建新用户")
    public Result<Long> save(
            @Valid @RequestBody User user) {
        Long id = userService.save(user);
        return Result.success("新增成功", id);
    }

    /**
     * 更新用户
     */
    @PutMapping("/{id}")
    @Operation(summary = "更新用户", description = "根据ID更新用户信息")
    public Result<Void> update(
            @Parameter(description = "用户ID", required = true)
            @PathVariable Long id,
            @RequestBody User user) {
        user.setId(id);
        userService.update(user);
        return Result.success("更新成功");
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户", description = "根据ID删除用户")
    public Result<Void> delete(
            @Parameter(description = "用户ID", required = true)
            @PathVariable Long id) {
        userService.delete(id);
        return Result.success("删除成功");
    }

    /**
     * 批量删除用户
     */
    @DeleteMapping("/batch")
    @Operation(summary = "批量删除用户", description = "根据ID列表批量删除用户")
    public Result<Void> batchDelete(
            @Parameter(description = "用户ID列表", required = true)
            @RequestParam List<Long> ids) {
        userService.batchDelete(ids);
        return Result.success("批量删除成功");
    }

    /**
     * 启用/禁用用户
     */
    @PutMapping("/{id}/status/{status}")
    @Operation(summary = "更新用户状态", description = "启用或禁用用户：0-禁用，1-启用")
    public Result<Void> updateStatus(
            @Parameter(description = "用户ID", required = true)
            @PathVariable Long id,
            @Parameter(description = "状态：0-禁用，1-启用", required = true)
            @PathVariable Integer status) {
        userService.updateStatus(id, status);
        String msg = status == 1 ? "启用成功" : "禁用成功";
        return Result.success(msg);
    }

}
