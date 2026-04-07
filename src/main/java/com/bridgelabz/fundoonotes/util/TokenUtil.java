package com.bridgelabz.fundoonotes.util;

import org.springframework.stereotype.Component;

import java.util.Base64;

@Component
public class TokenUtil {

    // 🔹 Generate Token
    public String generateToken(Long userId) {
        return Base64.getEncoder().encodeToString(userId.toString().getBytes());
    }

    // 🔹 Decode Token
    public Long decodeToken(String token) {
        String decoded = new String(Base64.getDecoder().decode(token));
        return Long.parseLong(decoded);
    }
}