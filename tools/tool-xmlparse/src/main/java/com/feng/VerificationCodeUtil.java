package com.feng;

import com.alibaba.fastjson2.JSON;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VerificationCodeUtil {

    public String getVerifyCode(long unixTime, String param) throws NoSuchAlgorithmException {
        String license = sha1(unixTime + "【新华书店&中石化】").toUpperCase();
        String md5Result = md5(license + param);
        String sign = md5Result.substring(3, 3 + 8).toUpperCase();
        return sign;
    }

    private String sha1(String input) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] digestBytes = md.digest(input.getBytes());
        return bytesToHex(digestBytes);
    }

    private String md5(String input) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digestBytes = md.digest(input.getBytes());
        return bytesToHex(digestBytes);
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = String.format("%02x", b);
            hexString.append(hex);
        }
        return hexString.toString();
    }

    // 示例用法
    public static void main(String[] args) {
        VerificationCodeUtil util = new VerificationCodeUtil();
        try {
            List<Map<String,Object>> params = new ArrayList<>();
            Map<String,Object> p1 = new HashMap<>();
            p1.put("tel", "13247189134"); p1.put("name", "徐");
            Map<String,Object> p2 = new HashMap<>();
            p2.put("tel", "13247189134"); p2.put("name", "徐");
            params.add(p1); params.add(p2);
            String jsonStr = JSON.toJSONString(params);


            String code = util.getVerifyCode(1222222222222L, jsonStr);
            System.out.println("验证码：" + code);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }
}