package com.bridgelabz.fundoonotes.controller;

import com.bridgelabz.fundoonotes.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // LOGIN
    @PostMapping("/login")
    public String login(@RequestParam String email) {
        return authService.login(email);
    }

    // GET TOKEN
    @GetMapping("/token")
    public String getToken(@RequestParam String email) {
        return authService.getToken(email);
    }

    // LOGOUT
    @DeleteMapping("/logout")
    public String logout(@RequestParam String email) {
        return authService.logout(email);
    }
}