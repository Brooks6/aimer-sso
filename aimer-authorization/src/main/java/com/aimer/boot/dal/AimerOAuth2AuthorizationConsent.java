package com.aimer.boot.dal;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * OAuth 2.0 授权确认表实体类（可选）
 *
 * 对应数据库表：aimer_oauth2_authorization_consent
 *
 * 作用：
 * 存储用户对客户端的授权确认，用于"记住授权"功能
 *
 * 注意：
 * 如果不需要"记住授权"功能，可以删除此表
 *
 * 字段说明：
 * - registered_client_id: 客户端ID（主键的一部分）
 * - principal_account: 用户账号（主键的一部分）
 * - authorities: 权限列表（逗号分隔，如：read,write）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("aimer_oauth2_authorization_consent")
public class AimerOAuth2AuthorizationConsent {

    /**
     * 客户端ID（主键的一部分）
     * 关联 aimer_oauth2_registered_client 表的 client_id 字段
     */
    @TableId("registered_client_id")
    private String registeredClientId;

    /**
     * 用户账号（主键的一部分）
     * 关联 aimer_user 表的 account 字段
     */
    @TableId("principal_account")
    private String principalAccount;

    /**
     * 权限列表
     * 例如：read,write,openid,profile
     * 多个值用逗号分隔
     */
    private String authorities;
}
