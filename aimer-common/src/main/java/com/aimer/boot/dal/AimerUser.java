/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:09
 */
package com.aimer.boot.dal;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AimerUser {

    /**
     *  主键
     */
    Long id;

    /**
     *  用户名称
     */
    String username;

    /**
     *  密码
     */
    String password;

    /**
     *  昵称
     */
    String nickname;

    /**
     *  邮箱
     */
    @Pattern(regexp = "^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$", message = "邮箱格式不正确")
    String email;

    /**
     *  手机号（国内手机号）
     */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    String mobile;

    /**
     *  头像链接
     */
    String avatar;

    /**
     *  性别：0-未知，1-男，2-女
     */
    int gender;

    /**
     *  生日
     */
    Date birthday;

    /**
     *  创建日期
     */
    Date createTime;

    /**
     *  更新日期
     */
    Date updateTime;

    /**
     *  上次登陆时间
     */
    Date lastLoginTime;

    /**
     *  上次登陆ip
     */
    String lastLoginIp;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    int isDeleted;

    /**
     * 是否激活：0-未激活，1-已激活
     */
    int isActivation;
}
