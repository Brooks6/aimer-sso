package com.aimer.boot.dal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("aimer_authorization")
public class AimerAuthorization {

    /**
     * 主键ID（UUID格式）
     */
    @TableId
    private String id;

    /**
     * 客户端ID（外键）
     * 关联 aimer_oauth2_registered_client 表的 client_id 字段
     */
    private String registeredClientId;

    /**
     * 用户账号（外键）
     * 关联 aimer_user 表的 account 字段
     */
    private String principalAccount;

    /**
     * 访问令牌值（JWT格式）
     * 用于访问受保护资源
     */
    private String accessTokenValue;

    /**
     * 访问令牌过期时间
     * 通常12小时
     */
    private Date accessTokenExpiresAt;

    /**
     * 刷新令牌值
     * 用于刷新Access Token
     */
    private String refreshTokenValue;

    /**
     * 刷新令牌过期时间
     * 通常24小时
     */
    private Date refreshTokenExpiresAt;
}
