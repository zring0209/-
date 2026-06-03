-- ============================================
-- 校园二手交易平台 - 数据库初始化脚本
-- MySQL 8.0
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS campus_trading
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE campus_trading;

-- ============================================
-- 1. 用户表
-- ============================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
    `role` TINYINT DEFAULT 0 COMMENT '角色: 0-普通用户 1-管理员',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 0-禁用 1-正常',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除: 0-未删除 1-已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ============================================
-- 2. 商品分类表
-- ============================================
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    `name` VARCHAR(50) NOT NULL COMMENT '分类名称',
    `sort` INT DEFAULT 0 COMMENT '排序',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品分类表';

-- ============================================
-- 3. 商品表
-- ============================================
DROP TABLE IF EXISTS `goods`;
CREATE TABLE `goods` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '商品ID',
    `title` VARCHAR(100) NOT NULL COMMENT '商品标题',
    `description` TEXT COMMENT '商品描述',
    `price` DECIMAL(10,2) NOT NULL COMMENT '售价',
    `original_price` DECIMAL(10,2) DEFAULT NULL COMMENT '原价',
    `images` VARCHAR(1000) DEFAULT NULL COMMENT '图片URL(逗号分隔)',
    `category_id` BIGINT DEFAULT NULL COMMENT '分类ID',
    `user_id` BIGINT NOT NULL COMMENT '发布者ID',
    `condition` TINYINT DEFAULT 2 COMMENT '成色: 1-全新 2-几乎全新 3-轻微使用 4-明显使用',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 0-下架 1-在售 2-已售出',
    `view_count` INT DEFAULT 0 COMMENT '浏览次数',
    `campus` VARCHAR(50) DEFAULT NULL COMMENT '校区',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`),
    KEY `idx_category` (`category_id`),
    KEY `idx_user` (`user_id`),
    KEY `idx_status` (`status`),
    KEY `idx_title` (`title`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

-- ============================================
-- 4. 订单表
-- ============================================
DROP TABLE IF EXISTS `order`;
CREATE TABLE `order` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    `order_no` VARCHAR(30) NOT NULL COMMENT '订单号',
    `goods_id` BIGINT NOT NULL COMMENT '商品ID',
    `buyer_id` BIGINT NOT NULL COMMENT '买家ID',
    `seller_id` BIGINT NOT NULL COMMENT '卖家ID',
    `amount` DECIMAL(10,2) NOT NULL COMMENT '交易金额',
    `status` TINYINT DEFAULT 1 COMMENT '状态: 0-已取消 1-待确认 2-已完成',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`),
    KEY `idx_buyer` (`buyer_id`),
    KEY `idx_seller` (`seller_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- ============================================
-- 测试数据
-- ============================================

-- 测试用户（密码均为 123456）
INSERT INTO `user` (`username`, `password`, `nickname`, `phone`, `role`, `status`) VALUES
('admin', '123456', '管理员', '13800000001', 1, 1),
('zhangsan', '123456', '张三', '13800000002', 0, 1),
('lisi', '123456', '李四', '13800000003', 0, 1),
('wangwu', '123456', '王五', '13800000004', 0, 1),
('xiaoming', '123456', '小明', '13800000005', 0, 1);

-- 商品分类
INSERT INTO `category` (`name`, `sort`) VALUES
('教材教辅', 1),
('电子产品', 2),
('生活用品', 3),
('运动器材', 4),
('服饰鞋包', 5),
('图书音像', 6),
('数码配件', 7),
('其他', 8);

-- 测试商品（由不同用户发布）
INSERT INTO `goods` (`title`, `description`, `price`, `original_price`, `category_id`, `user_id`, `condition`, `status`, `view_count`, `campus`) VALUES
('高等数学第七版（上下册）', '同济大学出版，九成新，只有少量笔记，适合大一新生使用', 25.00, 68.00, 1, 2, 2, 1, 128, '东校区'),
('罗技K380蓝牙键盘', '用了半年，换新键盘所以出，电池仓完好，连接稳定', 79.00, 199.00, 2, 3, 2, 1, 256, '西校区'),
('床上书桌 折叠电脑桌', '大四毕业清仓，实木材质很结实，可折叠不占空间', 35.00, 89.00, 3, 2, 3, 1, 89, '东校区'),
('尤尼克斯羽毛球拍', '入门级球拍，适合新手，送两个羽毛球', 60.00, 150.00, 4, 4, 2, 1, 67, '南校区'),
('AirPods Pro 第二代', '去年双十一购入，还在保修期内，包装配件齐全', 1200.00, 1899.00, 2, 5, 1, 1, 432, '北校区'),
('考研英语红宝书', '2024最新版，几乎全新，只翻了几页', 15.00, 59.80, 1, 3, 1, 1, 203, '东校区'),
('宿舍小冰箱 迷你款', '30L容量，适合宿舍用，制冷效果好，静音设计', 199.00, 399.00, 3, 4, 2, 1, 178, '西校区'),
('iPad 第九代 64G', '买来上网课用的，现在课程结束出掉，屏幕无划痕', 1800.00, 2599.00, 2, 2, 2, 1, 567, '南校区'),
('瑜伽垫 加厚款', '10mm加厚，防滑材质，九成新', 20.00, 49.00, 4, 5, 2, 1, 45, '北校区'),
('华为66W快充套装', '原装充电头+数据线，支持超级快充', 55.00, 129.00, 7, 3, 1, 1, 98, '东校区'),
('四六级耳机 调频收音', '考试专用耳机，只用过两次，带包装', 18.00, 45.00, 7, 4, 1, 1, 34, '西校区'),
('校园纪念卫衣 L码', '学校官方纪念品，买大了穿不了，全新未拆封', 89.00, 169.00, 5, 5, 1, 1, 67, '南校区');
