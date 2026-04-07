package com.bridgelabz.fundoonotes.service;

import com.bridgelabz.fundoonotes.dto.LoginRequestDto;
import com.bridgelabz.fundoonotes.dto.LoginResponseDto;
import com.bridgelabz.fundoonotes.dto.UserRegisterRequestDto;
import com.bridgelabz.fundoonotes.dto.UserResponseDto;
import com.bridgelabz.fundoonotes.entity.User;
import com.bridgelabz.fundoonotes.repository.UserRepository;
import com.bridgelabz.fundoonotes.util.TokenUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final TokenUtil tokenUtil;

    public UserServiceImpl(UserRepository repository,
                           PasswordEncoder passwordEncoder,
                           TokenUtil tokenUtil) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.tokenUtil = tokenUtil;
    }

    // 🔹 REGISTER
    @Override
    public UserResponseDto register(UserRegisterRequestDto dto) {

        // check user already exists
        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setEmail(dto.getEmail());

        // 🔐 ENCRYPT PASSWORD
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        repository.save(user);

        UserResponseDto response = new UserResponseDto();
        response.setMessage("User Registered Successfully");
        response.setEmail(dto.getEmail());

        return response;
    }

    // 🔹 LOGIN
    @Override
    public LoginResponseDto login(LoginRequestDto dto) {

        User user = repository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔐 PASSWORD CHECK
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // 🎟️ TOKEN
        String token = tokenUtil.generateToken(user.getId());

        return new LoginResponseDto(token, "Login successful");
    }
}