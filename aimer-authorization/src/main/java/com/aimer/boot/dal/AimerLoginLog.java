/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 11:17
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
public class AimerLoginLog {

    /**
     *  主键
     */
    private Long id;

    /**
     *  用户名
     */
    private Long userId;

    /**
     *  用户名
     */
    private String username;

    /**
     *  邮箱
     */
    private String email;

    /**
     *  手机号
     */
    private String mobile;

    /**
     *  登陆ip
     */
    private String ip;

    /**
     *  登陆时间
     */
    private Date time;
}
