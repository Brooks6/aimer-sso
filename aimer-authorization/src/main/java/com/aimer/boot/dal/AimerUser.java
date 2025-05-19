/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:09
 */
package com.aimer.boot.dal;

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
    String email;

    /**
     *  手机号
     */
    String mobile;

    /**
     *  头像链接
     */
    String avatar;

    /**
     *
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
     * 是否删除（逻辑删）
     */
    int delete;
}
