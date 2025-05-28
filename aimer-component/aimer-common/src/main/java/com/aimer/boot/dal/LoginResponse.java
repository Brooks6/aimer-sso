/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 09:59
 */
package com.aimer.boot.dal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    /**
     * 访问token
     */
    private String accessToken;

    /**
     * 刷新token
     */
    private String refreshToken;

    /**
     * token类型，通常是"Bearer"
     */
    private String tokenType = "Bearer";

    /**
     * token过期时间（秒）
     */
    private Long expiresIn;

    /**
     * 用户信息
     */
    private AimerUser userInfo;

    /**
     * 登录时间
     */
    private Date loginTime;

    /**
     * 登录IP
     */
    private String loginIp;
}
