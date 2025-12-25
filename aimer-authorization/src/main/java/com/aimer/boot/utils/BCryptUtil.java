/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/12/12 16:06
 */
package com.aimer.boot.utils;

import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Data
@Component
public class BCryptUtil {

    /**
     * BCrypt密码编码器
     *
     * 配置说明：
     * - strength: 强度（成本因子）
     *   - 4-31之间的整数
     *   - 默认值是10（推荐）
     *   - 值越大，加密越安全，但速度越慢
     *
     * 成本因子与性能关系：
     * - 10: 约100ms（推荐，平衡安全性和性能）
     * - 12: 约400ms（更高安全性）
     * - 15: 约3秒（最高安全性，但可能影响用户体验）
     */
    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);

    /**
     * 加密密码， 每次加密结果都不同（自动加盐）
     *
     * @param rawPassword 明文密码（原始密码）
     * @return BCrypt加密后的密码
     *
     */
    public static String encode(String rawPassword) {
        if (rawPassword == null || rawPassword.isEmpty()) {
            throw new IllegalArgumentException("密码不能为空");
        }
        // 使用BCrypt加密密码
        // 每次调用都会生成不同的加密结果（因为自动加盐）
        return passwordEncoder.encode(rawPassword);
    }

    /**
     * 验证密码
     *
     * @param rawPassword 明文密码（用户输入的密码）
     * @param encodedPassword BCrypt加密后的密码（数据库存储的密码）
     * @return true: 密码匹配，false: 密码不匹配
     *
     */
    public static boolean matches(String rawPassword, String encodedPassword) {
        if (rawPassword == null || encodedPassword == null) {
            return false;
        }
        // 使用BCrypt验证密码
        // BCrypt会自动从encodedPassword中提取盐值，然后加密rawPassword进行比较
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
}
