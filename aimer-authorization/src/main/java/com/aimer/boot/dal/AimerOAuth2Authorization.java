package com.aimer.boot.dal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * OAuth 2.0 授权表实体类
 *
 * 对应数据库表：aimer_oauth2_authorization
 *
 * 作用：
 * 存储授权码、访问令牌、刷新令牌
 *
 * 字段说明：
 * - id: 主键ID（UUID格式）
 * - registered_client_id: 客户端ID（外键，关联aimer_oauth2_registered_client表）
 * - principal_account: 用户账号（外键，关联aimer_user表的account字段）
 * - authorization_grant_type: 授权类型（如：authorization_code）
 * - authorization_code_value: 授权码值（加密存储，一次性使用）
 * - authorization_code_expires_at: 授权码过期时间（通常5分钟）
 * - access_token_value: 访问令牌值（JWT格式）
 * - access_token_expires_at: 访问令牌过期时间（通常12小时）
 * - refresh_token_value: 刷新令牌值（用于刷新Access Token）
 * - refresh_token_expires_at: 刷新令牌过期时间（通常24小时）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("aimer_oauth2_authorization")
public class AimerOAuth2Authorization {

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
     * 授权类型
     * 例如：authorization_code, refresh_token, client_credentials
     */
    private String authorizationGrantType;

    /**
     * 授权码值（加密存储）
     * 一次性使用，有效期通常5分钟
     */
    private String authorizationCodeValue;

    /**
     * 授权码过期时间
     */
    private Date authorizationCodeExpiresAt;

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
