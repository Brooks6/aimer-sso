-- ----------------------------
-- Table structure for aimer_login_log
-- ----------------------------
DROP TABLE IF EXISTS `aimer_login_log`;
CREATE TABLE `aimer_login_log` (
                                   `id` bigint NOT NULL AUTO_INCREMENT,
                                   `user_id` bigint DEFAULT NULL COMMENT '用户id',
                                   `username` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
                                   `email` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '点击邮箱',
                                   `mobile` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
                                   `ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'ip地址',
                                   `time` datetime DEFAULT NULL COMMENT '登陆时间',
                                   PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

SET FOREIGN_KEY_CHECKS = 1;
