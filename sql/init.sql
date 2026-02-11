-- ========================================================
-- 数据库初始化脚本
-- 数据库: demo_db
-- 说明: 创建用户表并插入测试数据
-- ========================================================

-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS demo_db 
    DEFAULT CHARACTER SET utf8mb4 
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE demo_db;

-- 删除旧表（如果存在）
DROP TABLE IF EXISTS sys_user;

-- 创建用户表
CREATE TABLE sys_user (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    username        VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password        VARCHAR(100) NOT NULL COMMENT '密码',
    nickname        VARCHAR(50) COMMENT '昵称',
    email           VARCHAR(100) COMMENT '邮箱',
    phone           VARCHAR(20) COMMENT '手机号',
    avatar          VARCHAR(255) COMMENT '头像URL',
    status          TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time     DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time     DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_username (username),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 插入测试数据
INSERT INTO sys_user (username, password, nickname, email, phone, status) VALUES
('admin', 'admin123', '管理员', 'admin@example.com', '13800138000', 1),
('zhangsan', '123456', '张三', 'zhangsan@example.com', '13800138001', 1),
('lisi', '123456', '李四', 'lisi@example.com', '13800138002', 1),
('wangwu', '123456', '王五', 'wangwu@example.com', '13800138003', 1),
('zhaoliu', '123456', '赵六', 'zhaoliu@example.com', '13800138004', 1),
('sunqi', '123456', '孙七', 'sunqi@example.com', '13800138005', 0),
('zhouba', '123456', '周八', 'zhouba@example.com', '13800138006', 1),
('wujiu', '123456', '吴九', 'wujiu@example.com', '13800138007', 1),
('zhengshi', '123456', '郑十', 'zhengshi@example.com', '13800138008', 1),
('dongfang', '123456', '东方不败', 'dongfang@example.com', '13800138009', 1);

-- 验证数据
SELECT * FROM sys_user;
