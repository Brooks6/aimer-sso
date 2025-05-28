-- ----------------------------
-- Table structure for aimer_user
-- ----------------------------
DROP TABLE IF EXISTS aimer_user;
CREATE TABLE aimer_user(
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户id（主键）',
    username VARCHAR(64) NOT NULL COMMENT '用户名',
    password VARCHAR(128) NOT NULL COMMENT '密码',
    nickname VARCHAR(64) NOT NULL COMMENT '昵称',
    email VARCHAR(128) UNIQUE COMMENT '电子邮箱' ,
    mobile VARCHAR(64) UNIQUE COMMENT '手机号',
    avatar VARCHAR(1024) COMMENT '头像url',
    gender TINYINT DEFAULT 0 COMMENT '性别：0-未知，1-男，2-女',
    birthday DATE COMMENT '出生日期',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    last_login_time DATETIME COMMENT '最后登录时间',
    last_login_ip VARCHAR(50) COMMENT '最后登录IP',
    is_deleted TINYINT NOT NULL DEFAULT 0 COMMENT '是否删除：0-未删除，1-已删除',
    is_activation TINYINT NOT NULL DEFAULT 0 COMMENT '是否激活：0-未激活，1-已激活',

    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username),
    INDEX idx_email (email),
    INDEX idx_mobile (mobile)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户信息表'

    <! -- 密码为admin -->
INSERT INTO aimer_user (`username`, `password`, `nickname`, `email`, `mobile`, `gender`, `birthday`, `create_time`, `update_time`, `last_login_time`, `last_login_ip`, `is_deleted`, `is_activation`)
    VALUES ('刘宏章', '6PnV8XOLNKt8aWMqRZuJeA==', 'bks6', 'liuhongzhang@1996@163.com', '18511086666', 1, '1996-11-28', '2025-05-19 13:51:00', '2025-05-19 13:51:00', '2025-05-19 13:51:00', '10.12.236.248', 0, 1);
