package com.example.system.tool;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * MD5 哈希计算工具类
 */
public class MDutil {

    /**
     * 计算字符串的 MD5 哈希值（32 位小写）
     * @param input 待计算的字符串
     * @return 32 位十六进制 MD5 字符串，若失败返回 null
     */
    public static String calculateMD5(String input) {
        // 步骤 1：校验输入
        if (input == null || input.isEmpty()) {
            return null;
        }

        try {
            // 步骤 2：获取 MD5 算法的 MessageDigest 实例
            MessageDigest md5 = MessageDigest.getInstance("MD5");

            // 步骤 3：将字符串转换为字节数组（指定编码，避免中文乱码）
            byte[] inputBytes = input.getBytes("UTF-8");

            // 步骤 4：更新摘要（传入待计算的字节数组）
            md5.update(inputBytes);

            // 步骤 5：计算最终哈希值（16 字节的字节数组，对应 128 位）
            byte[] digestBytes = md5.digest();

            // 步骤 6：将字节数组转换为 32 位十六进制字符串（核心转换）
            StringBuilder sb = new StringBuilder();
            for (byte b : digestBytes) {
                // 将单个字节转换为两位十六进制（补零，避免位数缺失）
                sb.append(String.format("%02x", b));
            }

            // 步骤 7：返回最终 MD5 字符串
            return sb.toString();

        } catch (NoSuchAlgorithmException e) {
            // 算法不存在（理论上不会发生，MD5 是 JDK 内置算法）
            System.err.println("MD5 算法不存在：" + e.getMessage());
            return null;
        } catch (Exception e) {
            // 编码异常等其他错误
            System.err.println("MD5 计算失败：" + e.getMessage());
            return null;
        }
    }

}