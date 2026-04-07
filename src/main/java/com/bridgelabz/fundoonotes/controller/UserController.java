package com.bridgelabz.fundoonotes.controller;

import com.bridgelabz.fundoonotes.dto.LoginRequestDto;
import com.bridgelabz.fundoonotes.dto.LoginResponseDto;
import com.bridgelabz.fundoonotes.dto.UserRegisterRequestDto;
import com.bridgelabz.fundoonotes.dto.UserResponseDto;
import com.bridgelabz.fundoonotes.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // REGISTER
    @PostMapping("/register")
    public UserResponseDto register(@RequestBody UserRegisterRequestDto dto) {
        return service.register(dto);
    }

    // LOGIN
    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto dto) {
        return service.login(dto);
    }
}