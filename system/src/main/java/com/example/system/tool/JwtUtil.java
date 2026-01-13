package com.example.system.tool;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT 工具类（封装令牌生成、验证、信息提取）
 */
public class JwtUtil {
    // 1. 核心配置（需配置在配置文件中，此处为演示硬编码）
    private static final String SECRET_KEY_STR = "my-secret-key-32bytes-long-12345678"; // 密钥（至少32位，生产环境需加密存储）
    private static final long EXPIRATION_TIME = 3600 * 1000; // 令牌过期时间：1小时（毫秒）
    private static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_KEY_STR.getBytes()); // 生成加密密钥

    // 2. 生成 JWT 令牌（传入用户信息，返回令牌字符串）
    public static String generateToken(String username, Long userId) {
        // 构建令牌载荷（存储非敏感用户信息，避免存储密码等敏感数据）
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("username", username);

        // 生成并返回 JWT 令牌
        return Jwts.builder()
                .setClaims(claims) // 设置载荷
                .setIssuedAt(new Date()) // 设置签发时间
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // 设置过期时间
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256) // 设置签名算法和密钥
                .compact(); // 构建令牌并转为字符串
    }

    // 3. 验证 JWT 令牌有效性（有效返回 true，无效抛出异常并返回 false）
    public static boolean validateToken(String token) {
        try {
            // 解析令牌（自动验证签名、过期时间）
            Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(token);
            return true; // 验证通过
        } catch (ExpiredJwtException e) {
            System.out.println("JWT 令牌已过期：" + e.getMessage());
        } catch (UnsupportedJwtException e) {
            System.out.println("JWT 令牌格式不支持：" + e.getMessage());
        } catch (MalformedJwtException e) {
            System.out.println("JWT 令牌格式错误：" + e.getMessage());
        } catch (SignatureException e) {
            System.out.println("JWT 签名验证失败：" + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("JWT 令牌为空或无效：" + e.getMessage());
        }
        return false; // 验证失败
    }

    // 4. 从 JWT 令牌中提取用户载荷信息
    public static Claims extractClaims(String token) {
        // 先验证令牌有效性（可选，此处假设调用方已验证）
        if (!validateToken(token)) {
            throw new IllegalArgumentException("无效的 JWT 令牌，无法提取信息");
        }

        // 解析令牌并返回载荷
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // 5. 从令牌中提取用户名（简化方法）
    public static String extractUsername(String token) {
        Claims claims = extractClaims(token);
        return claims.get("username", String.class);
    }

    // 6. 从令牌中提取用户ID（简化方法）
    public static Long extractUserId(String token) {
        Claims claims = extractClaims(token);
        return claims.get("userId", Long.class);
    }
}