-- 创建数据库
CREATE DATABASE IF NOT EXISTS aimer_sso
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE aimer_sso;

-- ============================================
-- 1. 用户表
-- ============================================
DROP TABLE IF EXISTS aimer_user;
CREATE TABLE aimer_user (
                      id BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
                      account VARCHAR(64) NOT NULL COMMENT '账号',
                      password VARCHAR(128) NOT NULL COMMENT '密码',
                      phone VARCHAR(64) NOT NULL COMMENT '手机号',
                      email VARCHAR(128) NOT NULL COMMENT '邮箱',
                      create_time datetime DEFAULT NULL COMMENT '创建时间',
                      update_time datetime DEFAULT NULL COMMENT '更改时间',
                      PRIMARY KEY (id),
                      UNIQUE KEY uk_account (account)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='aimer 用户表';

-- ============================================
-- 2. 请求客户端注册表
-- ============================================
DROP TABLE IF EXISTS aimer_registered_client;
CREATE TABLE aimer_registered_client (
                                          id VARCHAR(100) NOT NULL COMMENT '主键ID',
                                          client_id VARCHAR(100) NOT NULL COMMENT '客户端ID',
                                          client_secret VARCHAR(200) DEFAULT NULL COMMENT '客户端密钥',
                                          client_name VARCHAR(200) NOT NULL COMMENT '客户端名称',
                                          redirect_uris VARCHAR(1000) DEFAULT NULL COMMENT '回调地址',
                                          scopes VARCHAR(1000) NOT NULL COMMENT '作用域',
                                          PRIMARY KEY (id),
                                          UNIQUE KEY uk_client_id (client_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='aimer OAuth 2.0 客户端表';

-- ============================================
-- 3. 认证核心表
-- ============================================
DROP TABLE IF EXISTS aimer_authorization;
CREATE TABLE aimer_authorization (
                                      id VARCHAR(100) NOT NULL COMMENT '主键ID',
                                      registered_client_id VARCHAR(100) NOT NULL COMMENT '客户端ID',
                                      principal_account VARCHAR(200) NOT NULL COMMENT '用户账号',
                                      access_token_value TEXT COMMENT '访问令牌值',
                                      access_token_expires_at DATETIME COMMENT '访问令牌过期时间',
                                      refresh_token_value TEXT COMMENT '刷新令牌值',
                                      refresh_token_expires_at DATETIME COMMENT '刷新令牌过期时间',
                                      PRIMARY KEY (id),
                                      KEY idx_client_id (registered_client_id),
                                      KEY idx_principal_phone (principal_account)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='aimer OAuth 2.0 授权表';

-- ----------------------------
-- 4. API记录日志
-- ----------------------------
DROP TABLE IF EXISTS `aimer_api_log`;
CREATE TABLE `aimer_api_log` (
                                 `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
                                 `uri` varchar(256) DEFAULT NULL COMMENT '请求地址',
                                 `method` varchar(32) DEFAULT NULL COMMENT '请求方法',
                                 `ip` varchar(256) DEFAULT NULL COMMENT '请求ip',
                                 `request_header` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '请求请求头',
                                 `response_header` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '响应请求头',
                                 `params` varchar(1024) DEFAULT NULL COMMENT '请求参数',
                                 `body` varchar(2048) DEFAULT NULL COMMENT '请求体',
                                 `request_date` datetime DEFAULT NULL COMMENT '请求日期',
                                 `response_status_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '响应返回码',
                                 `op_account` varchar(128) DEFAULT NULL COMMENT '请求发起账号',
                                 PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
