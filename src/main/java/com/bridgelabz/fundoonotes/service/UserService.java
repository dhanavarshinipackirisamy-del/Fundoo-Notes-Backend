package com.bridgelabz.fundoonotes.service;

import com.bridgelabz.fundoonotes.dto.LoginRequestDto;
import com.bridgelabz.fundoonotes.dto.LoginResponseDto;
import com.bridgelabz.fundoonotes.dto.UserRegisterRequestDto;
import com.bridgelabz.fundoonotes.dto.UserResponseDto;

public interface UserService {

    UserResponseDto register(UserRegisterRequestDto dto);

    LoginResponseDto login(LoginRequestDto dto);
}