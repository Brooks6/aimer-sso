package com.aimer.boot.dal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * OAuth 2.0 客户端表实体类
 *
 * 对应数据库表：aimer_oauth2_registered_client
 *
 * 作用：
 * 存储应用注册信息，每个应用需要注册一个客户端
 *
 * 字段说明：
 * - id: 主键ID
 * - client_id: 客户端ID（应用标识，如：app-a-client）
 * - client_secret: 客户端密钥（BCrypt加密存储）
 * - client_name: 客户端名称（如：应用A）
 * - client_authentication_methods: 客户端认证方法（如：client_secret_basic）
 * - authorization_grant_types: 授权类型（如：authorization_code,refresh_token）
 * - redirect_uris: 回调地址（如：http://localhost:8081/callback）
 * - scopes: 作用域（如：read,write）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("aimer_oauth2_registered_client")
public class AimerOAuth2RegisteredClient {

    /**
     * 主键ID
     */
    @TableId
    private String id;

    /**
     * 客户端ID（应用标识）
     * 例如：app-a-client
     */
    private String clientId;

    /**
     * 客户端密钥（BCrypt加密存储）
     * 用于客户端认证
     */
    private String clientSecret;

    /**
     * 客户端名称
     * 例如：应用A
     */
    private String clientName;

    /**
     * 客户端认证方法
     * 例如：client_secret_basic,client_secret_post
     * 多个值用逗号分隔
     */
    private String clientAuthenticationMethods;

    /**
     * 授权类型
     * 例如：authorization_code,refresh_token
     * 多个值用逗号分隔
     */
    private String authorizationGrantTypes;

    /**
     * 回调地址（重定向URI）
     * 例如：http://localhost:8081/callback
     * 多个地址用逗号分隔
     */
    private String redirectUris;

    /**
     * 作用域
     * 例如：read,write,openid,profile
     * 多个值用逗号分隔
     */
    private String scopes;
}
