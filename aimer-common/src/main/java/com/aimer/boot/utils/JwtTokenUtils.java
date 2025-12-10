/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 09:51
 */
package com.aimer.boot.utils;

import com.aimer.boot.dal.AimerUser;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
@Slf4j
public class JwtTokenUtils {
    // JWT密钥
    @Value("${jwt.secret}")
    private String jwtSecret;

    // token过期时间（毫秒）12小时
    private long jwtExpirationMs = 12 * 60 * 60 * 1000;

    // refresh token过期时间（毫秒）12小时
    private long refreshTokenExpirationMs = 12 * 60 * 60 * 1000;

    private SecretKey getSigningKey() {
        // 确保密钥长度足够（至少32字节用于HS512）
        byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * 生成访问token
     */
    public String generateAccessToken(AimerUser user) {
        return generateToken(user, jwtExpirationMs, "access");
    }

    /**
     * 生成刷新token
     */
    public String generateRefreshToken(AimerUser user) {
        return generateToken(user, refreshTokenExpirationMs, "refresh");
    }

    /**
     * 生成token的核心方法
     */
    private String generateToken(AimerUser user, long expiration, String tokenType) {
        try {
            Date now = new Date();
            Date expiryDate = new Date(now.getTime() + expiration);

            return Jwts.builder()
                    .subject(user.getId().toString())
                    .claim("userId", user.getId())
                    .claim("username", user.getUsername())
                    .claim("email", user.getEmail())
                    .claim("phone", user.getMobile())
                    .claim("tokenType", tokenType)
                    .issuedAt(now)
                    .expiration(expiryDate)
                    .signWith(getSigningKey())
                    .compact();
        } catch (Exception e) {
            log.error("生成token失败: {}", e.getMessage());
            return null;
        }
    }

    /**
     * 从token中获取用户ID
     */
    public Long getUserIdFromToken(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            if (claims != null) {
                Object userIdObj = claims.get("userId");
                if (userIdObj instanceof Integer) {
                    return ((Integer) userIdObj).longValue();
                } else if (userIdObj instanceof Long) {
                    return (Long) userIdObj;
                }
            }
            return null;
        } catch (Exception e) {
            log.error("获取用户ID失败: {}", e.getMessage());
            return null;
        }
    }

    /**
     * 从token中获取用户名
     */
    public String getUsernameFromToken(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            if (claims != null) {
                return claims.get("username", String.class);
            }
            return null;
        } catch (Exception e) {
            log.error("获取用户名失败: {}", e.getMessage());
            return null;
        }
    }

    /**
     * 验证token是否有效
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (io.jsonwebtoken.security.SecurityException e) {
            log.error("JWT签名无效: {}", e.getMessage());
        } catch (MalformedJwtException e) {
            log.error("JWT格式错误: {}", e.getMessage());
        } catch (ExpiredJwtException e) {
            log.error("JWT已过期: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
            log.error("不支持的JWT: {}", e.getMessage());
        } catch (IllegalArgumentException e) {
            log.error("JWT参数为空: {}", e.getMessage());
        } catch (Exception e) {
            log.error("JWT验证异常: {}", e.getMessage());
        }
        return false;
    }

    /**
     * 检查token是否即将过期（1小时内）
     */
    public boolean isTokenExpiringSoon(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            if (claims != null) {
                Date expiration = claims.getExpiration();
                Date now = new Date();
                // 如果在1小时内过期，返回true
                return (expiration.getTime() - now.getTime()) < (60 * 60 * 1000);
            }
            return true;
        } catch (Exception e) {
            log.error("检查token过期状态失败: {}", e.getMessage());
            return true; // 如果有异常，认为需要刷新
        }
    }

    /**
     * 获取token中的Claims
     */
    private Claims getClaimsFromToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception e) {
            log.error("解析Claims失败: {}", e.getMessage());
            return null;
        }
    }

    /**
     * 获取token剩余有效时间（秒）
     */
    public long getTokenRemainingTime(String token) {
        try {
            Claims claims = getClaimsFromToken(token);
            if (claims != null) {
                Date expiration = claims.getExpiration();
                Date now = new Date();
                return Math.max(0, (expiration.getTime() - now.getTime()) / 1000);
            }
            return 0;
        } catch (Exception e) {
            log.error("获取token剩余时间失败: {}", e.getMessage());
            return 0;
        }
    }
}
