package com.bridgelabz.fundoonotes.service;

import com.bridgelabz.fundoonotes.util.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private RedisService redisService;

    public String login(String email) {

        // Generate dummy token (later replace with JWT)
        String token = UUID.randomUUID().toString();

        // Store in Redis with 30 mins expiry
        redisService.setValue("token:" + email, token, 30);

        return token;
    }

    public String getToken(String email) {
        Object token = redisService.getValue("token:" + email);
        return token != null ? token.toString() : "Token not found";
    }

    public String logout(String email) {
        redisService.deleteValue("token:" + email);
        return "Logged out successfully";
    }
}