package com.aimer.boot.dal;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 用户表实体类
 *
 * 对应数据库表：aimer_user
 *
 * 字段说明：
 * - id: 用户ID（主键，自增）
 * - account: 账号（唯一，用于登录）
 * - password: 密码（BCrypt加密存储）
 * - phone: 手机号
 * - email: 邮箱
 * - create_time: 创建时间
 * - update_time: 更新时间
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("aimer_user")
public class AimerUser {

    /**
     * 用户ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 账号（唯一，用于登录）
     */
    private String account;

    /**
     * 密码（BCrypt加密存储）
     */
    private String password;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}
