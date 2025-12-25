package com.aimer.boot.dal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("aimer_registered_client")
public class AimeRegisteredClient {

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
