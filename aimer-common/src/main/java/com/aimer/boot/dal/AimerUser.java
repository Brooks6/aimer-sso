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
    String account;

    /**
     *  密码
     */
    String password;

    /**
     *  手机号（国内手机号）
     */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    String phone;

    /**
     *  邮箱
     */
    @Pattern(regexp = "^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$", message = "邮箱格式不正确")
    String email;

    /**
     *  创建日期
     */
    Date createTime;

    /**
     *  更新日期
     */
    Date updateTime;
}
